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
public class am3 extends e implements nu7, lo4, za4, ap6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final hi3 H4 = new hi3((byte) 1);
    public static float I4;
    public ol3 A0;
    public wb2 A1;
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
    public hl3 D0;
    public ik3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public wqa E0;
    public kk3 E1;
    public ul3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public pk3 F0;
    public t7 F1;
    public ArrayList F2;
    public nm F3;
    public boolean G;
    public bm3 G0;
    public final TextPaint G1;
    public String G2;
    public xn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public gk3 H1;
    public CharSequence H2;
    public sk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public oma I2;
    public final hk3 I3;
    public ValueAnimator J;
    public float J0;
    public gk3 J1;
    public fg3 J2;
    public final hk3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public av4 K3;
    public boolean L;
    public vb L0;
    public dm3 L1;
    public boolean L2;
    public k7d L3;
    public boolean M;
    public uz5 M0;
    public cm3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public uk3 N0;
    public n9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public zm3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public chc P1;
    public int P2;
    public final mga P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final kj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public jq2 S1;
    public int S2;
    public boolean S3;
    public e41 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final kj3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public ce V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public y18 X0;
    public boolean X1;
    public boolean X2;
    public kb3 X3;
    public nl3 Y;
    public xh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public g4a Z;
    public xh3 Z0;
    public TLObject Z1;
    public am3 Z2;
    public ArrayList Z3;
    public final byte a;
    public t3a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final on0 b;
    public brc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final on0 c;
    public dl4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final on0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public lf0 d3;
    public float d4;
    public final on0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public zc0 e3;
    public boolean e4;
    public final on0 f;
    public zl3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public t7 g0;
    public oe0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final on0 h;
    public t7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public lt5 h4;
    public xs3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public t7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public e41 k4;
    public t7 l0;
    public t7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public t7 m0;
    public t7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final on0 n;
    public t7 n0;
    public t7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public d59 o0;
    public t7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public c8 p0;
    public c8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public xl5 q0;
    public c8 q1;
    public String q2;
    public e41 q3;
    public int q4;
    public final on0 r;
    public xl5 r0;
    public c8 r1;
    public final yk7 r2;
    public final po r3;
    public final ct3 r4;
    public final on0 s;
    public boolean s0;
    public c8 s1;
    public boolean s2;
    public boolean s3;
    public final v45 s4;
    public boolean t0;
    public c8 t1;
    public boolean t2;
    public boolean t3;
    public final v45 t4;
    public gt4 u0;
    public c8 u1;
    public boolean u2;
    public boolean u3;
    public final s45 u4;
    public gt4 v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final tm0 v4;
    public final tbd w;
    public l61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final tm0 w4;
    public boolean x;
    public q02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final tm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public final tm0 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public sj3 z4;

    public am3(Bundle bundle) {
        super(bundle);
        byte b;
        tm0 tm0Var;
        tm0 tm0Var2;
        tm0 tm0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        r63 r63Var = r63.h;
        this.b = new on0(1, this, r63Var, 350L, false);
        this.c = new on0(2, this, r63Var, 350L, false);
        this.d = new on0(3, this, r63Var, 350L, false);
        this.e = new on0(4, this, r63Var, 350L, false);
        this.f = new on0(5, this, r63Var, 350L, false);
        this.h = new on0(6, this, r63Var, 350L, false);
        this.n = new on0(7, this, r63Var, 350L, false);
        this.r = new on0(8, this, r63Var, 350L, false);
        this.s = new on0(9, this, r63Var, 350L, false);
        this.w = new tbd(new kj3(this, (byte) 7));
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
        this.r3 = new po((int[]) null);
        this.I3 = new hk3(this, (byte) 0);
        this.J3 = new hk3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = nd4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.P3 = new mga(new fu3((byte) 23), (HashSet) hashMap.get(Integer.valueOf(i2)), new se(i2, (byte) 5));
        this.Q3 = new kj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new kj3(this, (byte) 9);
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
        s45 d = this.glassEngine.d(new gj3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            ct3 ct3Var = new ct3(false);
            this.r4 = ct3Var;
            v45 v45Var = new v45(d);
            this.t4 = v45Var;
            v45Var.f = d;
            v45Var.d = ct3Var;
            v45Var.e = -2;
            v45 v45Var2 = new v45(null);
            this.s4 = v45Var2;
            v45Var2.f = d;
            v45Var2.d = ct3Var;
            v45Var2.e = -3;
            tm0Var2 = new tm0(v45Var, v45Var, v45Var);
            this.x4 = tm0Var2;
            tm0Var2.k = true;
            if (ae6.e(262144)) {
                M = am.M(8.0f);
            } else {
                M = am.M(48.0f);
            }
            tm0Var2.d = M;
            tm0Var2.e = M;
            tm0Var = new tm0(v45Var2, v45Var2, v45Var2);
            this.v4 = tm0Var;
            tm0Var.k = true;
            int M2 = am.M(48.0f);
            tm0Var.d = M2;
            tm0Var.e = M2;
            tm0Var3 = new tm0(v45Var2, v45Var2, v45Var2);
            this.w4 = tm0Var3;
        } else {
            this.r4 = null;
            this.s4 = null;
            this.t4 = null;
            tm0Var = new tm0(d, d, d);
            this.v4 = tm0Var;
            tm0Var2 = new tm0(d, d, d);
            this.x4 = tm0Var2;
            tm0Var3 = new tm0(d, d, d);
            this.w4 = tm0Var3;
        }
        tm0 tm0Var4 = new tm0(d, d, d);
        this.y4 = tm0Var4;
        y35 y35Var = this.glassEngine;
        tm0Var2.j = y35Var;
        tm0Var.j = y35Var;
        tm0Var3.j = y35Var;
        tm0Var4.j = y35Var;
    }

    public static void C3(hw1 hw1Var, ca7 ca7Var) {
        CharSequence charSequence;
        if (ca7Var != null && ca7Var.s2()) {
            try {
                if (!TextUtils.isEmpty(ca7Var.z)) {
                    charSequence = ca7Var.z;
                } else {
                    charSequence = ca7Var.v;
                }
                CharSequence y1 = am.y1(charSequence, ca7Var.a2, null);
                if (y1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) y1;
                    pr4[] pr4VarArr = (pr4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pr4.class);
                    if (pr4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(pr4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(pr4VarArr[0]);
                        for (int i = 1; i < pr4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(pr4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(pr4VarArr[i]);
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
                        hw1Var.Nb(ca7Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public static xh3 n3(zl3 zl3Var) {
        wl3 wl3Var = zl3Var.a;
        for (int i = 0; i < wl3Var.getChildCount(); i++) {
            View childAt = wl3Var.getChildAt(i);
            if (childAt instanceof xh3) {
                xh3 xh3Var = (xh3) childAt;
                if (xh3Var.V()) {
                    return xh3Var;
                }
            }
        }
        return null;
    }

    public static void y4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = G4;
        if (!zArr[i]) {
            li7 s1 = li7.s1(i);
            if (s1.m2 == 0 && !s1.getUserConfig().T) {
                SharedPreferences sharedPreferences = li7.s1(s1.currentAccount).Z3;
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
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new pd7(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new wc7(s1, (byte) 7));
            }
            if (!s1.getUserConfig().U && !s1.n2) {
                s1.n2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new wc7(s1, (byte) 13));
            }
            s1.d3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.w3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new wc7(s1, (byte) 6));
            }
            s1.o3(0, djc.h(i).f(), false);
            px2.r(i).f();
            rx6.d0(i).w(false);
            am.g3(new kf3(k5Var, (byte) 3), 200L);
            Iterator it = s1.B3.iterator();
            while (it.hasNext()) {
                rx6.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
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
            if (view instanceof xh3) {
                ((xh3) view).c0(false, true);
            } else if (view instanceof b39) {
                ((b39) view).w(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof xh3) {
            ((xh3) view).c0(true, true);
        } else if (view instanceof b39) {
            ((b39) view).w(true, true);
        }
        return true;
    }

    public final void A3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        oe0 oe0Var = this.g1;
        if (oe0Var != null) {
            oe0Var.c(true, 0.0f);
        }
        ol3 ol3Var = this.A0;
        if (ol3Var != null) {
            ol3Var.c(jwb.K8, jwb.I8, jwb.J8, jwb.L8, jwb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        X4(-q3());
        int i2 = 0;
        while (true) {
            zl3[] zl3VarArr = this.f0;
            if (i2 >= zl3VarArr.length) {
                break;
            }
            zl3 zl3Var = zl3VarArr[i2];
            if (zl3Var != null) {
                zl3Var.a.N0(true);
            }
            i2++;
        }
        if (this.L) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, am.M(i + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new oj3(this, max, (byte) 1));
        this.x3.addListener(new bl3(this, max, (byte) 0));
        this.x3.setInterpolator(r63.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                qh7 qh7Var = (qh7) arrayList.get(i3);
                yi4.A0(qh7Var, qh7Var.g, qh7Var.b, qh7Var.c, qh7Var.n, qh7Var.m, qh7Var.h, qh7Var.i, qh7Var.j, false, false, true, true, false, this, null);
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
        q5(true);
        if (this.f0 != null) {
            int i4 = z2;
            while (true) {
                zl3[] zl3VarArr2 = this.f0;
                if (i4 >= zl3VarArr2.length) {
                    break;
                }
                zl3VarArr2[i4].d.I = z2;
                i4++;
            }
        }
        int i5 = li7.w5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        H5(196608 | i6, true);
    }

    public final boolean A4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.A4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void A5() {
        oma omaVar = this.I2;
        if (omaVar != null) {
            int i = this.currentAccount;
            omaVar.h(i);
            omaVar.d = djc.h(k5.a(i).a).e();
            ArrayList arrayList = omaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ky3 ky3Var = omaVar.a[0];
            if (omaVar.b == 1) {
                ((kua) ky3Var.e).l(omaVar.c(ky3Var), false);
            }
        }
    }

    @Override
    public final v45 B() {
        return this.t4;
    }

    public final void B2(bl4 bl4Var) {
        hl3 hl3Var;
        if (this.s3 && (hl3Var = this.D0) != null) {
            ArrayList arrayList = hl3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (bl4Var.b((bl4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(bl4Var);
            nl3 nl3Var = this.Y;
            ArrayList arrayList2 = nl3Var.H;
            arrayList2.add(bl4Var);
            nl3Var.K = arrayList2.size() - 1;
            nl3Var.f();
            this.Y.r.getText().clear();
            u5(true, null, null, false, true);
        }
    }

    public final void B3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (!z || !this.d2) {
            this.a4 = z;
            w5(true);
            if (z) {
                xl5 xl5Var = this.q0;
                if (xl5Var != null) {
                    xl5Var.f(true);
                }
                xl5 xl5Var2 = this.r0;
                if (xl5Var2 != null) {
                    xl5Var2.f(true);
                }
            }
        }
    }

    public final boolean B4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !rjc.B(user) && !rjc.z(user)) {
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

    public final void B5(boolean z) {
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
                ca7 ca7Var = (ca7) obj;
                if (ca7Var.F0() != null && ca7Var.F0().size >= 157286400) {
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
            ca7 ca7Var2 = (ca7) obj2;
            if (ca7Var2.F0() != null && ca7Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && aw7.z0(parentActivity)) {
                if (z) {
                    showDialog(new aw7(parentActivity, !t4f.a(), new lj3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ce ceVar = ck.v(parentActivity, new zi3(this, (byte) 1)).a;
                    this.V1 = ceVar;
                    showDialog(ceVar);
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
            } else if ((i <= 28 || o21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (arrayList.isEmpty()) {
                if (this.B0) {
                    this.B0 = false;
                    f5();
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

    public final void C4(View view) {
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        vy0 i4 = zr8.i(getParentActivity(), false, 1, null);
        if (getMessagesStorage().M != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131232225;
        } else {
            i = 0;
        }
        if (uma.l1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = jh6.M0(2131748409, null);
        } else {
            str = null;
        }
        if (uma.l1) {
            i3 = 2131746904;
        } else {
            i3 = 2131749054;
        }
        CharSequence[] charSequenceArr = {str, jh6.M0(i3, null)};
        y30 y30Var = new y30(this, (byte) 1);
        i4.L = charSequenceArr;
        i4.M = iArr;
        i4.K = y30Var;
        showDialog(i4);
    }

    public final void C5(TLRPC.User user, boolean z) {
        nm nmVar;
        ewb ewbVar;
        pk3 pk3Var = this.F0;
        nm nmVar2 = null;
        if (pk3Var != null && (nmVar = pk3Var.b0) != null && pk3Var.r0 != null) {
            Long i = rjc.i(user);
            if (i != null) {
                nmVar.j(i.longValue(), z);
                nmVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    li7.s1(pk3Var.f);
                    if (li7.F2(user)) {
                        if (pk3Var.O0 == null) {
                            pk3Var.O0 = pk3Var.getContext().getResources().getDrawable(2131232317).mutate();
                            pk3Var.O0 = new om(am.M(18.0f), am.M(18.0f), pk3Var.O0);
                        }
                        Drawable drawable = pk3Var.O0;
                        int i2 = jwb.oi;
                        am3 am3Var = pk3Var.f0;
                        if (am3Var != null) {
                            ewbVar = am3Var.getResourceProvider();
                        } else {
                            ewbVar = null;
                        }
                        hxb.x(pk3Var, drawable, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
                        nmVar.g(pk3Var.O0, z);
                        nmVar.m(false, z);
                    }
                }
                nmVar.g(null, z);
                nmVar.m(false, z);
            }
            nmVar.k(Integer.valueOf(pk3Var.f(jwb.oi)));
            pk3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = rjc.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new fj3(this, (byte) 1));
                e9a.s(this.currentAccount);
            } else {
                if (user != null) {
                    li7.s1(this.currentAccount);
                    if (li7.F2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232317).mutate();
                            this.M3 = new om(am.M(18.0f), am.M(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(jwb.oi);
                        this.E4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new fj3(this, (byte) 2));
                        e9a.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            nm nmVar3 = this.F3;
            int i4 = jwb.oi;
            nmVar3.k(Integer.valueOf(getThemedColor(i4)));
            xn xnVar = this.G3;
            if (xnVar != null) {
                xnVar.setColor(getThemedColor(i4));
            }
            uk3 uk3Var = this.N0;
            if (uk3Var != null && (uk3Var.getContentView() instanceof e9a)) {
                kua titleTextView = this.actionBar.getTitleTextView();
                e9a e9aVar = (e9a) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    nm nmVar4 = this.F3;
                    if (rightDrawable == nmVar4) {
                        nmVar2 = nmVar4;
                    }
                }
                e9aVar.y(nmVar2, titleTextView);
            }
        }
    }

    public final void D2(CharSequence charSequence) {
        int i;
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                oma omaVar = new oma(getParentActivity(), getResourceProvider());
                this.I2 = omaVar;
                omaVar.setLayoutClickListener(new fj3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new gj3(this, (byte) 11));
                ik3 ik3Var = this.D1;
                oma omaVar2 = this.I2;
                if (omaVar2 == null) {
                    ik3Var.getClass();
                } else {
                    ik3Var.v2 = omaVar2;
                    ik3Var.addView(omaVar2, 0, b1f.e(-1, 48, 51));
                    ik3Var.V3 = false;
                    ik3Var.T();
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
                    oma omaVar3 = this.I2;
                    omaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        omaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        oma omaVar4 = this.I2;
                        omaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            omaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            ik3 ik3Var2 = this.D1;
            if (z3()) {
                i = 2131754447;
            } else {
                i = 2131745112;
            }
            ik3Var2.setOverrideHint(jh6.M0(i, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.l2(false, false);
            }
            A5();
        }
    }

    public final void D3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.D3(int):void");
    }

    public final void D4(android.view.View r27, int r28, defpackage.xe9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.D4(android.view.View, int, xe9):void");
    }

    public final void D5() {
        xl5 xl5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            v5();
            if (!this.R3 && l5 && (xl5Var = this.q0) != null) {
                xl5Var.w();
            }
            this.R3 = l5;
        }
        gt4 gt4Var = this.u0;
        if (gt4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            gt4Var.setImageResource(2131231201);
            this.u0.setContentDescription(jh6.M0(2131751313, null));
            return;
        }
        gt4Var.setImageResource(2131231112);
        this.u0.setContentDescription(jh6.M0(2131747997, null));
    }

    @Override
    public final List E() {
        return Arrays.asList(new ko4(jh6.M0(2131751607, null)), new ko4(jh6.M0(2131752035, null), new aj3(this, (byte) 28)), new ko4(jh6.M0(2131751608, null), new aj3(this, (byte) 29)));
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
                    sb.append(jh6.M0(2131745557, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = fi3.k(i2, longValue);
                    } else {
                        r = fi3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return jh6.a0(null, null, 2131745089, sb.toString());
        }
        return jh6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void E3() {
        this.glassEngine.g();
    }

    public final boolean E4(View view, int i, float f, xe9 xe9Var) {
        v4a v4aVar;
        long j;
        v4a v4aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof zm3) && xe9Var.d(i) != 21) {
            if (!this.actionBar.C() && !am.R1() && !this.n2 && (view instanceof xh3)) {
                xh3 xh3Var = (xh3) view;
                if (!getMessagesController().v2(xh3Var.getDialogId()) && !this.H3.c() && xh3Var.Y(f)) {
                    return d5(xh3Var);
                }
            }
            sk3 sk3Var = this.H3;
            if (sk3Var == null || !sk3Var.c()) {
                hl3 hl3Var = this.D0;
                boolean z = true;
                if (hl3Var != null && xe9Var == (v4aVar2 = hl3Var.e0)) {
                    Object I = v4aVar2.I(i);
                    hl3 hl3Var2 = this.D0;
                    if (!hl3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = jh6.M0(2131752013, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                ceVar.U = jh6.a0("ClearSearchSingleChatAlertText", null, 2131752012, zr4.j(this.currentAccount, chat, false));
                            } else {
                                ceVar.U = jh6.a0("ClearSearchSingleChatAlertText", null, 2131752012, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                ceVar.U = jh6.a0("ClearSearchSingleChatAlertText", null, 2131752012, jh6.M0(2131745557, null));
                            } else {
                                ceVar.U = jh6.a0("ClearSearchSingleUserAlertText", null, 2131752010, px2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            ceVar.U = jh6.a0("ClearSearchSingleUserAlertText", null, 2131752010, px2.m(0, X1.first_name, X1.last_name));
                            E = fi3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(jh6.M0(2131752014, null), new m12(this, E, (byte) 1));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        showDialog(ceVar);
                        TextView textView = (TextView) ceVar.d(-1);
                        if (textView != null) {
                            hxb.X(textView, jwb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    hl3Var = hl3Var2;
                }
                if (hl3Var != null && xe9Var == (v4aVar = hl3Var.e0)) {
                    if (this.n2) {
                        D4(view, i, xe9Var);
                        return false;
                    }
                    if ((view instanceof b39) && !v4aVar.N(i)) {
                        j = ((b39) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        i5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((lm3) xe9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && I5(dialog.id)) {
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
                                    z7c z7cVar = new z7c(bundle);
                                    z7cVar.M0 = this;
                                    presentFragment(z7cVar);
                                    return false;
                                }
                                A2(dialog.id, view);
                                z5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            C4(view);
                            return false;
                        } else if (!this.actionBar.C() || !I3(dialog)) {
                            i5(dialog.id, view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void E5(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        float i3 = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        pk3 pk3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i3;
        pk3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.L && !this.N) {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-am.M(81.0f))) - am.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                pk3 pk3Var2 = this.F0;
                pk3Var2.setClipTop((int) (am.m - pk3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.O) / am.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (!this.L && this.N) {
                this.F0.setTranslationY((-am.M(81.0f)) - am.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            } else {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - am.M(8.0f));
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
            aVar.getTitlesContainer().setPivotY(am.m);
            this.actionBar.getTitlesContainer().setPivotX(am.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-am.M(30.0f));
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

    public final int F2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + am.M(9.0f) + am.M(7.0f) + am.M(2.0f));
        }
        int i = (this.a3 > 0L ? 1 : (this.a3 == 0L ? 0 : -1));
        int i2 = this.m4;
        if (i != 0) {
            return am.M(72.0f) + i2;
        }
        return i2 + this.o4;
    }

    public final boolean F3() {
        if (this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2()) {
            return true;
        }
        return false;
    }

    public final void F4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (djc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new j23((byte) 12));
        uz5 K = uz5.K(this, view);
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
                int i3 = jwb.i6;
                Drawable Y = jwb.Y(getThemedColor(i3), 0, 0);
                dxb M = hxb.M(i3);
                ewb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                hxb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = djc.h(intValue).f();
                zc0 zc0Var = new zc0((ewb) null);
                zc0Var.q(f);
                ml3 ml3Var = new ml3(this, getParentActivity(), z);
                linearLayout.addView(ml3Var, b1f.t(34, 34, 16, 12, 0, 0, 0));
                lf0 lf0Var = new lf0(getParentActivity());
                if (z) {
                    lf0Var.setScaleX(0.833f);
                    lf0Var.setScaleY(0.833f);
                }
                lf0Var.setRoundRadius(am.M(16.0f));
                lf0Var.getImageReceiver().d = intValue;
                lf0Var.g(f, zc0Var);
                ml3Var.addView(lf0Var, b1f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                hxb.X(textView, jwb.j5, getResourceProvider());
                textView.setText(rjc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, b1f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new te(this, intValue, K, (byte) 7));
                K.r(linearLayout, b1f.o(230, 48));
            }
        }
        ShapeDrawable b0 = jwb.b0(am.M(24.0f), getThemedColor(jwb.d6));
        b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
        K.G.set(-am.M(4.0f), -am.M(4.0f), -am.M(4.0f), -am.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -am.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void F5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        meb v3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            sk3 sk3Var = this.H3;
            if ((sk3Var == null || !sk3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.C() && !this.n2) {
                bkb bkbVar = bkb.H2;
                int i2 = 0;
                if ((bkbVar != null && bkbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
                    z = false;
                }
                if (!G3() && v3().H()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.a3 != 0) {
                    z3 = false;
                } else if (G3()) {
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
                    pk3 pk3Var = this.F0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    pk3Var.p(z, z5);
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
                        ofFloat.addUpdateListener(new kf0(this, (byte) 4));
                        this.K.addListener(new ni2(this, (byte) 10));
                        this.K.setDuration(200L);
                        this.K.setInterpolator(r63.f);
                        this.K.start();
                    } else {
                        pk3 pk3Var2 = this.F0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        pk3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new gl3(this, f5, z3, f3));
                        this.J.addListener(new yk3(this, z3, (byte) 2));
                        this.J.setDuration(200L);
                        this.J.setInterpolator(r63.f);
                        this.J.start();
                        return;
                    }
                    this.L = z3;
                    pk3 pk3Var3 = this.F0;
                    if ((z3 || this.M) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    pk3Var3.setVisibility(i3);
                    if (!z3) {
                        X4(0.0f);
                    } else {
                        this.A3 = -am.M(81.0f);
                        X4(-q3());
                    }
                    while (true) {
                        zl3[] zl3VarArr = this.f0;
                        if (i2 >= zl3VarArr.length) {
                            break;
                        }
                        zl3 zl3Var = zl3VarArr[i2];
                        if (zl3Var != null) {
                            zl3Var.a.requestLayout();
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

    public final boolean G2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (M0 != null && !ve2.l(M0)) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public final boolean G3() {
        if (this.Y2 == 1) {
            return true;
        }
        return false;
    }

    public final void G4() {
        boolean z = true;
        try {
            ((z99) ((zc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            lt5 lt5Var = new lt5(0, true, true);
            this.h4 = lt5Var;
            lt5Var.I = true;
            lt5Var.a = this;
            lt5Var.b = new ll3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(djc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = djc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        b32 b32Var = this.h4.c;
        if (b32Var != null) {
            b32Var.O();
        }
        lt5 lt5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        lt5Var2.n(z, new aj3(this, (byte) 5), new cj3(this, (byte) 0), 0);
    }

    public final void G5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            qh7 x3 = x3();
            this.U3 = -1;
            boolean z3 = false;
            if (x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(x3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ol3 ol3Var = this.A0;
            if (z && ol3Var.getVisibility() == 0) {
                z3 = true;
            }
            ol3Var.m(z2, z3);
        }
    }

    public final void H2() {
        int themedColor;
        dr8 dr8Var;
        ek3 ek3Var;
        v4a v4aVar;
        zwb zwbVar;
        hl3 hl3Var = this.D0;
        if (hl3Var != null && (v4aVar = hl3Var.e0) != null && (zwbVar = v4aVar.l0) != null) {
            int childCount = zwbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = zwbVar.getChildAt(i);
                if (childAt instanceof rl5) {
                    rl5 rl5Var = (rl5) childAt;
                    zc0 zc0Var = rl5Var.c;
                    boolean D = fi3.D(rl5Var.f);
                    int i2 = rl5Var.h;
                    if (D) {
                        TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(rl5Var.f));
                        rl5Var.e = X1;
                        zc0Var.q(X1);
                    } else {
                        zc0Var.p(li7.s1(i2).M0(Long.valueOf(-rl5Var.f)));
                        rl5Var.e = null;
                    }
                    rl5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i3 >= zl3VarArr.length) {
                    break;
                }
                zl3 zl3Var = zl3VarArr[i3];
                if (zl3Var != null && (ek3Var = zl3Var.n) != null) {
                    ek3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(jwb.G8), true);
            this.actionBar.N(getThemedColor(jwb.E8), false, true);
            this.actionBar.N(getThemedColor(jwb.F8), true, true);
            this.actionBar.O(getThemedColor(jwb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(jwb.oi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.E4) {
                this.E4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            nm nmVar = this.F3;
            if (nmVar != null) {
                nmVar.k(Integer.valueOf(themedColor2));
            }
            xn xnVar = this.G3;
            if (xnVar != null) {
                xnVar.setColor(themedColor2);
            }
        }
        zm3 zm3Var = this.O1;
        if (zm3Var != null) {
            jwb.H1(zm3Var.getBackground(), jwb.x0(null, jwb.i6, false), true);
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(jwb.v8));
        }
        ik3 ik3Var = this.D1;
        if (ik3Var != null) {
            ik3Var.updateColors();
        }
        ol3 ol3Var = this.A0;
        if (ol3Var != null) {
            rm0 rm0Var = ol3Var.G0;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            sp0 sp0Var = ol3Var.A0;
            if (sp0Var != null) {
                sp0Var.e();
            }
            ol3Var.invalidate();
        }
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            dl4Var.updateColors();
        }
        hl3 hl3Var2 = this.D0;
        if (hl3Var2 != null && (dr8Var = hl3Var2.s0) != null) {
            dr8Var.c();
        }
        brc brcVar = this.b0;
        if (brcVar != null) {
            brcVar.updateColors();
        }
        t3a t3aVar = this.a0;
        if (t3aVar != null) {
            t3aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = vo2.o(getThemedColor(jwb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            vb vbVar = this.L0;
            if (z) {
                if (((ColorDrawable) vbVar.getForeground()).getColor() != o) {
                    ((ColorDrawable) this.L0.getForeground()).setColor(o);
                }
            } else {
                vbVar.setForeground(new ColorDrawable(o));
            }
        }
        gt4 gt4Var = this.u0;
        if (gt4Var != null) {
            gt4Var.updateColors();
        }
        gt4 gt4Var2 = this.v0;
        if (gt4Var2 != null) {
            gt4Var2.updateColors();
        }
        int i4 = jwb.d6;
        this.u4.a(getThemedColor(i4));
        dm3 dm3Var = this.L1;
        if (dm3Var != null) {
            dm3Var.updateColors();
        }
        cm3 cm3Var = this.M1;
        if (cm3Var != null) {
            cm3Var.setColor(jwb.x0(null, i4, false));
        }
        gk3 gk3Var = this.J1;
        if (gk3Var != null) {
            gk3Var.updateColors();
        }
        gk3 gk3Var2 = this.H1;
        if (gk3Var2 != null) {
            gk3Var2.updateColors();
        }
        y5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        pk3 pk3Var = this.F0;
        if (pk3Var != null) {
            pk3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(jwb.Vl)) != this.D4) {
            this.D4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        nl3 nl3Var = this.Y;
        if (nl3Var != null) {
            nl3Var.updateColors();
        }
    }

    public final boolean H3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!rjc.w(X1)) {
            return false;
        }
        ArrayList l = li7.s1(this.currentAccount).j4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !li7.s1(this.currentAccount).j4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void H4() {
        if (!this.R3) {
            xl5 xl5Var = this.r0;
            if (xl5Var != null) {
                if (xl5Var.W) {
                    return;
                }
                am.E2(xl5Var);
            }
            SpannableStringBuilder Q2 = am.Q2(jh6.N0("StoriesPremiumHint2").replace('\n', ' '), jwb.vj, 0, new kj3(this, (byte) 16), null);
            xl5 xl5Var2 = new xl5(getParentActivity(), 2);
            xl5Var2.r(8.0f);
            xl5Var2.d = 8000L;
            xl5Var2.j(true);
            xl5Var2.q(true);
            xl5Var2.h = am.q.x - am.M(148.0f);
            xl5Var2.u(Q2);
            xl5Var2.o(1.0f, -40.0f);
            xl5Var2.i(getThemedColor(jwb.uj));
            this.r0 = xl5Var2;
            xl5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, b1f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        xl5 xl5Var3 = this.q0;
        if (xl5Var3 != null) {
            xl5Var3.f(true);
        }
        ty n = li7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new da6(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        bkb D = bkb.D(getParentActivity(), this.currentAccount);
        D.y = new jk3(this);
        D.R(null);
    }

    public final void H5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.H5(int, boolean):void");
    }

    @Override
    public final void I(float f, int i) {
        t7 t7Var;
        if (i == 3 && (t7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (uma.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = rx6.d0(this.currentAccount).E;
                    String q0 = PremiumPreviewFragment.q0(2);
                    if (tL_help_premiumPromo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < tL_help_premiumPromo.video_sections.size()) {
                                if (tL_help_premiumPromo.video_sections.get(i2).equals(q0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            gf4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final void I2() {
        am.g3(new aj3(this, (byte) 7), 300L);
    }

    public final boolean I3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.f0[0].s;
            qh7 qh7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.D(null))) {
                qh7[] qh7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                qh7Var = qh7VarArr[c];
            }
            if (qh7Var != null) {
                if (qh7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean I4(zl3 zl3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (zl3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (L3(zl3Var)) {
                    return true;
                }
                qh7 s3 = s3(zl3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = li7.w5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (fi3.B(j) && (a1 = li7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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

    public final boolean I5(long j) {
        TLRPC.Chat M0;
        ik3 ik3Var;
        if ((this.U0 <= 1 && ((ik3Var = this.D1) == null || ik3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !fi3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || ve2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        ck.r0(this, jh6.M0(2131744960, null), jh6.M0(2131744952, null), null);
        return false;
    }

    public final boolean J2(zl3 zl3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int q3 = q3();
            int r3 = r3();
            if (i != 0 && i != q3 && i != r3 && zl3Var.a.canScrollVertically(-1)) {
                if (r3 < i && i < q3) {
                    int M = am.M(48.0f);
                    int i2 = i - r3;
                    int i3 = M / 2;
                    jq jqVar = zl3Var.b;
                    if (i2 < i3) {
                        jqVar.z(-i2);
                        return true;
                    }
                    jqVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / am.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                jq jqVar2 = zl3Var.b;
                if (i4 < 0) {
                    jqVar2.z(-i);
                    return true;
                }
                jqVar2.z(r3 - i);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean J3(int i) {
        char c;
        if (i == 0) {
            return F3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            li7 messagesController = getMessagesController();
            qh7[] qh7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.u2(qh7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean J4(zl3 zl3Var) {
        if (zl3Var == null) {
            return false;
        }
        if (L3(zl3Var)) {
            return true;
        }
        qh7 s3 = s3(zl3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = li7.w5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean K2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 != 15 && i2 != 16 && this.j2 == null && this.u2) {
            if (fi3.y(j)) {
                long j2 = -j;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                if (ve2.T(M0) && !M0.megagroup) {
                    if (!this.s2) {
                        TLRPC.Chat M02 = li7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((ve2.n(M02) || M02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = jh6.M0(2131745246, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M03;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        ceVar.U = jh6.M0(2131743663, null);
                    } else if (i3 == 2) {
                        ceVar.U = jh6.M0(2131746245, null);
                    } else {
                        ceVar.U = jh6.M0(2131752408, null);
                    }
                    alertDialog$Builder.g(jh6.M0(2131747489, null), null);
                    showDialog(ceVar);
                    return false;
                }
                return true;
            } else if (fi3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = jh6.M0(2131745246, null);
                    ce ceVar2 = alertDialog$Builder2.a;
                    ceVar2.S = M04;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        ceVar2.U = jh6.M0(2131743662, null);
                    } else if (i4 != 0) {
                        ceVar2.U = jh6.M0(2131746834, null);
                    } else {
                        ceVar2.U = jh6.M0(2131748834, null);
                    }
                    alertDialog$Builder2.g(jh6.M0(2131747489, null), null);
                    showDialog(ceVar2);
                    return false;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public final boolean K3() {
        if (this.E2 == null && this.p2 == null) {
            return true;
        }
        return false;
    }

    public final void K4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat != null) {
            if (ve2.r0(chat)) {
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
        if (am.R1()) {
            getNotificationCenter().k(ru7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final void L2(boolean z) {
        jq2 jq2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        dm3 dm3Var = this.L1;
        if (dm3Var != null && (jq2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            dm3Var.j(jq2Var, z2, z);
            this.S1.setTitle(jh6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean L3(zl3 zl3Var) {
        if (zl3Var != null && J3(zl3Var.s)) {
            return true;
        }
        return false;
    }

    public final void L4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.L4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void M2(defpackage.zl3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.M2(zl3):void");
    }

    public final void M3() {
        l31 l31Var = new l31(getParentActivity(), this.resourceProvider);
        l31Var.h(2131624009, new String[0]);
        l31Var.b.setText(jh6.M0(2131742288, null));
        e41.g(this, l31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void M4(long j, boolean z, qh7 qh7Var, int i, boolean z2) {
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
        if (qh7Var != null) {
            int i5 = qh7Var.j.get(j, Integer.MIN_VALUE);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 <= i2 && z2) {
            V4(true, true);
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
        if (qh7Var != null) {
            LongSparseIntArray longSparseIntArray = qh7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(qh7Var);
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
                S4(true, false);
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
                    zl3 zl3Var = this.f0[0];
                    bk3 bk3Var = zl3Var.c;
                    if (zl3Var.s == 0 && y3() && this.f0[0].w == 2) {
                        i4 = 1;
                    }
                    bk3Var.g1(i4, (int) this.O);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    am.g3(new aj3(this, (byte) 26), 200L);
                    return;
                }
            }
            V4(false, true);
        }
    }

    public final void N2() {
        getMessagesStorage().getClass();
    }

    public final void N3(int i) {
        Object obj;
        ggc G = this.D0.r0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e g0 = zs0.g0(i2, j);
            if (g0 == null) {
                g0 = ProfileActivity.b3(j);
            }
            presentFragment(g0);
        } else if (obj instanceof ca7) {
            ca7 ca7Var = (ca7) obj;
            Bundle bundle = new Bundle();
            int i3 = (ca7.B0(ca7Var.k) > 0L ? 1 : (ca7.B0(ca7Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = ca7Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", ca7.B0(message));
            } else {
                bundle.putLong("chat_id", -ca7.B0(message));
            }
            bundle.putInt("message_id", ca7Var.f1());
            hw1 hw1Var = new hw1(bundle);
            C3(hw1Var, ca7Var);
            presentFragment(hw1Var);
        }
    }

    public final void N4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(jwb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        X2();
    }

    public final void O2() {
        if (this.f0 != null) {
            int F2 = F2();
            int i = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i < zl3VarArr.length) {
                    zl3 zl3Var = zl3VarArr[i];
                    if (zl3Var != null) {
                        wl3 wl3Var = zl3Var.a;
                        wl3Var.setPadding(0, wl3Var.h3, 0, F2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void O3(int i) {
        Object obj;
        TLRPC.User user;
        q4a q4aVar = this.D0.r0;
        if (i >= q4aVar.a0 && i < q4aVar.b0) {
            ggc G = q4aVar.G(i);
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
            String M0 = jh6.M0(2131754165, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.a0(null, null, 2131754164, "\"" + rjc.r(user) + "\"");
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.j(jh6.M0(2131745979, null), new l92(this, (TLRPC.User) obj, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void O4(boolean z) {
        zl3[] zl3VarArr = this.f0;
        if (zl3VarArr != null && !this.U1) {
            for (zl3 zl3Var : zl3VarArr) {
                if (zl3Var.getVisibility() == 0) {
                    if (z) {
                        zj3 zj3Var = zl3Var.y;
                        zj3Var.D();
                        zj3Var.A = true;
                    }
                    zl3Var.b(z);
                    M2(zl3Var);
                }
            }
        }
        ol3 ol3Var = this.A0;
        if (ol3Var != null && ol3Var.getVisibility() == 0) {
            this.A0.d();
        }
    }

    public final void P2() {
        wb2 wb2Var = this.A1;
        if (wb2Var != null) {
            wb2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + am.M(9.0f) + am.M(7.0f));
        }
    }

    public final void P3(zl3 zl3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof ab5) {
            return;
        }
        boolean z = view instanceof xh3;
        if (z) {
            xh3 xh3Var = (xh3) view;
            if (xh3Var.n2) {
                j5(xh3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            E4(view, i, 0.0f, zl3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof btb)) {
            zl3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle k = ku2.k("forImport", true);
            k.putLongArray("result", new long[]{getUserConfig().e()});
            k.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                k.putString("title", string);
            }
            ji5 ji5Var = new ji5(k);
            ji5Var.X = new ck3(this);
            presentFragment(ji5Var);
            return;
        }
        if ((view instanceof zm3) && ((i2 = zl3Var.s) == 7 || i2 == 8)) {
            jm3 jm3Var = (jm3) zl3Var.d.N.get(0);
            if (jm3Var != null && jm3Var.a == 17) {
                tL_chatlists_chatlistUpdates = jm3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                qh7 qh7Var = getMessagesController().N[zl3Var.s - 7];
                if (qh7Var != null) {
                    int i5 = qh7Var.a;
                    ?? wz0Var = new wz0(this, false);
                    wz0Var.P1 = -1;
                    wz0Var.T1 = "";
                    wz0Var.U1 = new ArrayList();
                    wz0Var.W1 = "";
                    wz0Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    wz0Var.Z1 = arrayList;
                    wz0Var.q2 = -1;
                    wz0Var.t2 = -5;
                    wz0Var.P1 = i5;
                    wz0Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    wz0Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().I0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((qh7) arrayList2.get(i4)).a == i5) {
                                wz0Var.T1 = ((qh7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    wz0Var.V0();
                    showDialog(wz0Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((xh3) view).Y1;
            am.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        D4(view, i, zl3Var.d);
    }

    public final void P4(zl3 zl3Var) {
        int i;
        ao4 ao4Var;
        if (zl3Var.getVisibility() != 0) {
            return;
        }
        int i2 = zl3Var.d.w;
        if (zl3Var.s == 0 && y3() && zl3Var.a.getChildCount() == 0 && zl3Var.w == 2) {
            ((pa6) zl3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        zl3Var.d.getClass();
        zl3Var.d.Q();
        int b = zl3Var.d.b();
        if (b == 1 && i2 == 1 && zl3Var.d.d(0) == 5) {
            zl3Var.b(true);
        } else {
            zl3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                zl3Var.E.b(i2);
            }
        }
        try {
            wl3 wl3Var = zl3Var.a;
            if (this.Y2 == 0 && this.a3 == 0) {
                ao4Var = zl3Var.x;
            } else {
                ao4Var = null;
            }
            wl3Var.setEmptyView(ao4Var);
        } catch (Exception e) {
            lf4.g(e, true);
        }
        M2(zl3Var);
    }

    public final void Q2() {
        int i;
        zl3 zl3Var;
        boolean z = true;
        float p3 = p3(true);
        ol3 ol3Var = this.A0;
        if (ol3Var != null) {
            if (ol3Var.getAlpha() == p3) {
                z = false;
            }
            float U1 = am.U1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(U1);
            this.A0.setScaleY(U1);
            ol3 ol3Var2 = this.A0;
            if (p3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            ol3Var2.setVisibility(i);
            if (z && (zl3Var = this.f0[0]) != null) {
                zl3Var.a.requestLayout();
            }
        }
        p5();
    }

    public final void Q3() {
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).v()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(yk7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.t(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (li7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(ku2.k("destroyAfterSelect", true)));
        }
    }

    public final void Q4() {
        boolean z;
        float f = 0.0f;
        if (this.O != 0.0f && !(z = this.L)) {
            if (z) {
                f = -r3();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
            animatorSet.setInterpolator(r63.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void R2() {
        int i;
        int i2;
        float f = this.n.e;
        float U1 = am.U1(0.2f, 1.0f, f);
        kk3 kk3Var = this.E1;
        int i3 = 8;
        if (kk3Var != null) {
            kk3Var.setScaleX(U1);
            this.E1.setScaleY(U1);
            this.E1.setAlpha(f);
            kk3 kk3Var2 = this.E1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            kk3Var2.setVisibility(i2);
        }
        wb2 wb2Var = this.A1;
        if (wb2Var != null) {
            wb2Var.setAlpha(f);
            wb2 wb2Var2 = this.A1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            wb2Var2.setVisibility(i);
            this.A1.getFadeView().setAlpha(f);
            View fadeView = this.A1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void R3() {
        li7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    public final void R4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.R4(int):void");
    }

    public final void S2() {
        if (this.actionBar == null) {
            return;
        }
        gt4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e)));
    }

    public final void S3(ce[] ceVarArr) {
        fr2.e(ceVarArr, this, this.currentAccount, this.b3);
    }

    public final void S4(boolean z, boolean z2) {
        int i;
        int i2;
        sk3 sk3Var = this.H3;
        if (sk3Var != null && sk3Var.c()) {
            return;
        }
        if (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.L && !z2 && !this.F0.g()) {
            i2 = -am.M(81.0f);
        } else {
            i2 = 0;
        }
        zl3[] zl3VarArr = this.f0;
        if (z) {
            n17 n17Var = zl3VarArr[0].r;
            n17Var.b = 1;
            n17Var.d(i, i2, false, false);
            Q4();
            return;
        }
        zl3VarArr[0].c.g1(i, i2);
        Q4();
    }

    public final void T2() {
        float f;
        if (this.j0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        gt4.d(this.h0, gwb.C(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final void T3(ce ceVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            gu guVar = new gu(this, j, (byte) 14);
            Pattern pattern = ck.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = djc.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    hxb.X(textView, jwb.j5, null);
                    textView.setTextSize(1, 16.0f);
                    if (jh6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    zc0 zc0Var = new zc0((ewb) null);
                    zc0Var.s(am.M(12.0f));
                    lf0 lf0Var = new lf0(parentActivity);
                    lf0Var.setRoundRadius(am.M(20.0f));
                    if (jh6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(lf0Var, b1f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    ah4.w(textView2, jwb.E8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (jh6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(jh6.M0(2131748975, null));
                    boolean z = jh6.a0;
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
                    frameLayout.addView(textView2, b1f.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (jh6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, b1f.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (rjc.B(user)) {
                            zc0Var.p = 0.8f;
                            zc0Var.f(12);
                            lf0Var.n(null, null, zc0Var, user);
                        } else if (user.id == e2) {
                            zc0Var.p = 0.8f;
                            zc0Var.f(1);
                            lf0Var.n(null, null, zc0Var, user);
                        } else {
                            zc0Var.p = 1.0f;
                            zc0Var.q(user);
                            lf0Var.g(user, zc0Var);
                        }
                    } else {
                        zc0Var.p(chat);
                        lf0Var.g(chat, zc0Var);
                    }
                    textView.setText(am.V2(str));
                    alertDialog$Builder.j(jh6.M0(2131748995, null), new m0(guVar, (byte) 10));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        ck.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(ru7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void T4(String str, boolean z) {
        l5(true, false, true, false);
        g4a g4aVar = this.Z;
        if (g4aVar != null) {
            g4aVar.b(true);
        }
        nl3 nl3Var = this.Y;
        if (nl3Var != null) {
            nl3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void U2() {
        float f;
        if (uma.r.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        gt4.d(this.g0, gwb.C(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final void U3(float f, ValueAnimator valueAnimator) {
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

    public final void U4(float f) {
        zl3[] zl3VarArr;
        this.d0 = f;
        for (zl3 zl3Var : this.f0) {
            wl3 wl3Var = zl3Var.a;
            for (int i = 0; i < wl3Var.getChildCount(); i++) {
                View childAt = wl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= zl3Var.d.f + 1) {
                    childAt.setAlpha(f);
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
        gt4.d(this.k0, gwb.C(f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        pk3 pk3Var = this.F0;
        if (pk3Var != null) {
            pk3Var.invalidate();
        }
    }

    public final void V3() {
        if (this.f0 == null) {
            return;
        }
        if (!this.U1 && !this.isPaused) {
            this.S3 = false;
            getMessagesController().i5(null);
            O4(false);
            return;
        }
        this.S3 = true;
    }

    public final void V4(boolean z, boolean z2) {
        if (this.f0 != null && this.U1 != z) {
            if (z) {
                this.T1 = new ArrayList(o3(this.currentAccount, this.f0[0].s, this.Y2, false));
            } else {
                this.T1 = null;
            }
            this.U1 = z;
            zl3 zl3Var = this.f0[0];
            zl3Var.d.H = z;
            if (!z && z2) {
                boolean e0 = zl3Var.a.e0();
                zl3[] zl3VarArr = this.f0;
                if (e0) {
                    zl3VarArr[0].a.post(new aj3(this, (byte) 0));
                } else {
                    zl3VarArr[0].d.f();
                }
            }
        }
    }

    public final void W2() {
        gt4.d(this.m0, gwb.C(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final void W3(int i, uz5 uz5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            uz5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            ul3 ul3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence2 = this.H2;
            ik3 ik3Var = this.D1;
            if (ik3Var != null) {
                charSequence = ik3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            am3 am3Var = new am3(this.arguments);
            am3Var.E2 = ul3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    am3Var.F2 = null;
                } else {
                    am3Var.F2 = arrayList;
                    am3Var.G2 = null;
                    am3Var.O2 = false;
                    if (am3Var.D1 != null) {
                        am3Var.D2(charSequence);
                    } else {
                        am3Var.b4 = charSequence;
                    }
                }
            } else if (str != null) {
                am3Var.Z4(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    am3Var.H2 = null;
                } else {
                    am3Var.H2 = charSequence2;
                    am3Var.G2 = null;
                    am3Var.F2 = null;
                    if (am3Var.D1 != null) {
                        am3Var.D2(charSequence);
                    } else {
                        am3Var.b4 = charSequence;
                    }
                }
            }
            launchActivity.u0(am3Var, false, true);
        }
    }

    public final void W4(boolean z) {
        zl3 zl3Var;
        if (uma.o() > 1 && ae6.e(32768)) {
            zl3[] zl3VarArr = this.f0;
            if (z) {
                if (zl3VarArr != null && (zl3Var = zl3VarArr[0]) != null) {
                    zl3Var.setLayerType(2, null);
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
            if (zl3VarArr != null) {
                int i = 0;
                while (true) {
                    zl3[] zl3VarArr2 = this.f0;
                    if (i >= zl3VarArr2.length) {
                        break;
                    }
                    zl3 zl3Var2 = zl3VarArr2[i];
                    if (zl3Var2 != null) {
                        zl3Var2.setLayerType(0, null);
                        zl3Var2.setClipChildren(true);
                        zl3Var2.setClipToPadding(true);
                        zl3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            pk3 pk3Var = this.F0;
            if (pk3Var != null) {
                pk3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        sk3 sk3Var;
        vb vbVar;
        ol3 ol3Var;
        boolean z2;
        boolean z3;
        if (!this.s3 && (((sk3Var = this.H3) == null || !sk3Var.c()) && (((vbVar = this.L0) == null || vbVar.getVisibility() != 0) && ((ol3Var = this.A0) == null || !ol3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                ol3 ol3Var2 = this.A0;
                if (ol3Var2 != null && ol3Var2.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ol3 ol3Var3 = this.A0;
                if (ol3Var3 != null && ol3Var3.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                uma.m(this.currentAccount);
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
        vb vbVar;
        if (!this.l2 && ((vbVar = this.L0) == null || vbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        av4 av4Var = this.K3;
        if (av4Var != null) {
            ((bp6) av4Var.a).F.a(z, true);
        }
    }

    public final void X3() {
        li7.s1(this.currentAccount).j0(null);
    }

    public final void X4(float f) {
        zl3[] zl3VarArr = this.f0;
        int i = 0;
        if (zl3VarArr != null) {
            int paddingTop = zl3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                zl3[] zl3VarArr2 = this.f0;
                if (i2 >= zl3VarArr2.length) {
                    break;
                }
                zl3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.O) {
            this.O = f;
            e41 e41Var = this.q3;
            if (e41Var != null) {
                e41Var.l();
            }
            if (this.G3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
                xn xnVar = this.G3;
                float f2 = (int) f;
                float f3 = xnVar.f;
                xnVar.h = f2;
                xnVar.setTranslationY(f3 + f2);
                this.G3.setAlpha(i2f.a(currentActionBarHeight, 0.0f, 1.0f));
                xn xnVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                xnVar2.setVisibility(i);
            }
            a3();
            this.fragmentView.invalidate();
        }
    }

    public final void Y2() {
        S2();
        gt4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
        T2();
        W2();
        U2();
        V2();
    }

    public final void Y3() {
        if (this.h4.g()) {
            li7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
            r5();
        }
    }

    public final void Y4(float f) {
        this.z1 = f;
        y5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (uma.o() != 0) {
            ae6.e(32768);
        }
        p5();
    }

    public final void Z2() {
        int i;
        if (t3() > 0.5f) {
            i = 2131745362;
        } else {
            i = 2131745469;
        }
        String M0 = jh6.M0(i, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Z3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        HashSet hashSet2;
        if (i == 102) {
            getMessagesController().l0 = true;
            if (z) {
                hashSet2 = hashSet;
            } else {
                hashSet2 = null;
            }
            L4(arrayList, i, false, false, hashSet2);
            li7 messagesController = getMessagesController();
            messagesController.l0 = false;
            messagesController.getNotificationCenter().k(ru7.r, Boolean.TRUE);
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
        L4(arrayList, i, false, false, null);
    }

    public final void Z4(CharSequence charSequence, String str) {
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

    public final void a3() {
        float f;
        int i;
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - i2f.a(((-this.O) - r3()) / am.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.w3, this.h.e);
        float f2 = this.b.e;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - t3()) * a);
        this.Y.setAlpha(max2);
        nl3 nl3Var = this.Y;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        nl3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void a4(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        A3(false);
        if (i == 103 && ve2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || ve2.t0(chat2)) {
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
            V4(true, true);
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
                    am3.this.K4(i, j, chat2, z, z2);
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
            V4(false, true);
        }
    }

    public final void a5(float f) {
        if (uma.o() <= 0) {
            boolean z = o21.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (uma.o() > 1 && ae6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-am.M(40.0f));
                pk3 pk3Var = this.F0;
                if (pk3Var != null) {
                    pk3Var.setTranslationX(f2);
                }
                nl3 nl3Var = this.Y;
                if (nl3Var != null) {
                    nl3Var.setTranslationX(f2);
                }
                sk3 sk3Var = this.H3;
                if (sk3Var != null && sk3Var.getFragmentView() != null && !this.E) {
                    this.H3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.d4;
            float f4 = (-am.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            pk3 pk3Var2 = this.F0;
            if (pk3Var2 != null) {
                pk3Var2.setScaleX(f5);
                this.F0.setScaleY(f5);
                this.F0.setTranslationX(f4);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            nl3 nl3Var2 = this.Y;
            if (nl3Var2 != null) {
                nl3Var2.setTranslationX(f4);
                this.Y.setScaleX(f5);
                this.Y.setScaleY(f5);
            }
            sk3 sk3Var2 = this.H3;
            if (sk3Var2 != null && sk3Var2.getFragmentView() != null) {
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

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.Xk));
        hashSet.add(Integer.valueOf(jwb.Wk));
        hashSet.add(Integer.valueOf(jwb.bl));
        hashSet.add(Integer.valueOf(jwb.al));
        hashSet.add(Integer.valueOf(jwb.Zk));
        hashSet.add(Integer.valueOf(jwb.Yk));
        hashSet.add(Integer.valueOf(jwb.Ri));
        hashSet.add(Integer.valueOf(jwb.g8));
        hashSet.add(Integer.valueOf(jwb.Ne));
        hashSet.add(Integer.valueOf(jwb.Hj));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.Me));
        hashSet.add(Integer.valueOf(jwb.Le));
        hashSet.add(Integer.valueOf(jwb.Ke));
        hashSet.add(Integer.valueOf(jwb.Je));
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.uj));
        hashSet.add(Integer.valueOf(jwb.vj));
        hashSet.add(Integer.valueOf(jwb.T8));
        hashSet.add(Integer.valueOf(jwb.f9));
        hashSet.add(Integer.valueOf(jwb.W8));
        hashSet.add(Integer.valueOf(jwb.V8));
        hashSet.add(Integer.valueOf(jwb.U8));
        hashSet.add(Integer.valueOf(jwb.S9));
        hashSet.add(Integer.valueOf(jwb.R9));
        hashSet.add(Integer.valueOf(jwb.g9));
        hashSet.add(Integer.valueOf(jwb.m9));
        hashSet.add(Integer.valueOf(jwb.Xl));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.e9));
        hashSet.add(Integer.valueOf(jwb.d9));
        hashSet.add(Integer.valueOf(jwb.c9));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.M7));
        hashSet.add(Integer.valueOf(jwb.N7));
        hashSet.add(Integer.valueOf(jwb.h9));
        hashSet.add(Integer.valueOf(jwb.n9));
        hashSet.add(Integer.valueOf(jwb.l9));
        hashSet.add(Integer.valueOf(jwb.Y8));
        hashSet.add(Integer.valueOf(jwb.o9));
        hashSet.add(Integer.valueOf(jwb.j9));
        hashSet.add(Integer.valueOf(jwb.k9));
        hashSet.add(Integer.valueOf(jwb.L7));
        hashSet.add(Integer.valueOf(jwb.b8));
        hashSet.add(Integer.valueOf(jwb.a8));
        hashSet.add(Integer.valueOf(jwb.Z7));
        hashSet.add(Integer.valueOf(jwb.Y7));
        hashSet.add(Integer.valueOf(jwb.X7));
        hashSet.add(Integer.valueOf(jwb.W7));
        hashSet.add(Integer.valueOf(jwb.V7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.K7));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.p6));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.k7));
        hashSet.add(Integer.valueOf(jwb.ok));
        hashSet.add(Integer.valueOf(jwb.Z5));
        hashSet.add(Integer.valueOf(jwb.B9));
        hashSet.add(Integer.valueOf(jwb.z9));
        hashSet.add(Integer.valueOf(jwb.A9));
        hashSet.add(Integer.valueOf(jwb.y9));
        hashSet.add(Integer.valueOf(jwb.x9));
        hashSet.add(Integer.valueOf(jwb.w9));
        hashSet.add(Integer.valueOf(jwb.v9));
        hashSet.add(Integer.valueOf(jwb.u9));
        hashSet.add(Integer.valueOf(jwb.t9));
        hashSet.add(Integer.valueOf(jwb.s9));
        hashSet.add(Integer.valueOf(jwb.r9));
        hashSet.add(Integer.valueOf(jwb.q9));
        hashSet.add(Integer.valueOf(jwb.p9));
        hashSet.add(Integer.valueOf(jwb.i9));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.b9));
        hashSet.add(Integer.valueOf(jwb.a9));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.U9));
        hashSet.add(Integer.valueOf(jwb.T9));
        hashSet.add(Integer.valueOf(jwb.wi));
        hashSet.add(Integer.valueOf(jwb.I5));
        hashSet.add(Integer.valueOf(jwb.E8));
        hashSet.add(Integer.valueOf(jwb.G8));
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
            float U1 = am.U1(0.98f, 1.0f, f2);
            this.a0.setScaleX(U1);
            this.a0.setScaleY(U1);
            this.a0.setAlpha(f2);
            t3a t3aVar = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            t3aVar.setVisibility(i2);
        }
        brc brcVar = this.b0;
        on0 on0Var = this.s;
        if (brcVar != null) {
            float f3 = 1.0f - on0Var.e;
            brcVar.setAlpha(f3);
            brc brcVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            brcVar2.setVisibility(i);
        }
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            float f4 = on0Var.e;
            dl4Var.setAlpha(f4);
            dl4 dl4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            dl4Var2.setVisibility(i3);
        }
    }

    public final void b4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", djc.h(this.currentAccount).e());
        presentFragment(new hw1(bundle));
    }

    public final void b5(zl3 zl3Var, float f) {
        int i;
        if (this.U != f) {
            this.U = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            zl3Var.a.setViewsOffset(f);
            wl3 wl3Var = zl3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            wl3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > am.M(90.0f) && !this.V) {
                pk3 pk3Var = this.F0;
                ValueAnimator valueAnimator = pk3Var.I0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    pk3Var.i(pk3Var.q0, true);
                    this.V = true;
                    getOrCreateStoryViewer().s(new kj3(this, (byte) 0));
                }
            }
        }
    }

    public final void c3(boolean z) {
        int i;
        int i2;
        if (this.D0 != null && this.actionBar != null) {
            int i3 = am.n;
            int M = am.M(this.a);
            int i4 = this.q4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.b0 != null) {
                i = am.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            dm3 dm3Var = this.L1;
            if (dm3Var != null) {
                i2 = (int) dm3Var.c(am.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            hl3 hl3Var = this.D0;
            SparseArray sparseArray = hl3Var.h;
            hl3Var.W0 = i7;
            hl3Var.X0 = i3;
            k3a k3aVar = hl3Var.b0;
            if (z) {
                k3aVar.x1(0, i7, 0, i3);
            } else {
                k3aVar.setPadding(0, i7, 0, i3);
            }
            hl3Var.P0.j(hl3Var.W0, hl3Var.X0, z);
            p4a p4aVar = hl3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p4aVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = hl3Var.W0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != hl3Var.X0) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = hl3Var.X0;
                p4aVar.requestLayout();
            }
            c5a.P(hl3Var.i0, hl3Var.l0, hl3Var.W0, hl3Var.X0, z);
            c5a.P(hl3Var.n0, hl3Var.q0, hl3Var.W0, hl3Var.X0, z);
            c5a.P(hl3Var.u0, hl3Var.x0, hl3Var.W0, hl3Var.X0, z);
            dr8 dr8Var = hl3Var.s0;
            int i10 = hl3Var.W0;
            int i11 = hl3Var.X0;
            dr8Var.setClipToPadding(false);
            whc whcVar = dr8Var.c;
            dr8Var.K = z;
            dr8Var.setPadding(0, i10, 0, i11);
            if (z) {
                whcVar.x1(0, i10, 0, i11);
            } else {
                whcVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) whcVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            dr8Var.K = false;
            p3a p3aVar = hl3Var.J0;
            if (p3aVar != null) {
                p3aVar.b(hl3Var.W0, hl3Var.X0, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof kk4) {
                    ((kk4) view).j(hl3Var.W0, hl3Var.X0, z);
                }
            }
            for (int i13 = 0; i13 < hl3Var.getChildCount(); i13++) {
                if (hl3Var.getChildAt(i13) instanceof kk4) {
                    ((kk4) hl3Var.getChildAt(i13)).j(hl3Var.W0, hl3Var.X0, z);
                }
            }
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        rx6 d0 = rx6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new gd7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void c5() {
        getContactsController().B();
        ws wsVar = new ws(getParentActivity(), this.currentAccount, getResourceProvider(), new fg3(this, r1, (byte) 2), new kf3(r1, (byte) 2));
        vy0 i = zr8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = wsVar;
        i.S0 = (byte) 49;
        i.show();
        vy0[] vy0VarArr = {i};
        i.H(jwb.h5);
    }

    @Override
    public final boolean canBeginSlide() {
        ol3 ol3Var;
        if (!this.H3.c()) {
            if (this.T0 == 3 && (ol3Var = this.A0) != null && ol3Var.getVisibility() == 0 && this.A0.L > 0) {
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
            hl3 hl3Var = this.D0;
            if (hl3Var != null) {
                hl3Var.R();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final a createActionBar(Context context) {
        e30 e30Var = new e30(this, context, this.resourceProvider, (byte) 1);
        e30Var.setAllowOverlayTitle(true);
        e30Var.H0 = true;
        if (e30Var.G0 == null) {
            b6 b6Var = new b6(e30Var.getContext(), (byte) 0);
            e30Var.G0 = b6Var;
            e30Var.addView(b6Var);
        }
        hxb.l(e30Var, 3, jwb.t8, getResourceProvider());
        hxb.a(e30Var, jwb.z8, getResourceProvider(), true);
        hxb.l(e30Var, 1, jwb.v8, getResourceProvider());
        hxb.b(e30Var, jwb.y8, getResourceProvider(), true);
        if (e30Var.A1 == null) {
            c6 c6Var = new c6(e30Var, e30Var.getContext(), e30Var.K0, e30Var.P0);
            e30Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            e30Var.addView(e30Var.A1);
        }
        e30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(am.M(4.0f));
        e30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-am.M(3.0f));
        if (!this.inPreviewMode && (!am.R1() || this.Y2 == 0 || G3())) {
            return e30Var;
        }
        e30Var.setOccupyStatusBar(false);
        return e30Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.createView(android.content.Context):android.view.View");
    }

    public final void d3() {
        if (this.L1 != null) {
            float U1 = am.U1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(U1);
            this.L1.setScaleY(U1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = li7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new oo0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean d5(defpackage.xh3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.d5(xh3):boolean");
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof fy0) && super.dismissDialogOnPause(dialog)) {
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

    public final void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            b6d.a(getParentActivity(), new qd(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
        }
    }

    public final void e5(boolean z) {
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
        t7 t7Var = this.n0;
        if (z) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        t7 t7Var2 = this.n0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(t7Var2, property, f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new yk3(this, z, (byte) 1));
        this.V3.start();
    }

    public final void f3() {
        if (am.R1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.s(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                hl3 hl3Var = this.D0;
                if (hl3Var != null) {
                    hl3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
                return;
            }
            return;
        }
        this.X1 = true;
    }

    public final void f4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        fy0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void f5() {
        if (!this.B0 && getMessagesController().N0 && getMessagesController().p3 && this.A0 != null && getMessagesController().T0().isEmpty() && !this.isPaused && getUserConfig().Q && !this.inPreviewMode) {
            SharedPreferences e1 = li7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                am.g3(new aj3(this, (byte) 2), 1000L);
            }
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        uz5 uz5Var = this.M0;
        if (uz5Var != null) {
            uz5Var.v();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.o0) {
            aVar.s(true);
            this.s3 = false;
            t5(true, true);
        }
    }

    public final void g4(float f, ValueAnimator valueAnimator) {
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

    public final void g5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.g5():void");
    }

    @Override
    public final dq5 getBackButtonState() {
        if (!G3() && !this.H3.f) {
            return dq5.b;
        }
        return dq5.a;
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
        ofFloat2.addUpdateListener(new dj3(this, (byte) 1));
        this.g4.setInterpolator(r63.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3(String str) {
        if (this.actionBar.d(str)) {
            return;
        }
        s6 u = this.actionBar.u(str);
        boolean z = this.X;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new oe0(true));
            hxb.s(this.i1, jwb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = jwb.z8;
            hxb.R(imageView2, jwb.f0(getThemedColor(i), 1, -1), null, hxb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new fj3(this, (byte) 5));
            u.addView(this.i1, b1f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(am.o());
        this.j1.setTextColor(getThemedColor(jwb.y8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        u.addView(numberTextView2, b1f.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new y52((byte) 3));
        this.m1 = u.f(100, 2131232303, am.M(48.0f));
        this.n1 = u.f(104, 2131232266, am.M(48.0f));
        this.o1 = u.f(107, 2131232061, am.M(48.0f));
        this.l1 = u.g(102, 2131232118, am.M(48.0f), jh6.M0(2131751557, null));
        t7 g = u.g(0, 2131231250, am.M(48.0f), jh6.M0(2131754834, null));
        u.addView(new View(getParentActivity()), b1f.o(5, -1));
        this.s1 = g.e(105, 2131232061, jh6.M0(2131754157, null));
        this.p1 = g.e(108, 2131232303, jh6.M0(2131751412, null));
        this.q1 = g.e(109, 2131232056, jh6.M0(2131750771, null));
        this.r1 = g.e(110, 2131232339, jh6.M0(2131750669, null));
        this.u1 = g.e(101, 2131232225, jh6.M0(2131748408, null));
        this.t1 = g.e(103, 2131232102, jh6.M0(2131752048, null));
        this.v1 = g.e(106, 2131232077, jh6.M0(2131753678, null));
        this.n1.setOnLongClickListener(new jj3(this, (byte) 1));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(g);
        q5(false);
    }

    public final void h4() {
        presentFragment(new PrivacySettingsActivity());
        am.i3(this.parentLayout, "newChatsRow");
    }

    public final void h5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = jh6.M0(2131749049, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = am.V2(jh6.M0(2131749050, null));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    alertDialog$Builder.j(jh6.M0(2131749280, null), new gj3(this, (byte) 5));
                    showDialog(ceVar, new cj3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    public final void i3() {
        int i;
        hl3 hl3Var = this.D0;
        if ((hl3Var != null && hl3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.p2 != null) {
            i = 2;
        } else if (!this.n2) {
            i = 1;
        } else {
            i = 0;
        }
        hl3 hl3Var2 = new hl3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new a55(this));
        this.D0 = hl3Var2;
        this.glassEngine.c(hl3Var2);
        ((tl3) this.fragmentView).addView(this.D0, this.C0);
        hl3 hl3Var3 = this.D0;
        hl3Var3.e0.V = new jl3(this);
        hl3Var3.l0.setOnItemClickListener(new gj3(this, (byte) 0));
        this.D0.q0.setOnItemClickListener(new gj3(this, (byte) 1));
        this.D0.x0.setOnItemClickListener(new hj3(this, (byte) 0));
        this.D0.q0.setOnItemLongClickListener(new gj3(this, (byte) 2));
        this.D0.b0.setOnItemClickListener(new gj3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new ck3(this));
        this.D0.setFilteredSearchViewDelegate(new gj3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.w4);
    }

    public final void i4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void i5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.i5(long, android.view.View):void");
    }

    @Override
    public final boolean isLightStatusBar() {
        sk3 sk3Var;
        if (!this.l2 && (sk3Var = this.H3) != null && sk3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (vo2.h(getThemedColor(jwb.d6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final v45 j() {
        return this.s4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new cl3(this, parentActivity);
                FrameLayout.LayoutParams d = b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((tl3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void j4() {
        PasskeysActivity.g0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void j5(long j, View view) {
        String str;
        e41 K;
        int i = -this.N3;
        this.N3 = i;
        am.D3(i, view, null);
        gy0.APP_ERROR.a();
        if (j >= 0) {
            str = rjc.r(li7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().N3()) {
            K = m41.b0(this).Q(2131624214, 36, am.V2(jh6.a0(null, null, 2131743334, str)));
        } else {
            K = m41.b0(this).K(2131624214, am.V2(jh6.a0(null, null, 2131743334, str)), jh6.M0(2131743333, null), new kj3(this, (byte) 3));
        }
        K.j();
    }

    public final void k3(final long j, final long j2, boolean z, final z7c z7cVar) {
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
                        if (fi3.B(j)) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (X1 != null) {
                                M0 = jh6.M0(2131745246, null);
                                b0 = jh6.b0(this.h2, rjc.r(X1));
                                M02 = jh6.M0(2131745290, null);
                            } else {
                                return;
                            }
                        } else if (fi3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = jh6.M0(2131745246, null);
                                b0 = jh6.b0(this.i2, jh6.M0(2131745557, null));
                                M02 = jh6.M0(2131745290, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.h2 != null) {
                                    M0 = jh6.M0(2131745246, null);
                                    b0 = jh6.b0(this.h2, rjc.r(X12));
                                    M02 = jh6.M0(2131745290, null);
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
                                    M0 = jh6.M0(2131754359, null);
                                    b0 = jh6.b0(this.j2, str);
                                    M02 = jh6.M0(2131754479, null);
                                } else {
                                    M0 = jh6.M0(2131745246, null);
                                    b0 = jh6.b0(this.i2, str);
                                    M02 = jh6.M0(2131745290, null);
                                }
                            } else {
                                return;
                            }
                        }
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        ceVar.U = am.V2(b0);
                        alertDialog$Builder.j(M02, new ud() {
                            @Override
                            public final void p(ce ceVar2, int i2) {
                                am3.this.k3(j, j2, false, z7cVar);
                            }
                        });
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        if (showDialog(ceVar) == null) {
                            ceVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable sg2Var = new sg2(this, j, new v40(this, j, j2, z7cVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        n5(getMessagesController().M0(Long.valueOf(-j)), sg2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = jh6.a0(null, null, 2131754059, rjc.k(X13, true), rjc.k(X14, true));
                    ce ceVar2 = alertDialog$Builder2.a;
                    ceVar2.S = a0;
                    ceVar2.U = TextUtils.concat(am.V2(jh6.a0(null, null, 2131754060, rjc.k(X13, true), rjc.k(X14, true))));
                    alertDialog$Builder2.j(jh6.a0("Send", null, 2131745290, new Object[0]), new lv2(sg2Var, (byte) 23));
                    alertDialog$Builder2.g(jh6.a0("Cancel", null, 2131752564, new Object[0]), new sma((byte) 1));
                    showDialog(ceVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(yk7.a(j, j2));
                    if (this.E2.t(this, arrayList, null, false, this.L2, this.M2, this.N2, z7cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (fi3.D(j)) {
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
                if (ve2.N(M04) && ve2.w(1, M04)) {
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
            ce ceVar3 = new ce(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new xj3(this, ceVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                ceVar3.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void k4() {
        li7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        r5();
    }

    public final void k5(boolean z) {
        if (this.f0 != null && this.O3 != z) {
            this.O3 = z;
            int i = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i < zl3VarArr.length) {
                    if (z) {
                        zl3VarArr[i].a.setScrollbarFadingEnabled(false);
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

    public final void l3(Canvas canvas, int i) {
        iq5 iq5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (iq5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) iq5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void l4() {
        li7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        r5();
    }

    public final void l5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.l5(boolean, boolean, boolean, boolean):void");
    }

    public final void m3(long j, boolean z) {
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i < zl3VarArr.length) {
                    int childCount = zl3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.f0[i].a.getChildAt(i2);
                            if (childAt instanceof xh3) {
                                xh3 xh3Var = (xh3) childAt;
                                if (xh3Var.getDialogId() == j) {
                                    xh3Var.c0(z, true);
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

    public final void m4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        li7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        r5();
    }

    public final void m5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !uma.w) {
            if (!this.L || this.F0.g()) {
                u8a[] u8aVarArr = new u8a[1];
                TLRPC.User f = djc.h(djc.t0).f();
                kua titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.F3.f();
                    Drawable drawable = this.F3.f[0];
                    Rect rect = am.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - am.M(16.0f);
                    i = am.M(4.0f) + (rect.centerX() - am.M(16.0f));
                    xn xnVar = this.G3;
                    if (xnVar != null) {
                        xnVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                tk3 tk3Var = new tk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), u8aVarArr);
                if (f != null && fi3.g(f.emoji_status) > 0) {
                    tk3Var.setExpireDateHint(fi3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    tk3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof pm) {
                        l = Long.valueOf(((pm) drawable2).h());
                    } else {
                        l = null;
                    }
                    tk3Var.setSelected(l);
                }
                tk3Var.setSaveState(1);
                tk3Var.y(this.F3, titleTextView);
                uk3 uk3Var = new uk3(this, tk3Var);
                this.N0 = uk3Var;
                u8aVarArr[0] = uk3Var;
                uk3Var.showAsDropDown(this.actionBar, am.M(16.0f), i2, 48);
                u8aVarArr[0].a();
            }
        }
    }

    public final void n4() {
        li7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        r5();
    }

    public final void n5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.n5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final java.util.ArrayList o3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.o3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void o4(xk0 xk0Var) {
        ArrayList arrayList = xk0Var.c;
        if (arrayList.size() == 1) {
            a35 a35Var = new a35(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            a35Var.V0(true);
            showDialog(a35Var);
            return;
        }
        d25.a1(false, xk0Var);
    }

    public final void o5(boolean z) {
        zl3[] zl3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            zl3VarArr = this.f0;
            if (i2 >= zl3VarArr.length) {
                break;
            }
            zl3VarArr[i2].a.G0();
            i2++;
        }
        if (z && zl3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = zl3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().T0().size()) {
            qh7 qh7Var = (qh7) getMessagesController().T0().get(this.f0[c].h);
            boolean d = qh7Var.d();
            zl3[] zl3VarArr2 = this.f0;
            if (d) {
                zl3 zl3Var = zl3VarArr2[c];
                zl3Var.s = this.T0;
                wl3 wl3Var = zl3Var.a;
                int i4 = wl3.D3;
                wl3Var.K1();
            } else {
                if (zl3VarArr2[c ^ 1].s == 7) {
                    zl3VarArr2[c].s = 8;
                } else {
                    zl3VarArr2[c].s = 7;
                }
                zl3VarArr2[c].a.setScrollEnabled(true);
                li7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                qh7[] qh7VarArr = messagesController.N;
                qh7 qh7Var2 = qh7VarArr[c2];
                if (qh7Var2 != qh7Var) {
                    qh7VarArr[c2] = qh7Var;
                    int i5 = c2 ^ 1;
                    if (qh7VarArr[i5] == qh7Var) {
                        qh7VarArr[i5] = null;
                    }
                    if (qh7VarArr[c2] == null) {
                        if (qh7Var2 != null) {
                            qh7Var2.k.clear();
                            qh7Var2.l.clear();
                        }
                    } else {
                        messagesController.i5(null);
                    }
                }
            }
            zl3[] zl3VarArr3 = this.f0;
            if (zl3VarArr3.length > 1) {
                zl3VarArr3[1].F = qh7Var.p;
            }
            zl3 zl3Var2 = zl3VarArr3[c];
            fk3 fk3Var = zl3Var2.d;
            fk3Var.h = zl3Var2.s;
            fk3Var.f();
            zl3 zl3Var3 = this.f0[c];
            bk3 bk3Var = zl3Var3.c;
            if (zl3Var3.s == 0 && y3() && this.f0[c].w == 2) {
                i = 1;
            }
            bk3Var.g1(i, (int) this.O);
            M2(this.f0[c]);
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
                hl3 hl3Var = this.D0;
                if (hl3Var != null) {
                    hl3Var.R();
                    return false;
                }
            }
        } else {
            uz5 uz5Var = this.M0;
            if (uz5Var != null) {
                if (z) {
                    uz5Var.v();
                    this.M0 = null;
                    return false;
                }
            } else {
                ol3 ol3Var = this.A0;
                if (ol3Var != null && ol3Var.n) {
                    if (z) {
                        ol3Var.setIsEditing(false);
                        e5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.C()) {
                        if (z) {
                            hl3 hl3Var2 = this.D0;
                            if (hl3Var2 != null && hl3Var2.getVisibility() == 0) {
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
                        ol3 ol3Var2 = this.A0;
                        if (ol3Var2 != null && ol3Var2.getVisibility() == 0 && !this.j3) {
                            ol3 ol3Var3 = this.A0;
                            if (!ol3Var3.Q && !this.o3) {
                                ArrayList arrayList = ol3Var3.h;
                                if (!arrayList.isEmpty() && ol3Var3.M != ((nj4) arrayList.get(0)).a) {
                                    if (z) {
                                        ol3 ol3Var4 = this.A0;
                                        ArrayList arrayList2 = ol3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            ol3Var4.i((nj4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        ik3 ik3Var = this.D1;
                        if (ik3Var != null && ik3Var.T0()) {
                            if (z) {
                                this.D1.M0(true);
                            }
                        } else {
                            pk3 pk3Var = this.F0;
                            if (pk3Var.P == 0 && pk3Var.T.K0() != 0) {
                                pk3Var.h.C0(0);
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
        vb vbVar;
        ol3 ol3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.s(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                hl3 hl3Var = this.D0;
                if (hl3Var != null) {
                    hl3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
            AnimatorSet animatorSet = this.y1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.L && (ol3Var = this.A0) != null && ol3Var.getVisibility() == 0 && this.r.f) {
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
        if (!isInPreviewMode() && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        X2();
        this.s0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        xl5 xl5Var;
        super.onBecomeFullyVisible();
        if (G3()) {
            SharedPreferences e1 = li7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                li7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                c5();
            }
        }
        if (this.s0 && !this.t0 && (xl5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            xl5Var.w();
        }
        am.g3(new kj3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        uz5 uz5Var = this.M0;
        if (uz5Var != null) {
            uz5Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ce ceVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (ceVar = this.V1) != null && dialog == ceVar && getParentActivity() != null) {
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
            this.W1 = li7.f1().getBoolean("askAboutContacts", true);
            uma.t();
        }
        ru7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new k7d(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.c(ru7.n4);
            if (!this.n2) {
                this.L3.c(ru7.N4);
                this.L3.c(ru7.F4);
                this.L3.b(ru7.S2);
                this.L3.b(ru7.f2);
            }
            k7d k7dVar = this.L3;
            k7dVar.b(ru7.r);
            k7dVar.b(ru7.P2);
            k7dVar.b(ru7.Q2);
            k7dVar.b(ru7.R2);
            k7dVar.b(2);
            k7dVar.b(ru7.a0);
            k7dVar.b(ru7.N);
            k7dVar.b(ru7.J2);
            k7dVar.b(ru7.j0);
            k7dVar.b(ru7.h0);
            k7dVar.b(ru7.I);
            k7dVar.b(ru7.J);
            k7dVar.b(ru7.L);
            k7dVar.b(ru7.R0);
            k7dVar.b(ru7.u0);
            k7dVar.b(ru7.v5);
            k7dVar.b(ru7.U0);
            k7dVar.b(ru7.V1);
            k7dVar.b(ru7.g5);
            k7dVar.b(ru7.L2);
            k7dVar.b(ru7.f0);
            k7dVar.b(ru7.u1);
            k7dVar.b(ru7.d5);
            k7dVar.b(ru7.e5);
            k7dVar.b(ru7.M);
            k7dVar.b(ru7.r5);
            k7dVar.b(ru7.k5);
            this.L3.c(ru7.p0);
        }
        k7d k7dVar2 = this.L3;
        k7dVar2.b(ru7.v);
        k7dVar2.b(ru7.X4);
        k7dVar2.b(ru7.f5);
        k7dVar2.b(ru7.V);
        k7dVar2.b(ru7.Q4);
        k7dVar2.b(ru7.y5);
        k7dVar2.b(ru7.A5);
        k7dVar2.b(ru7.c3);
        k7dVar2.b(ru7.g3);
        k7dVar2.b(ru7.l5);
        k7dVar2.b(ru7.B3);
        k7dVar2.b(ru7.D3);
        k7dVar2.b(ru7.X5);
        k7dVar2.b(ru7.Y5);
        k7dVar2.b(ru7.T3);
        k7dVar2.b(ru7.U3);
        if (this.T0 == 0) {
            this.L3.b(ru7.E5);
            this.L3.b(ru7.R1);
        }
        y4(getAccountInstance());
        meb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new pdb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            kb3 kb3Var = this.X3;
            if (kb3Var.getParent() != null) {
                ((ViewGroup) kb3Var.getParent()).removeView(kb3Var);
            }
            this.X3 = null;
        }
        if (G3()) {
            meb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            b1a F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        zk0 a = zk0.a(this.currentAccount);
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
                boolean z2 = o21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new sf(a, (byte) 3));
            }
        }
        if (this.X) {
            i = am.M(72.0f);
        } else {
            i = 0;
        }
        this.o4 = i;
        if (this.X) {
            i2 = am.M(64.0f);
        }
        this.p4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        am.r(this.T3);
        am.r(this.Q3);
        this.P3.Q();
        super.onFragmentDestroy();
        k7d k7dVar = this.L3;
        if (k7dVar != null) {
            k7dVar.a();
            this.L3 = null;
        }
        ik3 ik3Var = this.D1;
        if (ik3Var != null) {
            ik3Var.f1();
        }
        oma omaVar = this.I2;
        if (omaVar != null) {
            omaVar.j();
        }
        fg3 fg3Var = this.J2;
        if (fg3Var != null) {
            am.r(fg3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = e35.h1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            ik3 ik3Var = this.D1;
            int i = 0;
            if (ik3Var != null && ik3Var.T0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    zl3[] zl3VarArr = this.f0;
                    if (i >= zl3VarArr.length) {
                        break;
                    }
                    zl3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(0.0f);
                    e41 e41Var = this.q3;
                    if (e41Var != null) {
                        e41Var.l();
                    }
                }
                hl3 hl3Var = this.D0;
                if (hl3Var != null) {
                    hl3Var.setTranslationY(this.J0);
                    return;
                }
                return;
            }
            while (true) {
                zl3[] zl3VarArr2 = this.f0;
                if (i >= zl3VarArr2.length) {
                    break;
                }
                zl3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(f);
                e41 e41Var2 = this.q3;
                if (e41Var2 != null) {
                    e41Var2.l();
                }
            }
            hl3 hl3Var2 = this.D0;
            if (hl3Var2 != null) {
                hl3Var2.setTranslationY(this.K0 + this.J0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        am.r(this.Q3);
        this.P3.Q();
        e41 e41Var = this.T;
        if (e41Var != null) {
            e41Var.b();
            this.T = null;
        }
        sk3 sk3Var = this.H3;
        if (sk3Var != null) {
            sk3Var.r = true;
            zk3 zk3Var = sk3Var.a;
            if (zk3Var != null) {
                zk3Var.onPause();
            }
        }
        uz5 uz5Var = this.M0;
        if (uz5Var != null) {
            uz5Var.v();
        }
        ik3 ik3Var = this.D1;
        if (ik3Var != null) {
            ik3Var.h1();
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
            zl3[] zl3VarArr = this.f0;
            if (i < zl3VarArr.length) {
                zl3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        jc0 jc0Var;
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
                                pw7.n(this.currentAccount).Y();
                                break;
                            } else {
                                aw7.y0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                us5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                am.f3(new kj3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = li7.f1().edit();
                                this.W1 = false;
                                edit.putBoolean("askAboutContacts", false).commit();
                                break;
                            }
                    }
                }
            }
            if (this.B0) {
                this.B0 = false;
                f5();
            }
        } else if (i == 4) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (jc0Var = FilesMigrationService.e) != null) {
                jc0Var.y0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        am3 am3Var;
        zl3 zl3Var;
        fk3 fk3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        v4a v4aVar;
        vb vbVar;
        super.onResume();
        x4();
        pk3 pk3Var = this.F0;
        char c = 0;
        if (pk3Var != null) {
            ArrayList arrayList = pk3Var.y;
            meb mebVar = pk3Var.s;
            mebVar.k(mebVar.g);
            mebVar.k(mebVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = mebVar.x(((vi3) arrayList.get(i)).c);
                if (x != null) {
                    mebVar.Z(x);
                }
            }
        }
        sk3 sk3Var = this.H3;
        if (sk3Var != null) {
            sk3Var.r = false;
            zk3 zk3Var = sk3Var.a;
            if (zk3Var != null) {
                zk3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).v() && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i2 >= zl3VarArr.length) {
                    break;
                }
                zl3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    zl3[] zl3VarArr2 = this.f0;
                    if (i3 >= zl3VarArr2.length) {
                        break;
                    }
                    zl3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        G5(-1, false);
        ik3 ik3Var = this.D1;
        if (ik3Var != null) {
            ik3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        hl3 hl3Var = this.D0;
        if (hl3Var != null && (v4aVar = hl3Var.e0) != null) {
            v4aVar.f();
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
                if ((i4 <= 28 || o21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                am3Var = this;
                ax2 ax2Var = new ax2(am3Var, z4, z2, z3, parentActivity);
                if (am3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                am.g3(ax2Var, j);
            } else {
                am3Var = this;
            }
        } else {
            am3Var = this;
            if (!am3Var.n2 && am3Var.Y2 == 0 && am3Var.a3 == 0 && ncf.b() && !ncf.a()) {
                if (am3Var.getParentActivity() != null) {
                    if (!li7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(am3Var.getParentActivity());
                        int i5 = jwb.L5;
                        alertDialog$Builder.l(2131624119, 72, am3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, am3Var.getResourceProvider());
                        String M0 = jh6.M0(2131746956, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.U = M0;
                        alertDialog$Builder.j(jh6.M0(2131746958, null), new gj3(am3Var, (byte) 8));
                        alertDialog$Builder.g(jh6.M0(2131751731, null), new kc3((byte) 17));
                        am3Var.showDialog(ceVar);
                    }
                } else {
                    return;
                }
            } else if (am3Var.Y2 == 0 && am3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (am3Var.getParentActivity() != null) {
                    if (!li7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(am3Var.getParentActivity());
                        int i6 = jwb.L5;
                        alertDialog$Builder2.l(2131624119, 72, am3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, am3Var.getResourceProvider());
                        String M02 = jh6.M0(2131746972, null);
                        ce ceVar2 = alertDialog$Builder2.a;
                        ceVar2.U = M02;
                        alertDialog$Builder2.j(jh6.M0(2131746958, null), new gj3(am3Var, (byte) 9));
                        alertDialog$Builder2.g(jh6.M0(2131751731, null), new kc3((byte) 18));
                        am3Var.showDialog(ceVar2);
                    }
                } else {
                    return;
                }
            }
        }
        am3Var.f5();
        if (am3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                zl3[] zl3VarArr3 = am3Var.f0;
                if (i7 >= zl3VarArr3.length) {
                    break;
                }
                zl3 zl3Var2 = zl3VarArr3[i7];
                if (zl3Var2.s == 0 && zl3Var2.w == 2 && zl3Var2.c.K0() == 0 && am3Var.y3()) {
                    am3Var.f0[i7].c.g1(1, (int) am3Var.O);
                }
                zl3[] zl3VarArr4 = am3Var.f0;
                if (i7 == 0) {
                    zl3VarArr4[i7].d.getClass();
                } else {
                    zl3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        am3Var.h5();
        am3Var.setBulletinDelegate(new cz(am3Var, (byte) 9));
        if (am3Var.s3) {
            am.Y2(am3Var.getParentActivity(), am3Var.classGuid);
        }
        am3Var.H5(0, false);
        am3Var.x5(false, true);
        am3Var.F5(false);
        am3Var.N2();
        am3Var.X2();
        if (am3Var.A0 != null && (zl3Var = am3Var.f0[0]) != null && (fk3Var = zl3Var.d) != null) {
            int i8 = fk3Var.h;
            if (i8 == 7 || i8 == 8) {
                qh7[] qh7VarArr = am3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                qh7 qh7Var = qh7VarArr[c];
                if (qh7Var != null) {
                    am3Var.A0.k(qh7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (uma.o() <= 0) {
            boolean z2 = o21.a;
        } else if (this.f4 && this.g4 == null) {
            a5(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(jwb.d6));
            H2();
            s5();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        vb vbVar;
        am3 am3Var;
        sk3 sk3Var = this.H3;
        if (sk3Var != null && sk3Var.c()) {
            this.H3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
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
        if (!z && (am3Var = this.Z2) != null) {
            am3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        sk3 sk3Var = this.H3;
        if (sk3Var != null && sk3Var.c()) {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            vb vbVar = this.L0;
            if (vbVar != null && vbVar.getVisibility() == 0) {
                vb vbVar2 = this.L0;
                if (z) {
                    vbVar2.setAlpha(1.0f - f);
                } else {
                    vbVar2.setAlpha(f);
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

    public final void p4() {
        zk0 a = zk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        xk0 xk0Var = a.c;
        if (xk0Var != null && !set.contains(xk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = li7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ru7.f(i).k(ru7.l5, new Object[0]);
        }
        li7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        r5();
        e41 G = m41.b0(this).G(2131624034, 4, jh6.M0(2131753317, null));
        G.j = 5000;
        G.j();
    }

    public final void p5() {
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
        t3a t3aVar = this.a0;
        if (t3aVar != null && t3aVar.getVisibility() != 8) {
            f = this.a0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.L) {
            f2 = am.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.L;
        float f11 = this.O;
        float f12 = this.z1;
        if (z) {
            f3 = (f * f12) + ah4.A(1.0f, f12, f2, f11);
            f4 = this.z3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.z3;
        }
        float f13 = f3 + f4 + this.U;
        nl3 nl3Var = this.Y;
        if (nl3Var != null && nl3Var.getVisibility() == 0) {
            f5 = this.Y.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = am.M(4.0f) * f5;
        ol3 ol3Var = this.A0;
        if (ol3Var != null) {
            ol3Var.setTranslationY(f13 - M);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + am.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        dm3 dm3Var = this.L1;
        if (dm3Var != null) {
            float f14 = f6 - M;
            int i2 = -am.M(3.0f);
            if (this.b0 == null) {
                i = am.M(44.0f);
            } else {
                i = 0;
            }
            dm3Var.setTranslationY(am.U1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        cm3 cm3Var = this.M1;
        if (cm3Var != null) {
            cm3Var.setTranslationY(f13 - M);
            float X1 = am.X1(Math.min(f9, f7), am.M(7.0f), am.M(50.0f));
            cm3 cm3Var2 = this.M1;
            float min = Math.min(am.M(40.0f), (f10 + f8) - X1);
            Matrix matrix = cm3Var2.b;
            if (cm3Var2.e != X1 || cm3Var2.f != min) {
                cm3Var2.e = X1;
                cm3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, X1);
                LinearGradient linearGradient = cm3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                cm3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f7, f9));
        }
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            W4(true);
            return;
        }
        this.g4 = null;
        this.f4 = false;
        W4(false);
        a5(1.0f);
    }

    @Override
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i >= zl3VarArr.length) {
                    break;
                }
                zl3VarArr[i].d.getClass();
                i++;
            }
        }
        xl5 xl5Var = this.q0;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        xl5 xl5Var2 = this.r0;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
        e41.e();
        return presentFragment;
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            nl3 nl3Var = this.Y;
            on0 on0Var = this.b;
            nl3Var.setBlurredBackgroundVisibility(on0Var.e);
            float a = aue.a(on0Var.e);
            lf0 lf0Var = this.d3;
            if (lf0Var != null) {
                lf0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                lf0 lf0Var2 = this.d3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                lf0Var2.setVisibility(i3);
            }
            if (this.w0 != null) {
                float U1 = am.U1(0.9f, 1.0f, a);
                this.w0.setScaleX(U1);
                this.w0.setScaleY(U1);
                this.w0.setAlpha(a);
                l61 l61Var = this.w0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                l61Var.setVisibility(i2);
                this.x0.setAlpha(a);
                q02 q02Var = this.x0;
                if (i5 > 0) {
                    i4 = 0;
                }
                q02Var.setVisibility(i4);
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

    public final int q3() {
        if (this.L) {
            return am.M(48.0f) + am.M(81.0f);
        }
        return am.M(48.0f);
    }

    public final void q4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 I = m41.b0(this).I(2131624034, jh6.M0(2131746516, null), jh6.M0(2131746515, null));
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
                String M0 = jh6.M0(2131746512, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131746513, null);
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                showDialog(ceVar);
                return;
            }
            return;
        }
        ku2.u(null, 2131743453, m41.b0(this), 2131624012, 36);
    }

    public final void q5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.q5(boolean):void");
    }

    public final int r3() {
        if (this.L) {
            return am.M(81.0f);
        }
        return 0;
    }

    public final void r4(TL_account.TL_birthday tL_birthday) {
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
        getConnectionsManager().sendRequest(updatebirthday, new oo0(this, Y1, tL_birthday2, (byte) 21), 1024);
        li7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        r5();
    }

    public final void r5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.r5():void");
    }

    public final qh7 s3(zl3 zl3Var) {
        char c;
        if (zl3Var != null) {
            int i = zl3Var.s;
            if (i == 7 || i == 8) {
                qh7[] qh7VarArr = getMessagesController().N;
                if (zl3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return qh7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void s4() {
        li7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        r5();
        e41 K = m41.b0(this).K(2131623982, jh6.M0(2131753700, null), jh6.M0(2131745145, null), new aj3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void s5() {
        k3a k3aVar;
        wl3 wl3Var;
        boolean z;
        int i;
        try {
            ik3 ik3Var = this.D1;
            if (ik3Var != null && ik3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(jwb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(jwb.y8));
            }
            ol3 ol3Var = this.A0;
            int i2 = 0;
            if (ol3Var != null && (ol3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = jwb.vi;
                } else {
                    i = jwb.K8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(jwb.Q8), false);
                    this.actionBar.P(getThemedColor(jwb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(jwb.d6));
                }
                y5();
            }
            if (this.f0 != null) {
                while (true) {
                    zl3[] zl3VarArr = this.f0;
                    if (i2 >= zl3VarArr.length) {
                        break;
                    }
                    zl3 zl3Var = zl3VarArr[i2];
                    if (zl3Var != null && (wl3Var = zl3Var.a) != null) {
                        wl3Var.setGlowColor(getThemedColor(jwb.d6));
                    }
                    i2++;
                }
            }
            hl3 hl3Var = this.D0;
            if (hl3Var != null && (k3aVar = hl3Var.b0) != null) {
                k3aVar.setGlowColor(getThemedColor(jwb.d6));
            }
            kk3 kk3Var = this.E1;
            if (kk3Var != null) {
                kk3Var.setScrimViewBackgroundColor(getThemedColor(jwb.d6));
            }
            xl5 xl5Var = this.q0;
            if (xl5Var != null) {
                xl5Var.i(getThemedColor(jwb.uj));
            }
            xl5 xl5Var2 = this.r0;
            if (xl5Var2 != null) {
                xl5Var2.i(getThemedColor(jwb.uj));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        pk3 pk3Var = this.F0;
        if (pk3Var != null) {
            if (this.H0 && !z) {
                pk3Var.setVisibility(0);
            } else {
                pk3Var.setVisibility(8);
            }
        }
        w5(true);
        r5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final float t3() {
        sk3 sk3Var = this.H3;
        if (sk3Var != null && sk3Var.c()) {
            return this.H3.e;
        }
        return 0.0f;
    }

    public final void t4() {
        li7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        r5();
        e41 G = m41.b0(this).G(2131624034, 4, jh6.M0(2131753317, null));
        G.j = 5000;
        G.j();
    }

    public final void t5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.t5(boolean, boolean):void");
    }

    public final float u3() {
        return -am.X1(this.b.e, am.M(4.0f), am.M(48.0f));
    }

    public final void u4() {
        li7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        r5();
    }

    public final void u5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.u5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final meb v3() {
        return getMessagesController().O1();
    }

    public final void v4() {
        String str;
        li7 s1 = li7.s1(this.currentAccount);
        if (this.C3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        s1.w4(0L, str);
        r5();
    }

    public final void v5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        gt4 gt4Var = this.u0;
        if (gt4Var != null) {
            gt4Var.setTranslationY(f);
        }
        gt4 gt4Var2 = this.v0;
        if (gt4Var2 != null) {
            gt4Var2.setTranslationY(f - am.M(52.0f));
            xl5 xl5Var = this.q0;
            if (xl5Var != null) {
                xl5Var.setTranslationY(f - am.M(52.0f));
            }
        }
    }

    @Override
    public final void w() {
        S4(true, true);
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
            tl3 tl3Var = (tl3) this.fragmentView;
            tl3Var.removeView(undoViewArr[0]);
            tl3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void w4() {
        li7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        r5();
    }

    public final void w5(boolean z) {
        boolean z2;
        boolean z3 = this.n2;
        if ((!z3 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && ((!this.l2 || z3) && !this.a4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        gt4 gt4Var = this.u0;
        if (gt4Var != null) {
            gt4Var.e(z2, z);
        }
        gt4 gt4Var2 = this.v0;
        if (gt4Var2 != null) {
            gt4Var2.e(z2, z);
        }
    }

    public final qh7 x3() {
        zl3[] zl3VarArr = this.f0;
        if (zl3VarArr != null && zl3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (qh7) T0.get(i);
            }
        }
        return null;
    }

    public final void x4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.x4():void");
    }

    public final void x5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.o0 != null) {
            t7 t7Var = this.n0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().H.size()) {
                        if (getFileLoader().U(((ca7) getDownloadController().H.get(i2)).T0())) {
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
                c8 c8Var = this.p0;
                if (z5) {
                    if (z4) {
                        i = 2131748335;
                    } else {
                        i = 2131748334;
                    }
                } else {
                    i = 2131748333;
                }
                c8Var.setSubtext(jh6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final boolean y3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            li7 messagesController = getMessagesController();
            messagesController.getClass();
            if (uma.l1 && messagesController.T.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void y5() {
        int i;
        int i2;
        if (this.u3 && this.actionBar != null) {
            if (this.Y2 == 0 && this.a3 == 0) {
                i = jwb.v8;
            } else {
                i = jwb.O8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = jwb.y8;
            aVar.L(vo2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(vo2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = jwb.t8;
            } else {
                i2 = jwb.N8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(vo2.f(this.z1, themedColor2, getThemedColor(jwb.z8)), false);
        }
    }

    public final boolean z3() {
        ArrayList arrayList = this.F2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void z4(long j) {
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
                z4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        if ((!this.actionBar.C() || this.actionBar.D(null)) && I4(this.f0[0], dialog)) {
            z = true;
        } else {
            z = false;
        }
        int i2 = -1;
        if (z) {
            V4(true, true);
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
                    V4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            li7 messagesController = getMessagesController();
            zk7 messagesStorage = messagesController.getMessagesStorage();
            nf7 nf7Var = new nf7(messagesController, j2);
            cr3 cr3Var = messagesStorage.a;
            sg2 sg2Var = new sg2(messagesStorage, j2, nf7Var, (byte) 5);
            j2 = j2;
            cr3Var.b(sg2Var);
        }
        getMessagesController().w3(j2, 0L);
        li7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void z5() {
        oma omaVar;
        int i;
        ik3 ik3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (ik3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            A5();
            if (arrayList.isEmpty()) {
                if (this.T0 == 3 && this.h2 == null) {
                    i = 2131750529;
                } else {
                    i = 2131745319;
                }
                String M0 = jh6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.R(M0, true, 350L, r63.h);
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
                    if (!this.c4 && (omaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = jh6.M0(2131745079, null);
                        omaVar.j();
                        omaVar.G = M02;
                        ((kua) omaVar.a[0].f).l(M02, false);
                        jia jiaVar = new jia(omaVar, (byte) 3);
                        omaVar.H = jiaVar;
                        am.g3(jiaVar, 1000L);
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
                        M1 = fi3.j(getMessagesController().P2(longValue));
                    }
                    j += M1;
                }
                this.E1.i(i2, j, true);
                this.D1.I2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(jh6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.R(jh6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, r63.h);
                }
            }
            this.W3 = arrayList.isEmpty();
        } else if (this.T0 == 10) {
            B3(arrayList.isEmpty());
        }
    }

    @Override
    public final void G() {
    }
}
