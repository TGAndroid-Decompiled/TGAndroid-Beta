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
public class om3 extends e implements qv7, cp4, qb4, aq6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final ui3 H4 = new ui3((byte) 1);
    public static float I4;
    public cm3 A0;
    public ac2 A1;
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
    public vl3 D0;
    public wk3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public lsa E0;
    public yk3 E1;
    public im3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public dl3 F0;
    public t7 F1;
    public ArrayList F2;
    public om F3;
    public boolean G;
    public pm3 G0;
    public final TextPaint G1;
    public String G2;
    public yn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public uk3 H1;
    public CharSequence H2;
    public gl3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public eoa I2;
    public final vk3 I3;
    public ValueAnimator J;
    public float J0;
    public uk3 J1;
    public vj3 J2;
    public final vk3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public w64 K3;
    public boolean L;
    public wb L0;
    public rm3 L1;
    public boolean L2;
    public s9d L3;
    public boolean M;
    public v06 M0;
    public qm3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public il3 N0;
    public o9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public mn3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public gjc P1;
    public int P2;
    public final cia P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final yj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public vq2 S1;
    public int S2;
    public boolean S3;
    public e41 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final yj3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public de V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public i38 X0;
    public boolean X1;
    public boolean X2;
    public yb3 X3;
    public bm3 Y;
    public ki3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public r5a Z;
    public ki3 Z0;
    public TLObject Z1;
    public om3 Z2;
    public ArrayList Z3;
    public final byte a;
    public e5a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final on0 b;
    public gtc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final on0 c;
    public sl4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final on0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public mf0 d3;
    public float d4;
    public final on0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public ad0 e3;
    public boolean e4;
    public final on0 f;
    public nm3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public t7 g0;
    public pe0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final on0 h;
    public t7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public lu5 h4;
    public ot3 i0;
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
    public k69 o0;
    public t7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public c8 p0;
    public c8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public xm5 q0;
    public c8 q1;
    public String q2;
    public e41 q3;
    public int q4;
    public final on0 r;
    public xm5 r0;
    public c8 r1;
    public final bm7 r2;
    public final qo r3;
    public final tt3 r4;
    public final on0 s;
    public boolean s0;
    public c8 s1;
    public boolean s2;
    public boolean s3;
    public final p55 s4;
    public boolean t0;
    public c8 t1;
    public boolean t2;
    public boolean t3;
    public final p55 t4;
    public wt4 u0;
    public c8 u1;
    public boolean u2;
    public boolean u3;
    public final l55 u4;
    public wt4 v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final tm0 v4;
    public final zdd w;
    public o61 w0;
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
    public gk3 z4;

    public om3(Bundle bundle) {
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
        f73 f73Var = f73.h;
        this.b = new on0(1, this, f73Var, 350L, false);
        this.c = new on0(2, this, f73Var, 350L, false);
        this.d = new on0(3, this, f73Var, 350L, false);
        this.e = new on0(4, this, f73Var, 350L, false);
        this.f = new on0(5, this, f73Var, 350L, false);
        this.h = new on0(6, this, f73Var, 350L, false);
        this.n = new on0(7, this, f73Var, 350L, false);
        this.r = new on0(8, this, f73Var, 350L, false);
        this.s = new on0(9, this, f73Var, 350L, false);
        this.w = new zdd(new yj3(this, (byte) 7));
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
        this.I3 = new vk3(this, (byte) 0);
        this.J3 = new vk3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ee4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.P3 = new cia(new wu3((byte) 23), (HashSet) hashMap.get(Integer.valueOf(i2)), new te(i2, (byte) 5));
        this.Q3 = new yj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new yj3(this, (byte) 9);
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
        l55 d = this.glassEngine.d(new tj3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            tt3 tt3Var = new tt3(false);
            this.r4 = tt3Var;
            p55 p55Var = new p55(d);
            this.t4 = p55Var;
            p55Var.f = d;
            p55Var.d = tt3Var;
            p55Var.e = -2;
            p55 p55Var2 = new p55(null);
            this.s4 = p55Var2;
            p55Var2.f = d;
            p55Var2.d = tt3Var;
            p55Var2.e = -3;
            tm0Var2 = new tm0(p55Var, p55Var, p55Var);
            this.x4 = tm0Var2;
            tm0Var2.k = true;
            if (bf6.e(262144)) {
                M = bm.M(8.0f);
            } else {
                M = bm.M(48.0f);
            }
            tm0Var2.d = M;
            tm0Var2.e = M;
            tm0Var = new tm0(p55Var2, p55Var2, p55Var2);
            this.v4 = tm0Var;
            tm0Var.k = true;
            int M2 = bm.M(48.0f);
            tm0Var.d = M2;
            tm0Var.e = M2;
            tm0Var3 = new tm0(p55Var2, p55Var2, p55Var2);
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
        o45 o45Var = this.glassEngine;
        tm0Var2.j = o45Var;
        tm0Var.j = o45Var;
        tm0Var3.j = o45Var;
        tm0Var4.j = o45Var;
    }

    public static void C3(gw1 gw1Var, db7 db7Var) {
        CharSequence charSequence;
        if (db7Var != null && db7Var.s2()) {
            try {
                if (!TextUtils.isEmpty(db7Var.z)) {
                    charSequence = db7Var.z;
                } else {
                    charSequence = db7Var.v;
                }
                CharSequence y1 = bm.y1(charSequence, db7Var.a2, null);
                if (y1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) y1;
                    fs4[] fs4VarArr = (fs4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fs4.class);
                    if (fs4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(fs4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(fs4VarArr[0]);
                        for (int i = 1; i < fs4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(fs4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(fs4VarArr[i]);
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
                        gw1Var.Jb(db7Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public static ki3 n3(nm3 nm3Var) {
        km3 km3Var = nm3Var.a;
        for (int i = 0; i < km3Var.getChildCount(); i++) {
            View childAt = km3Var.getChildAt(i);
            if (childAt instanceof ki3) {
                ki3 ki3Var = (ki3) childAt;
                if (ki3Var.W()) {
                    return ki3Var;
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
            oj7 s1 = oj7.s1(i);
            if (s1.m2 == 0 && !s1.getUserConfig().T) {
                SharedPreferences sharedPreferences = oj7.s1(s1.currentAccount).Z3;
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
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new se7(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new zd7(s1, (byte) 7));
            }
            if (!s1.getUserConfig().U && !s1.n2) {
                s1.n2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new zd7(s1, (byte) 13));
            }
            s1.d3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.w3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new zd7(s1, (byte) 6));
            }
            s1.o3(0, ilc.h(i).f(), false);
            by2.r(i).f();
            sy6.d0(i).w(false);
            bm.g3(new xf3(k5Var, (byte) 3), 200L);
            Iterator it = s1.B3.iterator();
            while (it.hasNext()) {
                sy6.d0(i).e1((String) it.next(), true, true);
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
            if (view instanceof ki3) {
                ((ki3) view).c0(false, true);
            } else if (view instanceof k49) {
                ((k49) view).y(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof ki3) {
            ((ki3) view).c0(true, true);
        } else if (view instanceof k49) {
            ((k49) view).y(true, true);
        }
        return true;
    }

    public final void A3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        pe0 pe0Var = this.g1;
        if (pe0Var != null) {
            pe0Var.c(true, 0.0f);
        }
        cm3 cm3Var = this.A0;
        if (cm3Var != null) {
            cm3Var.c(gyb.E8, gyb.C8, gyb.D8, gyb.F8, gyb.X5);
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
            nm3[] nm3VarArr = this.f0;
            if (i2 >= nm3VarArr.length) {
                break;
            }
            nm3 nm3Var = nm3VarArr[i2];
            if (nm3Var != null) {
                nm3Var.a.O0(true);
            }
            i2++;
        }
        if (this.L) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, bm.M(i + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new ck3(this, max, (byte) 1));
        this.x3.addListener(new pl3(this, max, (byte) 0));
        this.x3.setInterpolator(f73.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                ti7 ti7Var = (ti7) arrayList.get(i3);
                nj4.A0(ti7Var, ti7Var.g, ti7Var.b, ti7Var.c, ti7Var.n, ti7Var.m, ti7Var.h, ti7Var.i, ti7Var.j, false, false, true, true, false, this, null);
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
                nm3[] nm3VarArr2 = this.f0;
                if (i4 >= nm3VarArr2.length) {
                    break;
                }
                nm3VarArr2[i4].d.I = z2;
                i4++;
            }
        }
        int i5 = oj7.w5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        H5(196608 | i6, true);
    }

    public final boolean A4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.A4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void A5() {
        eoa eoaVar = this.I2;
        if (eoaVar != null) {
            int i = this.currentAccount;
            eoaVar.h(i);
            eoaVar.d = ilc.h(k5.a(i).a).e();
            ArrayList arrayList = eoaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            bz3 bz3Var = eoaVar.a[0];
            if (eoaVar.b == 1) {
                ((yva) bz3Var.e).l(eoaVar.c(bz3Var), false);
            }
        }
    }

    @Override
    public final p55 B() {
        return this.t4;
    }

    public final void B2(ql4 ql4Var) {
        vl3 vl3Var;
        if (this.s3 && (vl3Var = this.D0) != null) {
            ArrayList arrayList = vl3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (ql4Var.b((ql4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(ql4Var);
            bm3 bm3Var = this.Y;
            ArrayList arrayList2 = bm3Var.H;
            arrayList2.add(ql4Var);
            bm3Var.K = arrayList2.size() - 1;
            bm3Var.f();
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
                xm5 xm5Var = this.q0;
                if (xm5Var != null) {
                    xm5Var.f(true);
                }
                xm5 xm5Var2 = this.r0;
                if (xm5Var2 != null) {
                    xm5Var2.f(true);
                }
            }
        }
    }

    public final boolean B4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !wlc.B(user) && !wlc.z(user)) {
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
                db7 db7Var = (db7) obj;
                if (db7Var.F0() != null && db7Var.F0().size >= 157286400) {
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
            db7 db7Var2 = (db7) obj2;
            if (db7Var2.F0() != null && db7Var2.F0().size >= 157286400) {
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
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && dx7.z0(parentActivity)) {
                if (z) {
                    showDialog(new dx7(parentActivity, !b7f.a(), new zj3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    de deVar = dk.v(parentActivity, new mj3(this, (byte) 1)).a;
                    this.V1 = deVar;
                    showDialog(deVar);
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
        vy0 i4 = ft8.i(getParentActivity(), false, 1, null);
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
        if (joa.m1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = ki6.M0(2131748400, null);
        } else {
            str = null;
        }
        if (joa.m1) {
            i3 = 2131746888;
        } else {
            i3 = 2131749045;
        }
        CharSequence[] charSequenceArr = {str, ki6.M0(i3, null)};
        y30 y30Var = new y30(this, (byte) 1);
        i4.L = charSequenceArr;
        i4.M = iArr;
        i4.K = y30Var;
        showDialog(i4);
    }

    public final void C5(TLRPC.User user, boolean z) {
        om omVar;
        cyb cybVar;
        dl3 dl3Var = this.F0;
        om omVar2 = null;
        if (dl3Var != null && (omVar = dl3Var.b0) != null && dl3Var.r0 != null) {
            Long i = wlc.i(user);
            if (i != null) {
                omVar.j(i.longValue(), z);
                omVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    oj7.s1(dl3Var.f);
                    if (oj7.F2(user)) {
                        if (dl3Var.O0 == null) {
                            dl3Var.O0 = dl3Var.getContext().getResources().getDrawable(2131232317).mutate();
                            dl3Var.O0 = new pm(bm.M(18.0f), bm.M(18.0f), dl3Var.O0);
                        }
                        Drawable drawable = dl3Var.O0;
                        int i2 = gyb.ii;
                        om3 om3Var = dl3Var.f0;
                        if (om3Var != null) {
                            cybVar = om3Var.getResourceProvider();
                        } else {
                            cybVar = null;
                        }
                        izb.x(dl3Var, drawable, i2, cybVar, PorterDuff.Mode.MULTIPLY);
                        omVar.g(dl3Var.O0, z);
                        omVar.m(false, z);
                    }
                }
                omVar.g(null, z);
                omVar.m(false, z);
            }
            omVar.k(Integer.valueOf(dl3Var.f(gyb.ii)));
            dl3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = wlc.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new sj3(this, (byte) 1));
                paa.s(this.currentAccount);
            } else {
                if (user != null) {
                    oj7.s1(this.currentAccount);
                    if (oj7.F2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232317).mutate();
                            this.M3 = new pm(bm.M(18.0f), bm.M(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(gyb.ii);
                        this.E4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new sj3(this, (byte) 2));
                        paa.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            om omVar3 = this.F3;
            int i4 = gyb.ii;
            omVar3.k(Integer.valueOf(getThemedColor(i4)));
            yn ynVar = this.G3;
            if (ynVar != null) {
                ynVar.setColor(getThemedColor(i4));
            }
            il3 il3Var = this.N0;
            if (il3Var != null && (il3Var.getContentView() instanceof paa)) {
                yva titleTextView = this.actionBar.getTitleTextView();
                paa paaVar = (paa) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    om omVar4 = this.F3;
                    if (rightDrawable == omVar4) {
                        omVar2 = omVar4;
                    }
                }
                paaVar.y(omVar2, titleTextView);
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
                eoa eoaVar = new eoa(getParentActivity(), getResourceProvider());
                this.I2 = eoaVar;
                eoaVar.setLayoutClickListener(new sj3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new tj3(this, (byte) 11));
                wk3 wk3Var = this.D1;
                eoa eoaVar2 = this.I2;
                if (eoaVar2 == null) {
                    wk3Var.getClass();
                } else {
                    wk3Var.v2 = eoaVar2;
                    wk3Var.addView(eoaVar2, 0, l3f.e(-1, 48, 51));
                    wk3Var.V3 = false;
                    wk3Var.T();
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
                    eoa eoaVar3 = this.I2;
                    eoaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        eoaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        eoa eoaVar4 = this.I2;
                        eoaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            eoaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            wk3 wk3Var2 = this.D1;
            if (z3()) {
                i = 2131754447;
            } else {
                i = 2131745096;
            }
            wk3Var2.setOverrideHint(ki6.M0(i, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.l2(false, false);
            }
            A5();
        }
    }

    public final void D3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.D3(int):void");
    }

    public final void D4(android.view.View r27, int r28, defpackage.fg9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.D4(android.view.View, int, fg9):void");
    }

    public final void D5() {
        xm5 xm5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            v5();
            if (!this.R3 && l5 && (xm5Var = this.q0) != null) {
                xm5Var.w();
            }
            this.R3 = l5;
        }
        wt4 wt4Var = this.u0;
        if (wt4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            wt4Var.setImageResource(2131231201);
            this.u0.setContentDescription(ki6.M0(2131751313, null));
            return;
        }
        wt4Var.setImageResource(2131231112);
        this.u0.setContentDescription(ki6.M0(2131747981, null));
    }

    @Override
    public final void E(float f, int i) {
        t7 t7Var;
        if (i == 3 && (t7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (joa.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = sy6.d0(this.currentAccount).E;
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
                            xf4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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
                    sb.append(ki6.M0(2131745541, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = si3.k(i2, longValue);
                    } else {
                        r = si3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return ki6.a0(null, null, 2131745073, sb.toString());
        }
        return ki6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void E3() {
        this.glassEngine.g();
    }

    public final boolean E4(View view, int i, float f, fg9 fg9Var) {
        f6a f6aVar;
        long j;
        f6a f6aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof mn3) && fg9Var.d(i) != 21) {
            if (!this.actionBar.C() && !bm.R1() && !this.n2 && (view instanceof ki3)) {
                ki3 ki3Var = (ki3) view;
                if (!getMessagesController().v2(ki3Var.getDialogId()) && !this.H3.c() && ki3Var.Z(f)) {
                    return d5(ki3Var);
                }
            }
            gl3 gl3Var = this.H3;
            if (gl3Var == null || !gl3Var.c()) {
                vl3 vl3Var = this.D0;
                boolean z = true;
                if (vl3Var != null && fg9Var == (f6aVar2 = vl3Var.e0)) {
                    Object I = f6aVar2.I(i);
                    vl3 vl3Var2 = this.D0;
                    if (!vl3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ki6.M0(2131752013, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                deVar.U = ki6.a0("ClearSearchSingleChatAlertText", null, 2131752012, ps4.i(this.currentAccount, chat, false));
                            } else {
                                deVar.U = ki6.a0("ClearSearchSingleChatAlertText", null, 2131752012, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                deVar.U = ki6.a0("ClearSearchSingleChatAlertText", null, 2131752012, ki6.M0(2131745541, null));
                            } else {
                                deVar.U = ki6.a0("ClearSearchSingleUserAlertText", null, 2131752010, by2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            deVar.U = ki6.a0("ClearSearchSingleUserAlertText", null, 2131752010, by2.m(0, X1.first_name, X1.last_name));
                            E = si3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(ki6.M0(2131752014, null), new m12(this, E, (byte) 1));
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                        showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            izb.X(textView, gyb.k7, getResourceProvider());
                        }
                        return true;
                    }
                    vl3Var = vl3Var2;
                }
                if (vl3Var != null && fg9Var == (f6aVar = vl3Var.e0)) {
                    if (this.n2) {
                        D4(view, i, fg9Var);
                        return false;
                    }
                    if ((view instanceof k49) && !f6aVar.N(i)) {
                        j = ((k49) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        i5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((ym3) fg9Var).J(i);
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
                                    dac dacVar = new dac(bundle);
                                    dacVar.M0 = this;
                                    presentFragment(dacVar);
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
        dl3 dl3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i3;
        dl3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.L && !this.N) {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-bm.M(81.0f))) - bm.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                dl3 dl3Var2 = this.F0;
                dl3Var2.setClipTop((int) (bm.m - dl3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.O) / bm.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (!this.L && this.N) {
                this.F0.setTranslationY((-bm.M(81.0f)) - bm.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            } else {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - bm.M(8.0f));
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
            aVar.getTitlesContainer().setPivotY(bm.m);
            this.actionBar.getTitlesContainer().setPivotX(bm.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-bm.M(30.0f));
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
    public final List F() {
        return Arrays.asList(new bp4(ki6.M0(2131751607, null)), new bp4(ki6.M0(2131752035, null), new nj3(this, (byte) 28)), new bp4(ki6.M0(2131751608, null), new nj3(this, (byte) 29)));
    }

    public final int F2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f) + bm.M(2.0f));
        }
        int i = (this.a3 > 0L ? 1 : (this.a3 == 0L ? 0 : -1));
        int i2 = this.m4;
        if (i != 0) {
            return bm.M(72.0f) + i2;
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
            if (ilc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new v23((byte) 12));
        v06 K = v06.K(this, view);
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
                int i3 = gyb.c6;
                Drawable V = gyb.V(getThemedColor(i3), 0, 0);
                ezb M = izb.M(i3);
                cyb resourceProvider = getResourceProvider();
                linearLayout.setBackground(V);
                izb.j(linearLayout, V, null, M, resourceProvider);
                TLRPC.User f = ilc.h(intValue).f();
                ad0 ad0Var = new ad0((cyb) null);
                ad0Var.q(f);
                am3 am3Var = new am3(this, getParentActivity(), z);
                linearLayout.addView(am3Var, l3f.t(34, 34, 16, 12, 0, 0, 0));
                mf0 mf0Var = new mf0(getParentActivity());
                if (z) {
                    mf0Var.setScaleX(0.833f);
                    mf0Var.setScaleY(0.833f);
                }
                mf0Var.setRoundRadius(bm.M(16.0f));
                mf0Var.getImageReceiver().d = intValue;
                mf0Var.g(f, ad0Var);
                am3Var.addView(mf0Var, l3f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                izb.X(textView, gyb.d5, getResourceProvider());
                textView.setText(wlc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, l3f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue(this, intValue, K, (byte) 7));
                K.r(linearLayout, l3f.o(230, 48));
            }
        }
        ShapeDrawable Y = gyb.Y(bm.M(24.0f), getThemedColor(gyb.X5));
        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
        K.G.set(-bm.M(4.0f), -bm.M(4.0f), -bm.M(4.0f), -bm.M(4.0f));
        K.Z(Y);
        K.d0(0.0f, -bm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void F5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        egb v3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            gl3 gl3Var = this.H3;
            if ((gl3Var == null || !gl3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.C() && !this.n2) {
                zlb zlbVar = zlb.H2;
                int i2 = 0;
                if ((zlbVar != null && zlbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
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
                    dl3 dl3Var = this.F0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    dl3Var.p(z, z5);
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
                        ofFloat.addUpdateListener(new lf0(this, (byte) 4));
                        this.K.addListener(new zi2(this, (byte) 10));
                        this.K.setDuration(200L);
                        this.K.setInterpolator(f73.f);
                        this.K.start();
                    } else {
                        dl3 dl3Var2 = this.F0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        dl3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new ul3(this, f5, z3, f3));
                        this.J.addListener(new ml3(this, z3, (byte) 2));
                        this.J.setDuration(200L);
                        this.J.setInterpolator(f73.f);
                        this.J.start();
                        return;
                    }
                    this.L = z3;
                    dl3 dl3Var3 = this.F0;
                    if ((z3 || this.M) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    dl3Var3.setVisibility(i3);
                    if (!z3) {
                        X4(0.0f);
                    } else {
                        this.A3 = -bm.M(81.0f);
                        X4(-q3());
                    }
                    while (true) {
                        nm3[] nm3VarArr = this.f0;
                        if (i2 >= nm3VarArr.length) {
                            break;
                        }
                        nm3 nm3Var = nm3VarArr[i2];
                        if (nm3Var != null) {
                            nm3Var.a.requestLayout();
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
                if (M0 != null && !bf2.l(M0)) {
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
            ((gb9) ((ad0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            lu5 lu5Var = new lu5(0, true, true);
            this.h4 = lu5Var;
            lu5Var.I = true;
            lu5Var.a = this;
            lu5Var.b = new zl3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = oj7.s1(this.currentAccount).X1(Long.valueOf(ilc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ilc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        b32 b32Var = this.h4.c;
        if (b32Var != null) {
            b32Var.O();
        }
        lu5 lu5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        lu5Var2.n(z, new nj3(this, (byte) 5), new pj3(this, (byte) 0), 0);
    }

    public final void G5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            ti7 x3 = x3();
            this.U3 = -1;
            boolean z3 = false;
            if (x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(x3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            cm3 cm3Var = this.A0;
            if (z && cm3Var.getVisibility() == 0) {
                z3 = true;
            }
            cm3Var.m(z2, z3);
        }
    }

    public final void H2() {
        int themedColor;
        js8 js8Var;
        sk3 sk3Var;
        f6a f6aVar;
        wyb wybVar;
        vl3 vl3Var = this.D0;
        if (vl3Var != null && (f6aVar = vl3Var.e0) != null && (wybVar = f6aVar.l0) != null) {
            int childCount = wybVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = wybVar.getChildAt(i);
                if (childAt instanceof rm5) {
                    rm5 rm5Var = (rm5) childAt;
                    ad0 ad0Var = rm5Var.c;
                    boolean D = si3.D(rm5Var.f);
                    int i2 = rm5Var.h;
                    if (D) {
                        TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(rm5Var.f));
                        rm5Var.e = X1;
                        ad0Var.q(X1);
                    } else {
                        ad0Var.p(oj7.s1(i2).M0(Long.valueOf(-rm5Var.f)));
                        rm5Var.e = null;
                    }
                    rm5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                nm3[] nm3VarArr = this.f0;
                if (i3 >= nm3VarArr.length) {
                    break;
                }
                nm3 nm3Var = nm3VarArr[i3];
                if (nm3Var != null && (sk3Var = nm3Var.n) != null) {
                    sk3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(gyb.A8), true);
            this.actionBar.N(getThemedColor(gyb.y8), false, true);
            this.actionBar.N(getThemedColor(gyb.z8), true, true);
            this.actionBar.O(getThemedColor(gyb.C5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(gyb.ii);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.E4) {
                this.E4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            om omVar = this.F3;
            if (omVar != null) {
                omVar.k(Integer.valueOf(themedColor2));
            }
            yn ynVar = this.G3;
            if (ynVar != null) {
                ynVar.setColor(themedColor2);
            }
        }
        mn3 mn3Var = this.O1;
        if (mn3Var != null) {
            gyb.F1(mn3Var.getBackground(), gyb.v0(null, gyb.c6, false), true);
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(gyb.p8));
        }
        wk3 wk3Var = this.D1;
        if (wk3Var != null) {
            wk3Var.updateColors();
        }
        cm3 cm3Var = this.A0;
        if (cm3Var != null) {
            rm0 rm0Var = cm3Var.G0;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            sp0 sp0Var = cm3Var.A0;
            if (sp0Var != null) {
                sp0Var.e();
            }
            cm3Var.invalidate();
        }
        sl4 sl4Var = this.c0;
        if (sl4Var != null) {
            sl4Var.updateColors();
        }
        vl3 vl3Var2 = this.D0;
        if (vl3Var2 != null && (js8Var = vl3Var2.s0) != null) {
            js8Var.c();
        }
        gtc gtcVar = this.b0;
        if (gtcVar != null) {
            gtcVar.updateColors();
        }
        e5a e5aVar = this.a0;
        if (e5aVar != null) {
            e5aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = hp2.o(getThemedColor(gyb.X5), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.L0;
            if (z) {
                if (((ColorDrawable) wbVar.getForeground()).getColor() != o) {
                    ((ColorDrawable) this.L0.getForeground()).setColor(o);
                }
            } else {
                wbVar.setForeground(new ColorDrawable(o));
            }
        }
        wt4 wt4Var = this.u0;
        if (wt4Var != null) {
            wt4Var.updateColors();
        }
        wt4 wt4Var2 = this.v0;
        if (wt4Var2 != null) {
            wt4Var2.updateColors();
        }
        int i4 = gyb.X5;
        this.u4.a(getThemedColor(i4));
        rm3 rm3Var = this.L1;
        if (rm3Var != null) {
            rm3Var.updateColors();
        }
        qm3 qm3Var = this.M1;
        if (qm3Var != null) {
            qm3Var.setColor(gyb.v0(null, i4, false));
        }
        uk3 uk3Var = this.J1;
        if (uk3Var != null) {
            uk3Var.updateColors();
        }
        uk3 uk3Var2 = this.H1;
        if (uk3Var2 != null) {
            uk3Var2.updateColors();
        }
        y5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        dl3 dl3Var = this.F0;
        if (dl3Var != null) {
            dl3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(gyb.Pl)) != this.D4) {
            this.D4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        bm3 bm3Var = this.Y;
        if (bm3Var != null) {
            bm3Var.updateColors();
        }
    }

    public final boolean H3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!wlc.w(X1)) {
            return false;
        }
        ArrayList l = oj7.s1(this.currentAccount).j4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !oj7.s1(this.currentAccount).j4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void H4() {
        if (!this.R3) {
            xm5 xm5Var = this.r0;
            if (xm5Var != null) {
                if (xm5Var.W) {
                    return;
                }
                bm.E2(xm5Var);
            }
            SpannableStringBuilder Q2 = bm.Q2(ki6.N0("StoriesPremiumHint2").replace('\n', ' '), gyb.pj, 0, new yj3(this, (byte) 16), null);
            xm5 xm5Var2 = new xm5(getParentActivity(), 2);
            xm5Var2.r(8.0f);
            xm5Var2.d = 8000L;
            xm5Var2.j(true);
            xm5Var2.q(true);
            xm5Var2.h = bm.q.x - bm.M(148.0f);
            xm5Var2.u(Q2);
            xm5Var2.o(1.0f, -40.0f);
            xm5Var2.i(getThemedColor(gyb.oj));
            this.r0 = xm5Var2;
            xm5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, l3f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        xm5 xm5Var3 = this.q0;
        if (xm5Var3 != null) {
            xm5Var3.f(true);
        }
        uy n = oj7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new eb6(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        zlb D = zlb.D(getParentActivity(), this.currentAccount);
        D.y = new xk3(this);
        D.R(null);
    }

    public final void H5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.H5(int, boolean):void");
    }

    public final void I2() {
        bm.g3(new nj3(this, (byte) 7), 300L);
    }

    public final boolean I3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.f0[0].s;
            ti7 ti7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.D(null))) {
                ti7[] ti7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                ti7Var = ti7VarArr[c];
            }
            if (ti7Var != null) {
                if (ti7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean I4(nm3 nm3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (nm3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (L3(nm3Var)) {
                    return true;
                }
                ti7 s3 = s3(nm3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = oj7.w5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (si3.B(j) && (a1 = oj7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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
        wk3 wk3Var;
        if ((this.U0 <= 1 && ((wk3Var = this.D1) == null || wk3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !si3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || bf2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        dk.r0(this, ki6.M0(2131744944, null), ki6.M0(2131744936, null), null);
        return false;
    }

    public final boolean J2(nm3 nm3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int q3 = q3();
            int r3 = r3();
            if (i != 0 && i != q3 && i != r3 && nm3Var.a.canScrollVertically(-1)) {
                if (r3 < i && i < q3) {
                    int M = bm.M(48.0f);
                    int i2 = i - r3;
                    int i3 = M / 2;
                    kq kqVar = nm3Var.b;
                    if (i2 < i3) {
                        kqVar.y(-i2);
                        return true;
                    }
                    kqVar.y(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / bm.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                kq kqVar2 = nm3Var.b;
                if (i4 < 0) {
                    kqVar2.y(-i);
                    return true;
                }
                kqVar2.y(r3 - i);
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
            oj7 messagesController = getMessagesController();
            ti7[] ti7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.u2(ti7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean J4(nm3 nm3Var) {
        if (nm3Var == null) {
            return false;
        }
        if (L3(nm3Var)) {
            return true;
        }
        ti7 s3 = s3(nm3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = oj7.w5;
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
            if (si3.y(j)) {
                long j2 = -j;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                if (bf2.T(M0) && !M0.megagroup) {
                    if (!this.s2) {
                        TLRPC.Chat M02 = oj7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((bf2.n(M02) || M02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = ki6.M0(2131745230, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M03;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        deVar.U = ki6.M0(2131743647, null);
                    } else if (i3 == 2) {
                        deVar.U = ki6.M0(2131746229, null);
                    } else {
                        deVar.U = ki6.M0(2131752408, null);
                    }
                    alertDialog$Builder.g(ki6.M0(2131747473, null), null);
                    showDialog(deVar);
                    return false;
                }
                return true;
            } else if (si3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = ki6.M0(2131745230, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M04;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        deVar2.U = ki6.M0(2131743646, null);
                    } else if (i4 != 0) {
                        deVar2.U = ki6.M0(2131746818, null);
                    } else {
                        deVar2.U = ki6.M0(2131748825, null);
                    }
                    alertDialog$Builder2.g(ki6.M0(2131747473, null), null);
                    showDialog(deVar2);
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
            if (bf2.r0(chat)) {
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
        if (bm.R1()) {
            getNotificationCenter().k(uv7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final void L2(boolean z) {
        vq2 vq2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        rm3 rm3Var = this.L1;
        if (rm3Var != null && (vq2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            rm3Var.j(vq2Var, z2, z);
            this.S1.setTitle(ki6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean L3(nm3 nm3Var) {
        if (nm3Var != null && J3(nm3Var.s)) {
            return true;
        }
        return false;
    }

    public final void L4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.L4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void M2(defpackage.nm3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.M2(nm3):void");
    }

    public final void M3() {
        l31 l31Var = new l31(getParentActivity(), this.resourceProvider);
        l31Var.h(2131624009, new String[0]);
        l31Var.b.setText(ki6.M0(2131742268, null));
        e41.g(this, l31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void M4(long j, boolean z, ti7 ti7Var, int i, boolean z2) {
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
        if (ti7Var != null) {
            int i5 = ti7Var.j.get(j, Integer.MIN_VALUE);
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
        if (ti7Var != null) {
            LongSparseIntArray longSparseIntArray = ti7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(ti7Var);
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
                    nm3 nm3Var = this.f0[0];
                    pk3 pk3Var = nm3Var.c;
                    if (nm3Var.s == 0 && y3() && this.f0[0].w == 2) {
                        i4 = 1;
                    }
                    pk3Var.g1(i4, (int) this.O);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    bm.g3(new nj3(this, (byte) 26), 200L);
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
        kic G = this.D0.r0.G(i);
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
        } else if (obj instanceof db7) {
            db7 db7Var = (db7) obj;
            Bundle bundle = new Bundle();
            int i3 = (db7.B0(db7Var.k) > 0L ? 1 : (db7.B0(db7Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = db7Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", db7.B0(message));
            } else {
                bundle.putLong("chat_id", -db7.B0(message));
            }
            bundle.putInt("message_id", db7Var.f1());
            gw1 gw1Var = new gw1(bundle);
            C3(gw1Var, db7Var);
            presentFragment(gw1Var);
        }
    }

    public final void N4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(gyb.X5));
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
                nm3[] nm3VarArr = this.f0;
                if (i < nm3VarArr.length) {
                    nm3 nm3Var = nm3VarArr[i];
                    if (nm3Var != null) {
                        km3 km3Var = nm3Var.a;
                        km3Var.setPadding(0, km3Var.h3, 0, F2);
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
        a6a a6aVar = this.D0.r0;
        if (i >= a6aVar.a0 && i < a6aVar.b0) {
            kic G = a6aVar.G(i);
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
            String M0 = ki6.M0(2131754165, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.a0(null, null, 2131754164, "\"" + wlc.r(user) + "\"");
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            alertDialog$Builder.j(ki6.M0(2131745963, null), new l92(this, (TLRPC.User) obj, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void O4(boolean z) {
        nm3[] nm3VarArr = this.f0;
        if (nm3VarArr != null && !this.U1) {
            for (nm3 nm3Var : nm3VarArr) {
                if (nm3Var.getVisibility() == 0) {
                    if (z) {
                        nk3 nk3Var = nm3Var.y;
                        nk3Var.D();
                        nk3Var.A = true;
                    }
                    nm3Var.b(z);
                    M2(nm3Var);
                }
            }
        }
        cm3 cm3Var = this.A0;
        if (cm3Var != null && cm3Var.getVisibility() == 0) {
            this.A0.d();
        }
    }

    public final void P2() {
        ac2 ac2Var = this.A1;
        if (ac2Var != null) {
            ac2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f));
        }
    }

    public final void P3(nm3 nm3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof yb5) {
            return;
        }
        boolean z = view instanceof ki3;
        if (z) {
            ki3 ki3Var = (ki3) view;
            if (ki3Var.n2) {
                j5(ki3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            E4(view, i, 0.0f, nm3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof avb)) {
            nm3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle j = zu2.j("forImport", true);
            j.putLongArray("result", new long[]{getUserConfig().e()});
            j.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                j.putString("title", string);
            }
            jj5 jj5Var = new jj5(j);
            jj5Var.X = new qk3(this);
            presentFragment(jj5Var);
            return;
        }
        if ((view instanceof mn3) && ((i2 = nm3Var.s) == 7 || i2 == 8)) {
            wm3 wm3Var = (wm3) nm3Var.d.N.get(0);
            if (wm3Var != null && wm3Var.a == 17) {
                tL_chatlists_chatlistUpdates = wm3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                ti7 ti7Var = getMessagesController().N[nm3Var.s - 7];
                if (ti7Var != null) {
                    int i5 = ti7Var.a;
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
                            } else if (((ti7) arrayList2.get(i4)).a == i5) {
                                wz0Var.T1 = ((ti7) arrayList2.get(i4)).b;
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
            ImageReceiver imageReceiver = ((ki3) view).Y1;
            bm.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        D4(view, i, nm3Var.d);
    }

    public final void P4(nm3 nm3Var) {
        int i;
        ro4 ro4Var;
        if (nm3Var.getVisibility() != 0) {
            return;
        }
        int i2 = nm3Var.d.w;
        if (nm3Var.s == 0 && y3() && nm3Var.a.getChildCount() == 0 && nm3Var.w == 2) {
            ((qb6) nm3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        nm3Var.d.getClass();
        nm3Var.d.Q();
        int b = nm3Var.d.b();
        if (b == 1 && i2 == 1 && nm3Var.d.d(0) == 5) {
            nm3Var.b(true);
        } else {
            nm3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                nm3Var.E.b(i2);
            }
        }
        try {
            km3 km3Var = nm3Var.a;
            if (this.Y2 == 0 && this.a3 == 0) {
                ro4Var = nm3Var.x;
            } else {
                ro4Var = null;
            }
            km3Var.setEmptyView(ro4Var);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        M2(nm3Var);
    }

    public final void Q2() {
        int i;
        nm3 nm3Var;
        boolean z = true;
        float p3 = p3(true);
        cm3 cm3Var = this.A0;
        if (cm3Var != null) {
            if (cm3Var.getAlpha() == p3) {
                z = false;
            }
            float U1 = bm.U1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(U1);
            this.A0.setScaleY(U1);
            cm3 cm3Var2 = this.A0;
            if (p3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            cm3Var2.setVisibility(i);
            if (z && (nm3Var = this.f0[0]) != null) {
                nm3Var.a.requestLayout();
            }
        }
        p5();
    }

    public final void Q3() {
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).v()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(bm7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.r(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (oj7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(zu2.j("destroyAfterSelect", true)));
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
            animatorSet.setInterpolator(f73.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void R2() {
        int i;
        int i2;
        float f = this.n.e;
        float U1 = bm.U1(0.2f, 1.0f, f);
        yk3 yk3Var = this.E1;
        int i3 = 8;
        if (yk3Var != null) {
            yk3Var.setScaleX(U1);
            this.E1.setScaleY(U1);
            this.E1.setAlpha(f);
            yk3 yk3Var2 = this.E1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            yk3Var2.setVisibility(i2);
        }
        ac2 ac2Var = this.A1;
        if (ac2Var != null) {
            ac2Var.setAlpha(f);
            ac2 ac2Var2 = this.A1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            ac2Var2.setVisibility(i);
            this.A1.getFadeView().setAlpha(f);
            View fadeView = this.A1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void R3() {
        oj7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    public final void R4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.R4(int):void");
    }

    public final void S2() {
        if (this.actionBar == null) {
            return;
        }
        wt4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e)));
    }

    public final void S3(de[] deVarArr) {
        rr2.e(deVarArr, this, this.currentAccount, this.b3);
    }

    public final void S4(boolean z, boolean z2) {
        int i;
        int i2;
        gl3 gl3Var = this.H3;
        if (gl3Var != null && gl3Var.c()) {
            return;
        }
        if (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.L && !z2 && !this.F0.g()) {
            i2 = -bm.M(81.0f);
        } else {
            i2 = 0;
        }
        nm3[] nm3VarArr = this.f0;
        if (z) {
            n27 n27Var = nm3VarArr[0].r;
            n27Var.b = 1;
            n27Var.d(i, i2, false, false);
            Q4();
            return;
        }
        nm3VarArr[0].c.g1(i, i2);
        Q4();
    }

    public final void T2() {
        float f;
        if (this.j0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wt4.d(this.h0, n4c.B(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final void T3(de deVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            deVar.dismiss();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            hu huVar = new hu(this, j, (byte) 14);
            Pattern pattern = dk.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = ilc.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    izb.X(textView, gyb.d5, null);
                    textView.setTextSize(1, 16.0f);
                    if (ki6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    ad0 ad0Var = new ad0((cyb) null);
                    ad0Var.s(bm.M(12.0f));
                    mf0 mf0Var = new mf0(parentActivity);
                    mf0Var.setRoundRadius(bm.M(20.0f));
                    if (ki6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(mf0Var, l3f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    zu2.s(textView2, gyb.y8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (ki6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(ki6.M0(2131748966, null));
                    boolean z = ki6.a0;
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
                    frameLayout.addView(textView2, l3f.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (ki6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, l3f.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (wlc.B(user)) {
                            ad0Var.p = 0.8f;
                            ad0Var.f(12);
                            mf0Var.n(null, null, ad0Var, user);
                        } else if (user.id == e2) {
                            ad0Var.p = 0.8f;
                            ad0Var.f(1);
                            mf0Var.n(null, null, ad0Var, user);
                        } else {
                            ad0Var.p = 1.0f;
                            ad0Var.q(user);
                            mf0Var.g(user, ad0Var);
                        }
                    } else {
                        ad0Var.p(chat);
                        mf0Var.g(chat, ad0Var);
                    }
                    textView.setText(bm.V2(str));
                    alertDialog$Builder.j(ki6.M0(2131748986, null), new m0(huVar, (byte) 10));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        dk.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(uv7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void T4(String str, boolean z) {
        l5(true, false, true, false);
        r5a r5aVar = this.Z;
        if (r5aVar != null) {
            r5aVar.b(true);
        }
        bm3 bm3Var = this.Y;
        if (bm3Var != null) {
            bm3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void U2() {
        float f;
        if (joa.r.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        wt4.d(this.g0, n4c.B(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
        nm3[] nm3VarArr;
        this.d0 = f;
        for (nm3 nm3Var : this.f0) {
            km3 km3Var = nm3Var.a;
            for (int i = 0; i < km3Var.getChildCount(); i++) {
                View childAt = km3Var.getChildAt(i);
                if (childAt != null && RecyclerView.T(childAt) >= nm3Var.d.f + 1) {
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
        wt4.d(this.k0, n4c.B(f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        dl3 dl3Var = this.F0;
        if (dl3Var != null) {
            dl3Var.invalidate();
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
            nm3 nm3Var = this.f0[0];
            nm3Var.d.H = z;
            if (!z && z2) {
                boolean f0 = nm3Var.a.f0();
                nm3[] nm3VarArr = this.f0;
                if (f0) {
                    nm3VarArr[0].a.post(new nj3(this, (byte) 0));
                } else {
                    nm3VarArr[0].d.f();
                }
            }
        }
    }

    public final void W2() {
        wt4.d(this.m0, n4c.B(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final void W3(int i, v06 v06Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            v06Var.v();
            if (getParentActivity() == null) {
                return;
            }
            im3 im3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence2 = this.H2;
            wk3 wk3Var = this.D1;
            if (wk3Var != null) {
                charSequence = wk3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            om3 om3Var = new om3(this.arguments);
            om3Var.E2 = im3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    om3Var.F2 = null;
                } else {
                    om3Var.F2 = arrayList;
                    om3Var.G2 = null;
                    om3Var.O2 = false;
                    if (om3Var.D1 != null) {
                        om3Var.D2(charSequence);
                    } else {
                        om3Var.b4 = charSequence;
                    }
                }
            } else if (str != null) {
                om3Var.Z4(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    om3Var.H2 = null;
                } else {
                    om3Var.H2 = charSequence2;
                    om3Var.G2 = null;
                    om3Var.F2 = null;
                    if (om3Var.D1 != null) {
                        om3Var.D2(charSequence);
                    } else {
                        om3Var.b4 = charSequence;
                    }
                }
            }
            launchActivity.u0(om3Var, false, true);
        }
    }

    public final void W4(boolean z) {
        nm3 nm3Var;
        if (joa.o() > 1 && bf6.e(32768)) {
            nm3[] nm3VarArr = this.f0;
            if (z) {
                if (nm3VarArr != null && (nm3Var = nm3VarArr[0]) != null) {
                    nm3Var.setLayerType(2, null);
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
            if (nm3VarArr != null) {
                int i = 0;
                while (true) {
                    nm3[] nm3VarArr2 = this.f0;
                    if (i >= nm3VarArr2.length) {
                        break;
                    }
                    nm3 nm3Var2 = nm3VarArr2[i];
                    if (nm3Var2 != null) {
                        nm3Var2.setLayerType(0, null);
                        nm3Var2.setClipChildren(true);
                        nm3Var2.setClipToPadding(true);
                        nm3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            dl3 dl3Var = this.F0;
            if (dl3Var != null) {
                dl3Var.setLayerType(0, null);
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
        gl3 gl3Var;
        wb wbVar;
        cm3 cm3Var;
        boolean z2;
        boolean z3;
        if (!this.s3 && (((gl3Var = this.H3) == null || !gl3Var.c()) && (((wbVar = this.L0) == null || wbVar.getVisibility() != 0) && ((cm3Var = this.A0) == null || !cm3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                cm3 cm3Var2 = this.A0;
                if (cm3Var2 != null && cm3Var2.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cm3 cm3Var3 = this.A0;
                if (cm3Var3 != null && cm3Var3.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                joa.m(this.currentAccount);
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
        wb wbVar;
        if (!this.l2 && ((wbVar = this.L0) == null || wbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        w64 w64Var = this.K3;
        if (w64Var != null) {
            ((bq6) w64Var.a).F.a(z, true);
        }
    }

    public final void X3() {
        oj7.s1(this.currentAccount).j0(null);
    }

    public final void X4(float f) {
        nm3[] nm3VarArr = this.f0;
        int i = 0;
        if (nm3VarArr != null) {
            int paddingTop = nm3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                nm3[] nm3VarArr2 = this.f0;
                if (i2 >= nm3VarArr2.length) {
                    break;
                }
                nm3VarArr2[i2].a.setTopGlowOffset(paddingTop);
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
                yn ynVar = this.G3;
                float f2 = (int) f;
                float f3 = ynVar.f;
                ynVar.h = f2;
                ynVar.setTranslationY(f3 + f2);
                this.G3.setAlpha(q4f.a(currentActionBarHeight, 0.0f, 1.0f));
                yn ynVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                ynVar2.setVisibility(i);
            }
            a3();
            this.fragmentView.invalidate();
        }
    }

    public final void Y2() {
        S2();
        wt4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
        T2();
        W2();
        U2();
        V2();
    }

    public final void Y3() {
        if (this.h4.g()) {
            oj7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        if (joa.o() != 0) {
            bf6.e(32768);
        }
        p5();
    }

    public final void Z2() {
        int i;
        if (t3() > 0.5f) {
            i = 2131745346;
        } else {
            i = 2131745453;
        }
        String M0 = ki6.M0(i, null);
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
            oj7 messagesController = getMessagesController();
            messagesController.l0 = false;
            messagesController.getNotificationCenter().k(uv7.r, Boolean.TRUE);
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
        float a = 1.0f - q4f.a(((-this.O) - r3()) / bm.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.w3, this.h.e);
        float f2 = this.b.e;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - t3()) * a);
        this.Y.setAlpha(max2);
        bm3 bm3Var = this.Y;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        bm3Var.setVisibility(i);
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
        if (i == 103 && bf2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || bf2.t0(chat2)) {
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
                    om3.this.K4(i, j, chat2, z, z2);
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
        if (joa.o() <= 0) {
            boolean z = o21.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (joa.o() > 1 && bf6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-bm.M(40.0f));
                dl3 dl3Var = this.F0;
                if (dl3Var != null) {
                    dl3Var.setTranslationX(f2);
                }
                bm3 bm3Var = this.Y;
                if (bm3Var != null) {
                    bm3Var.setTranslationX(f2);
                }
                gl3 gl3Var = this.H3;
                if (gl3Var != null && gl3Var.getFragmentView() != null && !this.E) {
                    this.H3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.d4;
            float f4 = (-bm.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            dl3 dl3Var2 = this.F0;
            if (dl3Var2 != null) {
                dl3Var2.setScaleX(f5);
                this.F0.setScaleY(f5);
                this.F0.setTranslationX(f4);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            bm3 bm3Var2 = this.Y;
            if (bm3Var2 != null) {
                bm3Var2.setTranslationX(f4);
                this.Y.setScaleX(f5);
                this.Y.setScaleY(f5);
            }
            gl3 gl3Var2 = this.H3;
            if (gl3Var2 != null && gl3Var2.getFragmentView() != null) {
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
        hashSet.add(Integer.valueOf(gyb.Rk));
        hashSet.add(Integer.valueOf(gyb.Qk));
        hashSet.add(Integer.valueOf(gyb.Vk));
        hashSet.add(Integer.valueOf(gyb.Uk));
        hashSet.add(Integer.valueOf(gyb.Tk));
        hashSet.add(Integer.valueOf(gyb.Sk));
        hashSet.add(Integer.valueOf(gyb.Li));
        hashSet.add(Integer.valueOf(gyb.a8));
        hashSet.add(Integer.valueOf(gyb.He));
        hashSet.add(Integer.valueOf(gyb.Bj));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.Ge));
        hashSet.add(Integer.valueOf(gyb.Fe));
        hashSet.add(Integer.valueOf(gyb.Ee));
        hashSet.add(Integer.valueOf(gyb.De));
        hashSet.add(Integer.valueOf(gyb.qj));
        hashSet.add(Integer.valueOf(gyb.oj));
        hashSet.add(Integer.valueOf(gyb.pj));
        hashSet.add(Integer.valueOf(gyb.N8));
        hashSet.add(Integer.valueOf(gyb.Z8));
        hashSet.add(Integer.valueOf(gyb.Q8));
        hashSet.add(Integer.valueOf(gyb.P8));
        hashSet.add(Integer.valueOf(gyb.O8));
        hashSet.add(Integer.valueOf(gyb.M9));
        hashSet.add(Integer.valueOf(gyb.L9));
        hashSet.add(Integer.valueOf(gyb.a9));
        hashSet.add(Integer.valueOf(gyb.g9));
        hashSet.add(Integer.valueOf(gyb.Rl));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.Y8));
        hashSet.add(Integer.valueOf(gyb.X8));
        hashSet.add(Integer.valueOf(gyb.W8));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.G7));
        hashSet.add(Integer.valueOf(gyb.H7));
        hashSet.add(Integer.valueOf(gyb.b9));
        hashSet.add(Integer.valueOf(gyb.h9));
        hashSet.add(Integer.valueOf(gyb.f9));
        hashSet.add(Integer.valueOf(gyb.S8));
        hashSet.add(Integer.valueOf(gyb.i9));
        hashSet.add(Integer.valueOf(gyb.d9));
        hashSet.add(Integer.valueOf(gyb.e9));
        hashSet.add(Integer.valueOf(gyb.F7));
        hashSet.add(Integer.valueOf(gyb.V7));
        hashSet.add(Integer.valueOf(gyb.U7));
        hashSet.add(Integer.valueOf(gyb.T7));
        hashSet.add(Integer.valueOf(gyb.S7));
        hashSet.add(Integer.valueOf(gyb.R7));
        hashSet.add(Integer.valueOf(gyb.Q7));
        hashSet.add(Integer.valueOf(gyb.P7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.E7));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.j6));
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.e7));
        hashSet.add(Integer.valueOf(gyb.ik));
        hashSet.add(Integer.valueOf(gyb.T5));
        hashSet.add(Integer.valueOf(gyb.v9));
        hashSet.add(Integer.valueOf(gyb.t9));
        hashSet.add(Integer.valueOf(gyb.u9));
        hashSet.add(Integer.valueOf(gyb.s9));
        hashSet.add(Integer.valueOf(gyb.r9));
        hashSet.add(Integer.valueOf(gyb.q9));
        hashSet.add(Integer.valueOf(gyb.p9));
        hashSet.add(Integer.valueOf(gyb.o9));
        hashSet.add(Integer.valueOf(gyb.n9));
        hashSet.add(Integer.valueOf(gyb.m9));
        hashSet.add(Integer.valueOf(gyb.l9));
        hashSet.add(Integer.valueOf(gyb.k9));
        hashSet.add(Integer.valueOf(gyb.j9));
        hashSet.add(Integer.valueOf(gyb.c9));
        hashSet.add(Integer.valueOf(gyb.T8));
        hashSet.add(Integer.valueOf(gyb.R8));
        hashSet.add(Integer.valueOf(gyb.V8));
        hashSet.add(Integer.valueOf(gyb.U8));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.O9));
        hashSet.add(Integer.valueOf(gyb.N9));
        hashSet.add(Integer.valueOf(gyb.qi));
        hashSet.add(Integer.valueOf(gyb.C5));
        hashSet.add(Integer.valueOf(gyb.y8));
        hashSet.add(Integer.valueOf(gyb.A8));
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
            float U1 = bm.U1(0.98f, 1.0f, f2);
            this.a0.setScaleX(U1);
            this.a0.setScaleY(U1);
            this.a0.setAlpha(f2);
            e5a e5aVar = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            e5aVar.setVisibility(i2);
        }
        gtc gtcVar = this.b0;
        on0 on0Var = this.s;
        if (gtcVar != null) {
            float f3 = 1.0f - on0Var.e;
            gtcVar.setAlpha(f3);
            gtc gtcVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            gtcVar2.setVisibility(i);
        }
        sl4 sl4Var = this.c0;
        if (sl4Var != null) {
            float f4 = on0Var.e;
            sl4Var.setAlpha(f4);
            sl4 sl4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            sl4Var2.setVisibility(i3);
        }
    }

    public final void b4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", ilc.h(this.currentAccount).e());
        presentFragment(new gw1(bundle));
    }

    public final void b5(nm3 nm3Var, float f) {
        int i;
        if (this.U != f) {
            this.U = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            nm3Var.a.setViewsOffset(f);
            km3 km3Var = nm3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            km3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > bm.M(90.0f) && !this.V) {
                dl3 dl3Var = this.F0;
                ValueAnimator valueAnimator = dl3Var.I0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    dl3Var.i(dl3Var.q0, true);
                    this.V = true;
                    getOrCreateStoryViewer().u(new yj3(this, (byte) 0));
                }
            }
        }
    }

    public final void c3(boolean z) {
        int i;
        int i2;
        if (this.D0 != null && this.actionBar != null) {
            int i3 = bm.n;
            int M = bm.M(this.a);
            int i4 = this.q4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.b0 != null) {
                i = bm.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            rm3 rm3Var = this.L1;
            if (rm3Var != null) {
                i2 = (int) rm3Var.c(bm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            vl3 vl3Var = this.D0;
            SparseArray sparseArray = vl3Var.h;
            vl3Var.W0 = i7;
            vl3Var.X0 = i3;
            zc9 zc9Var = vl3Var.b0;
            if (z) {
                zc9Var.x1(0, i7, 0, i3);
            } else {
                zc9Var.setPadding(0, i7, 0, i3);
            }
            vl3Var.P0.j(vl3Var.W0, vl3Var.X0, z);
            z5a z5aVar = vl3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) z5aVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = vl3Var.W0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != vl3Var.X0) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = vl3Var.X0;
                z5aVar.requestLayout();
            }
            m6a.Q(vl3Var.i0, vl3Var.l0, vl3Var.W0, vl3Var.X0, z);
            m6a.Q(vl3Var.n0, vl3Var.q0, vl3Var.W0, vl3Var.X0, z);
            m6a.Q(vl3Var.u0, vl3Var.x0, vl3Var.W0, vl3Var.X0, z);
            js8 js8Var = vl3Var.s0;
            int i10 = vl3Var.W0;
            int i11 = vl3Var.X0;
            js8Var.setClipToPadding(false);
            akc akcVar = js8Var.c;
            js8Var.K = z;
            js8Var.setPadding(0, i10, 0, i11);
            if (z) {
                akcVar.x1(0, i10, 0, i11);
            } else {
                akcVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) akcVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            js8Var.K = false;
            a5a a5aVar = vl3Var.J0;
            if (a5aVar != null) {
                a5aVar.b(vl3Var.W0, vl3Var.X0, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof zk4) {
                    ((zk4) view).j(vl3Var.W0, vl3Var.X0, z);
                }
            }
            for (int i13 = 0; i13 < vl3Var.getChildCount(); i13++) {
                if (vl3Var.getChildAt(i13) instanceof zk4) {
                    ((zk4) vl3Var.getChildAt(i13)).j(vl3Var.W0, vl3Var.X0, z);
                }
            }
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        sy6 d0 = sy6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new je7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void c5() {
        getContactsController().B();
        xs xsVar = new xs(getParentActivity(), this.currentAccount, getResourceProvider(), new vj3(this, r1, (byte) 0), new xf3(r1, (byte) 2));
        vy0 i = ft8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = xsVar;
        i.S0 = (byte) 49;
        i.show();
        vy0[] vy0VarArr = {i};
        i.I(gyb.b5);
    }

    @Override
    public final boolean canBeginSlide() {
        cm3 cm3Var;
        if (!this.H3.c()) {
            if (this.T0 == 3 && (cm3Var = this.A0) != null && cm3Var.getVisibility() == 0 && this.A0.L > 0) {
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
            vl3 vl3Var = this.D0;
            if (vl3Var != null) {
                vl3Var.S();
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
        izb.l(e30Var, 3, gyb.n8, getResourceProvider());
        izb.a(e30Var, gyb.t8, getResourceProvider(), true);
        izb.l(e30Var, 1, gyb.p8, getResourceProvider());
        izb.b(e30Var, gyb.s8, getResourceProvider(), true);
        if (e30Var.A1 == null) {
            c6 c6Var = new c6(e30Var, e30Var.getContext(), e30Var.K0, e30Var.P0);
            e30Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            e30Var.addView(e30Var.A1);
        }
        e30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(bm.M(4.0f));
        e30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-bm.M(3.0f));
        if (!this.inPreviewMode && (!bm.R1() || this.Y2 == 0 || G3())) {
            return e30Var;
        }
        e30Var.setOccupyStatusBar(false);
        return e30Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.createView(android.content.Context):android.view.View");
    }

    public final void d3() {
        if (this.L1 != null) {
            float U1 = bm.U1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(U1);
            this.L1.setScaleY(U1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = oj7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new oo0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean d5(defpackage.ki3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.d5(ki3):boolean");
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.didReceivedNotification(int, int, java.lang.Object[]):void");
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
            j8d.a(getParentActivity(), new rd(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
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
        this.V3.addListener(new ml3(this, z, (byte) 1));
        this.V3.start();
    }

    public final void f3() {
        if (bm.R1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                vl3 vl3Var = this.D0;
                if (vl3Var != null) {
                    vl3Var.e0.Q(this.Y1, tLObject);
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
            SharedPreferences e1 = oj7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                bm.g3(new nj3(this, (byte) 2), 1000L);
            }
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        v06 v06Var = this.M0;
        if (v06Var != null) {
            v06Var.v();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.o0) {
            aVar.r(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.g5():void");
    }

    @Override
    public final dr5 getBackButtonState() {
        if (!G3() && !this.H3.f) {
            return dr5.b;
        }
        return dr5.a;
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
        ofFloat2.addUpdateListener(new qj3(this, (byte) 1));
        this.g4.setInterpolator(f73.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3(String str) {
        if (this.actionBar.d(str)) {
            return;
        }
        s6 t = this.actionBar.t(str);
        boolean z = this.X;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new pe0(true));
            izb.s(this.i1, gyb.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = gyb.t8;
            izb.R(imageView2, gyb.c0(getThemedColor(i), 1, -1), null, izb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new sj3(this, (byte) 5));
            t.addView(this.i1, l3f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(bm.o());
        this.j1.setTextColor(getThemedColor(gyb.s8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        t.addView(numberTextView2, l3f.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new y52((byte) 3));
        this.m1 = t.f(100, 2131232303, bm.M(48.0f));
        this.n1 = t.f(104, 2131232266, bm.M(48.0f));
        this.o1 = t.f(107, 2131232061, bm.M(48.0f));
        this.l1 = t.g(102, 2131232118, bm.M(48.0f), ki6.M0(2131751557, null));
        t7 g = t.g(0, 2131231250, bm.M(48.0f), ki6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), l3f.o(5, -1));
        this.s1 = g.e(105, 2131232061, ki6.M0(2131754157, null));
        this.p1 = g.e(108, 2131232303, ki6.M0(2131751412, null));
        this.q1 = g.e(109, 2131232056, ki6.M0(2131750771, null));
        this.r1 = g.e(110, 2131232339, ki6.M0(2131750669, null));
        this.u1 = g.e(101, 2131232225, ki6.M0(2131748399, null));
        this.t1 = g.e(103, 2131232102, ki6.M0(2131752048, null));
        this.v1 = g.e(106, 2131232077, ki6.M0(2131753678, null));
        this.n1.setOnLongClickListener(new xj3(this, (byte) 1));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(g);
        q5(false);
    }

    public final void h4() {
        presentFragment(new PrivacySettingsActivity());
        bm.i3(this.parentLayout, "newChatsRow");
    }

    public final void h5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131749040, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.V2(ki6.M0(2131749041, null));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    alertDialog$Builder.j(ki6.M0(2131749271, null), new tj3(this, (byte) 5));
                    showDialog(deVar, new pj3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    public final void i3() {
        int i;
        vl3 vl3Var = this.D0;
        if ((vl3Var != null && vl3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.p2 != null) {
            i = 2;
        } else if (!this.n2) {
            i = 1;
        } else {
            i = 0;
        }
        vl3 vl3Var2 = new vl3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new aj9(this));
        this.D0 = vl3Var2;
        this.glassEngine.c(vl3Var2);
        ((hm3) this.fragmentView).addView(this.D0, this.C0);
        vl3 vl3Var3 = this.D0;
        vl3Var3.e0.V = new xl3(this);
        vl3Var3.l0.setOnItemClickListener(new tj3(this, (byte) 0));
        this.D0.q0.setOnItemClickListener(new tj3(this, (byte) 1));
        this.D0.x0.setOnItemClickListener(new uj3(this, (byte) 0));
        this.D0.q0.setOnItemLongClickListener(new tj3(this, (byte) 2));
        this.D0.b0.setOnItemClickListener(new tj3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new qk3(this));
        this.D0.setFilteredSearchViewDelegate(new tj3(this, (byte) 4));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.i5(long, android.view.View):void");
    }

    @Override
    public final boolean isLightStatusBar() {
        gl3 gl3Var;
        if (!this.l2 && (gl3Var = this.H3) != null && gl3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (hp2.h(getThemedColor(gyb.X5)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final p55 j() {
        return this.s4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new ql3(this, parentActivity);
                FrameLayout.LayoutParams d = l3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((hm3) this.fragmentView).addView(undoView, i2, d);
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
        bm.D3(i, view, null);
        gy0.APP_ERROR.a();
        if (j >= 0) {
            str = wlc.r(oj7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().N3()) {
            K = m41.b0(this).Q(2131624214, 36, bm.V2(ki6.a0(null, null, 2131743318, str)));
        } else {
            K = m41.b0(this).K(2131624214, bm.V2(ki6.a0(null, null, 2131743318, str)), ki6.M0(2131743317, null), new yj3(this, (byte) 3));
        }
        K.j();
    }

    public final void k3(final long j, final long j2, boolean z, final dac dacVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        char c;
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
                        if (si3.B(j)) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (X1 != null) {
                                M0 = ki6.M0(2131745230, null);
                                b0 = ki6.b0(this.h2, wlc.r(X1));
                                M02 = ki6.M0(2131745274, null);
                            } else {
                                return;
                            }
                        } else if (si3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = ki6.M0(2131745230, null);
                                b0 = ki6.b0(this.i2, ki6.M0(2131745541, null));
                                M02 = ki6.M0(2131745274, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.h2 != null) {
                                    M0 = ki6.M0(2131745230, null);
                                    b0 = ki6.b0(this.h2, wlc.r(X12));
                                    M02 = ki6.M0(2131745274, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                            if (M03 != null) {
                                String str = M03.title;
                                if (j2 != 0) {
                                    c = 0;
                                    if (getMessagesController().j4.f(M03.id, j2) != null) {
                                        str = ((Object) str) + " " + f.title;
                                    }
                                } else {
                                    c = 0;
                                }
                                if (this.j2 != null) {
                                    M0 = ki6.M0(2131754359, null);
                                    String str2 = this.j2;
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    b0 = ki6.b0(str2, objArr);
                                    M02 = ki6.M0(2131754479, null);
                                } else {
                                    M0 = ki6.M0(2131745230, null);
                                    String str3 = this.i2;
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    b0 = ki6.b0(str3, objArr2);
                                    M02 = ki6.M0(2131745274, null);
                                }
                            } else {
                                return;
                            }
                        }
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = bm.V2(b0);
                        alertDialog$Builder.j(M02, new vd() {
                            @Override
                            public final void o(de deVar2, int i2) {
                                om3.this.k3(j, j2, false, dacVar);
                            }
                        });
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                        if (showDialog(deVar) == null) {
                            deVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable bh2Var = new bh2(this, j, new w40(this, j, j2, dacVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        n5(getMessagesController().M0(Long.valueOf(-j)), bh2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = ki6.a0(null, null, 2131754059, wlc.k(X13, true), wlc.k(X14, true));
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = a0;
                    deVar2.U = TextUtils.concat(bm.V2(ki6.a0(null, null, 2131754060, wlc.k(X13, true), wlc.k(X14, true))));
                    alertDialog$Builder2.j(ki6.a0("Send", null, 2131745274, new Object[0]), new ow2(bh2Var, (byte) 22));
                    alertDialog$Builder2.g(ki6.a0("Cancel", null, 2131752564, new Object[0]), new mja((byte) 3));
                    showDialog(deVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bm7.a(j, j2));
                    if (this.E2.r(this, arrayList, null, false, this.L2, this.M2, this.N2, dacVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (si3.D(j)) {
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
                if (bf2.N(M04) && bf2.w(1, M04)) {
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
            de deVar3 = new de(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new lk3(this, deVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                deVar3.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void k4() {
        oj7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        r5();
    }

    public final void k5(boolean z) {
        if (this.f0 != null && this.O3 != z) {
            this.O3 = z;
            int i = 0;
            while (true) {
                nm3[] nm3VarArr = this.f0;
                if (i < nm3VarArr.length) {
                    if (z) {
                        nm3VarArr[i].a.setScrollbarFadingEnabled(false);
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
        ir5 ir5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (ir5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) ir5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void l4() {
        oj7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        r5();
    }

    public final void l5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.l5(boolean, boolean, boolean, boolean):void");
    }

    public final void m3(long j, boolean z) {
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                nm3[] nm3VarArr = this.f0;
                if (i < nm3VarArr.length) {
                    int childCount = nm3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.f0[i].a.getChildAt(i2);
                            if (childAt instanceof ki3) {
                                ki3 ki3Var = (ki3) childAt;
                                if (ki3Var.getDialogId() == j) {
                                    ki3Var.c0(z, true);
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
        oj7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        r5();
    }

    public final void m5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !joa.w) {
            if (!this.L || this.F0.g()) {
                eaa[] eaaVarArr = new eaa[1];
                TLRPC.User f = ilc.h(ilc.t0).f();
                yva titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.F3.f();
                    Drawable drawable = this.F3.f[0];
                    Rect rect = bm.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - bm.M(16.0f);
                    i = bm.M(4.0f) + (rect.centerX() - bm.M(16.0f));
                    yn ynVar = this.G3;
                    if (ynVar != null) {
                        ynVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                hl3 hl3Var = new hl3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), eaaVarArr);
                if (f != null && si3.g(f.emoji_status) > 0) {
                    hl3Var.setExpireDateHint(si3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    hl3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof qm) {
                        l = Long.valueOf(((qm) drawable2).h());
                    } else {
                        l = null;
                    }
                    hl3Var.setSelected(l);
                }
                hl3Var.setSaveState(1);
                hl3Var.y(this.F3, titleTextView);
                il3 il3Var = new il3(this, hl3Var);
                this.N0 = il3Var;
                eaaVarArr[0] = il3Var;
                il3Var.showAsDropDown(this.actionBar, bm.M(16.0f), i2, 48);
                eaaVarArr[0].a();
            }
        }
    }

    public final void n4() {
        oj7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        r5();
    }

    public final void n5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.n5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final java.util.ArrayList o3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.o3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void o4(xk0 xk0Var) {
        ArrayList arrayList = xk0Var.c;
        if (arrayList.size() == 1) {
            s35 s35Var = new s35(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            s35Var.V0(true);
            showDialog(s35Var);
            return;
        }
        w25.a1(false, xk0Var);
    }

    public final void o5(boolean z) {
        nm3[] nm3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            nm3VarArr = this.f0;
            if (i2 >= nm3VarArr.length) {
                break;
            }
            nm3VarArr[i2].a.H0();
            i2++;
        }
        if (z && nm3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = nm3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().T0().size()) {
            ti7 ti7Var = (ti7) getMessagesController().T0().get(this.f0[c].h);
            boolean d = ti7Var.d();
            nm3[] nm3VarArr2 = this.f0;
            if (d) {
                nm3 nm3Var = nm3VarArr2[c];
                nm3Var.s = this.T0;
                km3 km3Var = nm3Var.a;
                int i4 = km3.D3;
                km3Var.K1();
            } else {
                if (nm3VarArr2[c ^ 1].s == 7) {
                    nm3VarArr2[c].s = 8;
                } else {
                    nm3VarArr2[c].s = 7;
                }
                nm3VarArr2[c].a.setScrollEnabled(true);
                oj7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                ti7[] ti7VarArr = messagesController.N;
                ti7 ti7Var2 = ti7VarArr[c2];
                if (ti7Var2 != ti7Var) {
                    ti7VarArr[c2] = ti7Var;
                    int i5 = c2 ^ 1;
                    if (ti7VarArr[i5] == ti7Var) {
                        ti7VarArr[i5] = null;
                    }
                    if (ti7VarArr[c2] == null) {
                        if (ti7Var2 != null) {
                            ti7Var2.k.clear();
                            ti7Var2.l.clear();
                        }
                    } else {
                        messagesController.i5(null);
                    }
                }
            }
            nm3[] nm3VarArr3 = this.f0;
            if (nm3VarArr3.length > 1) {
                nm3VarArr3[1].F = ti7Var.p;
            }
            nm3 nm3Var2 = nm3VarArr3[c];
            tk3 tk3Var = nm3Var2.d;
            tk3Var.h = nm3Var2.s;
            tk3Var.f();
            nm3 nm3Var3 = this.f0[c];
            pk3 pk3Var = nm3Var3.c;
            if (nm3Var3.s == 0 && y3() && this.f0[c].w == 2) {
                i = 1;
            }
            pk3Var.g1(i, (int) this.O);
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
                vl3 vl3Var = this.D0;
                if (vl3Var != null) {
                    vl3Var.S();
                    return false;
                }
            }
        } else {
            v06 v06Var = this.M0;
            if (v06Var != null) {
                if (z) {
                    v06Var.v();
                    this.M0 = null;
                    return false;
                }
            } else {
                cm3 cm3Var = this.A0;
                if (cm3Var != null && cm3Var.n) {
                    if (z) {
                        cm3Var.setIsEditing(false);
                        e5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.C()) {
                        if (z) {
                            vl3 vl3Var2 = this.D0;
                            if (vl3Var2 != null && vl3Var2.getVisibility() == 0) {
                                this.D0.R(false);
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
                        cm3 cm3Var2 = this.A0;
                        if (cm3Var2 != null && cm3Var2.getVisibility() == 0 && !this.j3) {
                            cm3 cm3Var3 = this.A0;
                            if (!cm3Var3.Q && !this.o3) {
                                ArrayList arrayList = cm3Var3.h;
                                if (!arrayList.isEmpty() && cm3Var3.M != ((ck4) arrayList.get(0)).a) {
                                    if (z) {
                                        cm3 cm3Var4 = this.A0;
                                        ArrayList arrayList2 = cm3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            cm3Var4.i((ck4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        wk3 wk3Var = this.D1;
                        if (wk3Var != null && wk3Var.T0()) {
                            if (z) {
                                this.D1.M0(true);
                            }
                        } else {
                            dl3 dl3Var = this.F0;
                            if (dl3Var.P == 0 && dl3Var.T.K0() != 0) {
                                dl3Var.h.D0(0);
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
        cm3 cm3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                vl3 vl3Var = this.D0;
                if (vl3Var != null) {
                    vl3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
            AnimatorSet animatorSet = this.y1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.L && (cm3Var = this.A0) != null && cm3Var.getVisibility() == 0 && this.r.f) {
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
        if (!isInPreviewMode() && (wbVar = this.L0) != null && wbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        X2();
        this.s0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        xm5 xm5Var;
        super.onBecomeFullyVisible();
        if (G3()) {
            SharedPreferences e1 = oj7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                oj7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                c5();
            }
        }
        if (this.s0 && !this.t0 && (xm5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            xm5Var.w();
        }
        bm.g3(new yj3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v06 v06Var = this.M0;
        if (v06Var != null) {
            v06Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        de deVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (deVar = this.V1) != null && dialog == deVar && getParentActivity() != null) {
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
            this.W1 = oj7.f1().getBoolean("askAboutContacts", true);
            joa.t();
        }
        uv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new s9d(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.c(uv7.n4);
            if (!this.n2) {
                this.L3.c(uv7.N4);
                this.L3.c(uv7.F4);
                this.L3.b(uv7.S2);
                this.L3.b(uv7.f2);
            }
            s9d s9dVar = this.L3;
            s9dVar.b(uv7.r);
            s9dVar.b(uv7.P2);
            s9dVar.b(uv7.Q2);
            s9dVar.b(uv7.R2);
            s9dVar.b(2);
            s9dVar.b(uv7.a0);
            s9dVar.b(uv7.N);
            s9dVar.b(uv7.J2);
            s9dVar.b(uv7.j0);
            s9dVar.b(uv7.h0);
            s9dVar.b(uv7.I);
            s9dVar.b(uv7.J);
            s9dVar.b(uv7.L);
            s9dVar.b(uv7.R0);
            s9dVar.b(uv7.u0);
            s9dVar.b(uv7.v5);
            s9dVar.b(uv7.U0);
            s9dVar.b(uv7.V1);
            s9dVar.b(uv7.g5);
            s9dVar.b(uv7.L2);
            s9dVar.b(uv7.f0);
            s9dVar.b(uv7.u1);
            s9dVar.b(uv7.d5);
            s9dVar.b(uv7.e5);
            s9dVar.b(uv7.M);
            s9dVar.b(uv7.r5);
            s9dVar.b(uv7.k5);
            this.L3.c(uv7.p0);
        }
        s9d s9dVar2 = this.L3;
        s9dVar2.b(uv7.v);
        s9dVar2.b(uv7.X4);
        s9dVar2.b(uv7.f5);
        s9dVar2.b(uv7.V);
        s9dVar2.b(uv7.Q4);
        s9dVar2.b(uv7.y5);
        s9dVar2.b(uv7.A5);
        s9dVar2.b(uv7.c3);
        s9dVar2.b(uv7.g3);
        s9dVar2.b(uv7.l5);
        s9dVar2.b(uv7.B3);
        s9dVar2.b(uv7.D3);
        s9dVar2.b(uv7.X5);
        s9dVar2.b(uv7.Y5);
        s9dVar2.b(uv7.T3);
        s9dVar2.b(uv7.U3);
        if (this.T0 == 0) {
            this.L3.b(uv7.E5);
            this.L3.b(uv7.R1);
        }
        y4(getAccountInstance());
        egb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new ifb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            yb3 yb3Var = this.X3;
            if (yb3Var.getParent() != null) {
                ((ViewGroup) yb3Var.getParent()).removeView(yb3Var);
            }
            this.X3 = null;
        }
        if (G3()) {
            egb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            n2a F1 = getMessagesController().F1();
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new tf(a, (byte) 3));
            }
        }
        if (this.X) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        this.o4 = i;
        if (this.X) {
            i2 = bm.M(64.0f);
        }
        this.p4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        bm.r(this.T3);
        bm.r(this.Q3);
        this.P3.R();
        super.onFragmentDestroy();
        s9d s9dVar = this.L3;
        if (s9dVar != null) {
            s9dVar.a();
            this.L3 = null;
        }
        wk3 wk3Var = this.D1;
        if (wk3Var != null) {
            wk3Var.f1();
        }
        eoa eoaVar = this.I2;
        if (eoaVar != null) {
            eoaVar.j();
        }
        vj3 vj3Var = this.J2;
        if (vj3Var != null) {
            bm.r(vj3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = v35.h1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            wk3 wk3Var = this.D1;
            int i = 0;
            if (wk3Var != null && wk3Var.T0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    nm3[] nm3VarArr = this.f0;
                    if (i >= nm3VarArr.length) {
                        break;
                    }
                    nm3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(0.0f);
                    e41 e41Var = this.q3;
                    if (e41Var != null) {
                        e41Var.l();
                    }
                }
                vl3 vl3Var = this.D0;
                if (vl3Var != null) {
                    vl3Var.setTranslationY(this.J0);
                    return;
                }
                return;
            }
            while (true) {
                nm3[] nm3VarArr2 = this.f0;
                if (i >= nm3VarArr2.length) {
                    break;
                }
                nm3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(f);
                e41 e41Var2 = this.q3;
                if (e41Var2 != null) {
                    e41Var2.l();
                }
            }
            vl3 vl3Var2 = this.D0;
            if (vl3Var2 != null) {
                vl3Var2.setTranslationY(this.K0 + this.J0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        bm.r(this.Q3);
        this.P3.R();
        e41 e41Var = this.T;
        if (e41Var != null) {
            e41Var.b();
            this.T = null;
        }
        gl3 gl3Var = this.H3;
        if (gl3Var != null) {
            gl3Var.r = true;
            nl3 nl3Var = gl3Var.a;
            if (nl3Var != null) {
                nl3Var.onPause();
            }
        }
        v06 v06Var = this.M0;
        if (v06Var != null) {
            v06Var.v();
        }
        wk3 wk3Var = this.D1;
        if (wk3Var != null) {
            wk3Var.h1();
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
            nm3[] nm3VarArr = this.f0;
            if (i < nm3VarArr.length) {
                nm3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        kc0 kc0Var;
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
                                sx7.n(this.currentAccount).Y();
                                break;
                            } else {
                                dx7.y0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                ut5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                bm.f3(new yj3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = oj7.f1().edit();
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
            if (Build.VERSION.SDK_INT >= 30 && (kc0Var = FilesMigrationService.e) != null) {
                kc0Var.y0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        om3 om3Var;
        nm3 nm3Var;
        tk3 tk3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        f6a f6aVar;
        wb wbVar;
        super.onResume();
        x4();
        dl3 dl3Var = this.F0;
        char c = 0;
        if (dl3Var != null) {
            ArrayList arrayList = dl3Var.y;
            egb egbVar = dl3Var.s;
            egbVar.k(egbVar.g);
            egbVar.k(egbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = egbVar.x(((ij3) arrayList.get(i)).c);
                if (x != null) {
                    egbVar.Z(x);
                }
            }
        }
        gl3 gl3Var = this.H3;
        if (gl3Var != null) {
            gl3Var.r = false;
            nl3 nl3Var = gl3Var.a;
            if (nl3Var != null) {
                nl3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).v() && (wbVar = this.L0) != null && wbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                nm3[] nm3VarArr = this.f0;
                if (i2 >= nm3VarArr.length) {
                    break;
                }
                nm3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    nm3[] nm3VarArr2 = this.f0;
                    if (i3 >= nm3VarArr2.length) {
                        break;
                    }
                    nm3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        G5(-1, false);
        wk3 wk3Var = this.D1;
        if (wk3Var != null) {
            wk3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        vl3 vl3Var = this.D0;
        if (vl3Var != null && (f6aVar = vl3Var.e0) != null) {
            f6aVar.f();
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
                om3Var = this;
                nx2 nx2Var = new nx2(om3Var, z4, z2, z3, parentActivity);
                if (om3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                bm.g3(nx2Var, j);
            } else {
                om3Var = this;
            }
        } else {
            om3Var = this;
            if (!om3Var.n2 && om3Var.Y2 == 0 && om3Var.a3 == 0 && vef.b() && !vef.a()) {
                if (om3Var.getParentActivity() != null) {
                    if (!oj7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(om3Var.getParentActivity());
                        int i5 = gyb.F5;
                        alertDialog$Builder.l(2131624119, 72, om3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, om3Var.getResourceProvider());
                        String M0 = ki6.M0(2131746940, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        alertDialog$Builder.j(ki6.M0(2131746942, null), new tj3(om3Var, (byte) 8));
                        alertDialog$Builder.g(ki6.M0(2131751731, null), new yc3((byte) 17));
                        om3Var.showDialog(deVar);
                    }
                } else {
                    return;
                }
            } else if (om3Var.Y2 == 0 && om3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (om3Var.getParentActivity() != null) {
                    if (!oj7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(om3Var.getParentActivity());
                        int i6 = gyb.F5;
                        alertDialog$Builder2.l(2131624119, 72, om3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, om3Var.getResourceProvider());
                        String M02 = ki6.M0(2131746956, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.U = M02;
                        alertDialog$Builder2.j(ki6.M0(2131746942, null), new tj3(om3Var, (byte) 9));
                        alertDialog$Builder2.g(ki6.M0(2131751731, null), new yc3((byte) 18));
                        om3Var.showDialog(deVar2);
                    }
                } else {
                    return;
                }
            }
        }
        om3Var.f5();
        if (om3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                nm3[] nm3VarArr3 = om3Var.f0;
                if (i7 >= nm3VarArr3.length) {
                    break;
                }
                nm3 nm3Var2 = nm3VarArr3[i7];
                if (nm3Var2.s == 0 && nm3Var2.w == 2 && nm3Var2.c.K0() == 0 && om3Var.y3()) {
                    om3Var.f0[i7].c.g1(1, (int) om3Var.O);
                }
                nm3[] nm3VarArr4 = om3Var.f0;
                if (i7 == 0) {
                    nm3VarArr4[i7].d.getClass();
                } else {
                    nm3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        om3Var.h5();
        om3Var.setBulletinDelegate(new dz(om3Var, (byte) 9));
        if (om3Var.s3) {
            bm.Y2(om3Var.getParentActivity(), om3Var.classGuid);
        }
        om3Var.H5(0, false);
        om3Var.x5(false, true);
        om3Var.F5(false);
        om3Var.N2();
        om3Var.X2();
        if (om3Var.A0 != null && (nm3Var = om3Var.f0[0]) != null && (tk3Var = nm3Var.d) != null) {
            int i8 = tk3Var.h;
            if (i8 == 7 || i8 == 8) {
                ti7[] ti7VarArr = om3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                ti7 ti7Var = ti7VarArr[c];
                if (ti7Var != null) {
                    om3Var.A0.k(ti7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (joa.o() <= 0) {
            boolean z2 = o21.a;
        } else if (this.f4 && this.g4 == null) {
            a5(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(gyb.X5));
            H2();
            s5();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        om3 om3Var;
        gl3 gl3Var = this.H3;
        if (gl3Var != null && gl3Var.c()) {
            this.H3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (wbVar = this.L0) != null && wbVar.getVisibility() == 0) {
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
        if (!z && (om3Var = this.Z2) != null) {
            om3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        gl3 gl3Var = this.H3;
        if (gl3Var != null && gl3Var.c()) {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            wb wbVar = this.L0;
            if (wbVar != null && wbVar.getVisibility() == 0) {
                wb wbVar2 = this.L0;
                if (z) {
                    wbVar2.setAlpha(1.0f - f);
                } else {
                    wbVar2.setAlpha(f);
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
            SharedPreferences.Editor edit = oj7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            uv7.f(i).k(uv7.l5, new Object[0]);
        }
        oj7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        r5();
        e41 G = m41.b0(this).G(2131624034, 4, ki6.M0(2131753317, null));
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
        e5a e5aVar = this.a0;
        if (e5aVar != null && e5aVar.getVisibility() != 8) {
            f = this.a0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.L) {
            f2 = bm.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.L;
        float f11 = this.O;
        float f12 = this.z1;
        if (z) {
            f3 = (f * f12) + jo4.z(1.0f, f12, f2, f11);
            f4 = this.z3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.z3;
        }
        float f13 = f3 + f4 + this.U;
        bm3 bm3Var = this.Y;
        if (bm3Var != null && bm3Var.getVisibility() == 0) {
            f5 = this.Y.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = bm.M(4.0f) * f5;
        cm3 cm3Var = this.A0;
        if (cm3Var != null) {
            cm3Var.setTranslationY(f13 - M);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + bm.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        rm3 rm3Var = this.L1;
        if (rm3Var != null) {
            float f14 = f6 - M;
            int i2 = -bm.M(3.0f);
            if (this.b0 == null) {
                i = bm.M(44.0f);
            } else {
                i = 0;
            }
            rm3Var.setTranslationY(bm.U1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        qm3 qm3Var = this.M1;
        if (qm3Var != null) {
            qm3Var.setTranslationY(f13 - M);
            float X1 = bm.X1(Math.min(f9, f7), bm.M(7.0f), bm.M(50.0f));
            qm3 qm3Var2 = this.M1;
            float min = Math.min(bm.M(40.0f), (f10 + f8) - X1);
            Matrix matrix = qm3Var2.b;
            if (qm3Var2.e != X1 || qm3Var2.f != min) {
                qm3Var2.e = X1;
                qm3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, X1);
                LinearGradient linearGradient = qm3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                qm3Var2.invalidate();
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
                nm3[] nm3VarArr = this.f0;
                if (i >= nm3VarArr.length) {
                    break;
                }
                nm3VarArr[i].d.getClass();
                i++;
            }
        }
        xm5 xm5Var = this.q0;
        if (xm5Var != null) {
            xm5Var.f(true);
        }
        xm5 xm5Var2 = this.r0;
        if (xm5Var2 != null) {
            xm5Var2.f(true);
        }
        e41.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return bm.M(48.0f) + bm.M(81.0f);
        }
        return bm.M(48.0f);
    }

    public final void q4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 I = m41.b0(this).I(2131624034, ki6.M0(2131746500, null), ki6.M0(2131746499, null));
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
            getMessagesStorage().p2(userFull, false);
        }
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = ki6.M0(2131746496, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131746497, null);
                alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                showDialog(deVar);
                return;
            }
            return;
        }
        zu2.u(null, 2131743437, m41.b0(this), 2131624012, 36);
    }

    public final void q5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.q5(boolean):void");
    }

    public final int r3() {
        if (this.L) {
            return bm.M(81.0f);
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
        oj7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        r5();
    }

    public final void r5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.r5():void");
    }

    public final ti7 s3(nm3 nm3Var) {
        char c;
        if (nm3Var != null) {
            int i = nm3Var.s;
            if (i == 7 || i == 8) {
                ti7[] ti7VarArr = getMessagesController().N;
                if (nm3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return ti7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void s4() {
        oj7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        r5();
        e41 K = m41.b0(this).K(2131623982, ki6.M0(2131753700, null), ki6.M0(2131745129, null), new nj3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void s5() {
        zc9 zc9Var;
        km3 km3Var;
        boolean z;
        int i;
        try {
            wk3 wk3Var = this.D1;
            if (wk3Var != null && wk3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(gyb.He));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(gyb.s8));
            }
            cm3 cm3Var = this.A0;
            int i2 = 0;
            if (cm3Var != null && (cm3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = gyb.pi;
                } else {
                    i = gyb.E8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(gyb.K8), false);
                    this.actionBar.P(getThemedColor(gyb.L8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(gyb.X5));
                }
                y5();
            }
            if (this.f0 != null) {
                while (true) {
                    nm3[] nm3VarArr = this.f0;
                    if (i2 >= nm3VarArr.length) {
                        break;
                    }
                    nm3 nm3Var = nm3VarArr[i2];
                    if (nm3Var != null && (km3Var = nm3Var.a) != null) {
                        km3Var.setGlowColor(getThemedColor(gyb.X5));
                    }
                    i2++;
                }
            }
            vl3 vl3Var = this.D0;
            if (vl3Var != null && (zc9Var = vl3Var.b0) != null) {
                zc9Var.setGlowColor(getThemedColor(gyb.X5));
            }
            yk3 yk3Var = this.E1;
            if (yk3Var != null) {
                yk3Var.setScrimViewBackgroundColor(getThemedColor(gyb.X5));
            }
            xm5 xm5Var = this.q0;
            if (xm5Var != null) {
                xm5Var.i(getThemedColor(gyb.oj));
            }
            xm5 xm5Var2 = this.r0;
            if (xm5Var2 != null) {
                xm5Var2.i(getThemedColor(gyb.oj));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        dl3 dl3Var = this.F0;
        if (dl3Var != null) {
            if (this.H0 && !z) {
                dl3Var.setVisibility(0);
            } else {
                dl3Var.setVisibility(8);
            }
        }
        w5(true);
        r5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final float t3() {
        gl3 gl3Var = this.H3;
        if (gl3Var != null && gl3Var.c()) {
            return this.H3.e;
        }
        return 0.0f;
    }

    public final void t4() {
        oj7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        r5();
        e41 G = m41.b0(this).G(2131624034, 4, ki6.M0(2131753317, null));
        G.j = 5000;
        G.j();
    }

    public final void t5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.t5(boolean, boolean):void");
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            bm3 bm3Var = this.Y;
            on0 on0Var = this.b;
            bm3Var.setBlurredBackgroundVisibility(on0Var.e);
            float a = kwe.a(on0Var.e);
            mf0 mf0Var = this.d3;
            if (mf0Var != null) {
                mf0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                mf0 mf0Var2 = this.d3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                mf0Var2.setVisibility(i3);
            }
            if (this.w0 != null) {
                float U1 = bm.U1(0.9f, 1.0f, a);
                this.w0.setScaleX(U1);
                this.w0.setScaleY(U1);
                this.w0.setAlpha(a);
                o61 o61Var = this.w0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                o61Var.setVisibility(i2);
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

    public final float u3() {
        return -bm.X1(this.b.e, bm.M(4.0f), bm.M(48.0f));
    }

    public final void u4() {
        oj7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        r5();
    }

    public final void u5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.u5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final egb v3() {
        return getMessagesController().O1();
    }

    public final void v4() {
        String str;
        oj7 s1 = oj7.s1(this.currentAccount);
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
        wt4 wt4Var = this.u0;
        if (wt4Var != null) {
            wt4Var.setTranslationY(f);
        }
        wt4 wt4Var2 = this.v0;
        if (wt4Var2 != null) {
            wt4Var2.setTranslationY(f - bm.M(52.0f));
            xm5 xm5Var = this.q0;
            if (xm5Var != null) {
                xm5Var.setTranslationY(f - bm.M(52.0f));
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
            hm3 hm3Var = (hm3) this.fragmentView;
            hm3Var.removeView(undoViewArr[0]);
            hm3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void w4() {
        oj7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        wt4 wt4Var = this.u0;
        if (wt4Var != null) {
            wt4Var.e(z2, z);
        }
        wt4 wt4Var2 = this.v0;
        if (wt4Var2 != null) {
            wt4Var2.e(z2, z);
        }
    }

    public final ti7 x3() {
        nm3[] nm3VarArr = this.f0;
        if (nm3VarArr != null && nm3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (ti7) T0.get(i);
            }
        }
        return null;
    }

    public final void x4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om3.x4():void");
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
                        if (getFileLoader().U(((db7) getDownloadController().H.get(i2)).T0())) {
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
                        i = 2131748326;
                    } else {
                        i = 2131748325;
                    }
                } else {
                    i = 2131748324;
                }
                c8Var.setSubtext(ki6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final boolean y3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            oj7 messagesController = getMessagesController();
            messagesController.getClass();
            if (joa.m1 && messagesController.T.f(2305843009213693953L) != null) {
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
                i = gyb.p8;
            } else {
                i = gyb.I8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = gyb.s8;
            aVar.L(hp2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(hp2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = gyb.n8;
            } else {
                i2 = gyb.H8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(hp2.f(this.z1, themedColor2, getThemedColor(gyb.t8)), false);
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
            oj7 messagesController = getMessagesController();
            cm7 messagesStorage = messagesController.getMessagesStorage();
            qg7 qg7Var = new qg7(messagesController, j2);
            tr3 tr3Var = messagesStorage.a;
            bh2 bh2Var = new bh2(messagesStorage, j2, qg7Var, (byte) 5);
            j2 = j2;
            tr3Var.b(bh2Var);
        }
        getMessagesController().w3(j2, 0L);
        oj7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void z5() {
        eoa eoaVar;
        int i;
        wk3 wk3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (wk3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            A5();
            if (arrayList.isEmpty()) {
                if (this.T0 == 3 && this.h2 == null) {
                    i = 2131750529;
                } else {
                    i = 2131745303;
                }
                String M0 = ki6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.R(M0, true, 350L, f73.h);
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
                    if (!this.c4 && (eoaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = ki6.M0(2131745063, null);
                        eoaVar.j();
                        eoaVar.G = M02;
                        ((yva) eoaVar.a[0].f).l(M02, false);
                        bfa bfaVar = new bfa(eoaVar, (byte) 7);
                        eoaVar.H = bfaVar;
                        bm.g3(bfaVar, 1000L);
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
                        M1 = si3.j(getMessagesController().P2(longValue));
                    }
                    j += M1;
                }
                this.E1.i(i2, j, true);
                this.D1.H2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(ki6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.R(ki6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, f73.h);
                }
            }
            this.W3 = arrayList.isEmpty();
        } else if (this.T0 == 10) {
            B3(arrayList.isEmpty());
        }
    }

    @Override
    public final void H() {
    }
}
