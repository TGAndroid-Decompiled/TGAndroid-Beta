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
public class dk3 extends e implements ap7, am4, b94, jk6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final hg3 G4 = new hg3((byte) 1);
    public static float H4;
    public rj3 A0;
    public ga2 A1;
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
    public kj3 D0;
    public ki3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public kla E0;
    public mi3 E1;
    public xj3 E2;
    public Drawable E3;
    public boolean F;
    public ri3 F0;
    public r7 F1;
    public ArrayList F2;
    public tl F3;
    public boolean G;
    public ek3 G0;
    public final TextPaint G1;
    public String G2;
    public ym G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public ii3 H1;
    public CharSequence H2;
    public ui3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public fha I2;
    public final ji3 I3;
    public ValueAnimator J;
    public float J0;
    public ii3 J1;
    public fe3 J2;
    public final ji3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public jj3 K3;
    public boolean L;
    public sb L0;
    public gk3 L1;
    public boolean L2;
    public hba L3;
    public boolean M;
    public gv5 M0;
    public fk3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public wi3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public dl3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public obc P1;
    public int P2;
    public final hba P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final lh3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public to2 S1;
    public int S2;
    public boolean S3;
    public w21 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final lh3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public hd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public ow7 X0;
    public boolean X1;
    public boolean X2;
    public m93 X3;
    public qj3 Y;
    public xf3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public cz9 Z;
    public xf3 Z0;
    public TLObject Z1;
    public dk3 Z2;
    public ArrayList Z3;
    public final byte a;
    public oy9 a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final fm0 b;
    public llc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final fm0 c;
    public oi4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final fm0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public de0 d3;
    public float d4;
    public final fm0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public rb0 e3;
    public boolean e4;
    public final fm0 f;
    public ck3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public r7 g0;
    public gd0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final fm0 h;
    public r7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public yo5 h4;
    public yq3 i0;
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
    public w21 k4;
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
    public final fm0 n;
    public r7 n0;
    public r7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public iz8 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public jh5 q0;
    public a8 q1;
    public String q2;
    public w21 q3;
    public final dr3 q4;
    public final fm0 r;
    public jh5 r0;
    public a8 r1;
    public final qg7 r2;
    public final on r3;
    public final o05 r4;
    public final fm0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final o05 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final l05 t4;
    public wq4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final ll0 u4;
    public wq4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final ll0 v4;
    public final s5d w;
    public d51 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final ll0 w4;
    public boolean x;
    public mz1 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final ll0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public th3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public dk3(Bundle bundle) {
        super(bundle);
        byte b;
        ll0 ll0Var;
        ll0 ll0Var2;
        ll0 ll0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        t43 t43Var = t43.h;
        this.b = new fm0(1, this, t43Var, 350L, false);
        this.c = new fm0(2, this, t43Var, 350L, false);
        this.d = new fm0(3, this, t43Var, 350L, false);
        this.e = new fm0(4, this, t43Var, 350L, false);
        this.f = new fm0(5, this, t43Var, 350L, false);
        this.h = new fm0(6, this, t43Var, 350L, false);
        this.n = new fm0(7, this, t43Var, 350L, false);
        this.r = new fm0(8, this, t43Var, 350L, false);
        this.s = new fm0(9, this, t43Var, 350L, false);
        this.w = new s5d(new lh3(this, (byte) 7));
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
        this.r3 = new on(null);
        this.I3 = new ji3(this, (byte) 0);
        this.J3 = new ji3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ab4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        bv3 bv3Var = new bv3((byte) 21);
        xd xdVar = new xd(i2, (byte) 5);
        ?? obj = new Object();
        obj.d = new LinkedHashMap();
        obj.a = bv3Var;
        obj.b = (HashSet) hashMap.get(Integer.valueOf(i2));
        obj.c = xdVar;
        this.P3 = obj;
        this.Q3 = new lh3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new lh3(this, (byte) 9);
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
        l05 d = this.glassEngine.d(new gh3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            dr3 dr3Var = new dr3(false);
            this.q4 = dr3Var;
            o05 o05Var = new o05(d);
            this.s4 = o05Var;
            o05Var.f = d;
            o05Var.d = dr3Var;
            o05Var.e = -2;
            o05 o05Var2 = new o05(null);
            this.r4 = o05Var2;
            o05Var2.f = d;
            o05Var2.d = dr3Var;
            o05Var2.e = -3;
            ll0Var2 = new ll0(o05Var, o05Var, o05Var);
            this.w4 = ll0Var2;
            ll0Var2.k = true;
            if (l96.e(262144)) {
                M = gl.M(8.0f);
            } else {
                M = gl.M(48.0f);
            }
            ll0Var2.d = M;
            ll0Var2.e = M;
            ll0Var = new ll0(o05Var2, o05Var2, o05Var2);
            this.u4 = ll0Var;
            ll0Var.k = true;
            int M2 = gl.M(48.0f);
            ll0Var.d = M2;
            ll0Var.e = M2;
            ll0Var3 = new ll0(o05Var2, o05Var2, o05Var2);
            this.v4 = ll0Var3;
        } else {
            this.q4 = null;
            this.r4 = null;
            this.s4 = null;
            ll0Var = new ll0(d, d, d);
            this.u4 = ll0Var;
            ll0Var2 = new ll0(d, d, d);
            this.w4 = ll0Var2;
            ll0Var3 = new ll0(d, d, d);
            this.v4 = ll0Var3;
        }
        ll0 ll0Var4 = new ll0(d, d, d);
        this.x4 = ll0Var4;
        sz4 sz4Var = this.glassEngine;
        ll0Var2.j = sz4Var;
        ll0Var.j = sz4Var;
        ll0Var3.j = sz4Var;
        ll0Var4.j = sz4Var;
    }

    public static void B3(cv1 cv1Var, y57 y57Var) {
        CharSequence charSequence;
        if (y57Var != null && y57Var.r2()) {
            try {
                if (!TextUtils.isEmpty(y57Var.z)) {
                    charSequence = y57Var.z;
                } else {
                    charSequence = y57Var.v;
                }
                CharSequence w1 = gl.w1(charSequence, y57Var.a2, null);
                if (w1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) w1;
                    fp4[] fp4VarArr = (fp4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fp4.class);
                    if (fp4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(fp4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(fp4VarArr[0]);
                        for (int i = 1; i < fp4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(fp4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(fp4VarArr[i]);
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
                        cv1Var.Kb(y57Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public static xf3 m3(ck3 ck3Var) {
        zj3 zj3Var = ck3Var.a;
        for (int i = 0; i < zj3Var.getChildCount(); i++) {
            View childAt = zj3Var.getChildAt(i);
            if (childAt instanceof xf3) {
                xf3 xf3Var = (xf3) childAt;
                if (xf3Var.X()) {
                    return xf3Var;
                }
            }
        }
        return null;
    }

    public static void w4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = F4;
        if (!zArr[i]) {
            ce7 s1 = ce7.s1(i);
            if (s1.k2 == 0 && !s1.getUserConfig().T) {
                SharedPreferences sharedPreferences = ce7.s1(s1.currentAccount).X3;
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
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new i97(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new o87(s1, (byte) 7));
            }
            if (!s1.getUserConfig().U && !s1.l2) {
                s1.l2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new o87(s1, (byte) 13));
            }
            s1.d3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.u3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.u3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new o87(s1, (byte) 5));
            }
            s1.o3(0, pdc.h(i).f(), false);
            uv2.r(i).f();
            ot6.d0(i).w(false);
            gl.e3(new ih3(k5Var, (byte) 1), 200L);
            Iterator it = s1.z3.iterator();
            while (it.hasNext()) {
                ot6.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    @Override
    public final o05 A() {
        return this.s4;
    }

    public final void A2(mi4 mi4Var) {
        kj3 kj3Var;
        if (this.s3 && (kj3Var = this.D0) != null) {
            ArrayList arrayList = kj3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (mi4Var.b((mi4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(mi4Var);
            qj3 qj3Var = this.Y;
            ArrayList arrayList2 = qj3Var.H;
            arrayList2.add(mi4Var);
            qj3Var.K = arrayList2.size() - 1;
            qj3Var.f();
            this.Y.r.getText().clear();
            s5(true, null, null, false, true);
        }
    }

    public final void A3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (!z || !this.d2) {
            this.a4 = z;
            u5(true);
            if (z) {
                jh5 jh5Var = this.q0;
                if (jh5Var != null) {
                    jh5Var.f(true);
                }
                jh5 jh5Var2 = this.r0;
                if (jh5Var2 != null) {
                    jh5Var2.f(true);
                }
            }
        }
    }

    public final void A4(View view) {
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        nx0 i4 = km8.i(getParentActivity(), false, 1, null);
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
        if (kha.m1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = sc6.M0(2131748428, null);
        } else {
            str = null;
        }
        if (kha.m1) {
            i3 = 2131746965;
        } else {
            i3 = 2131749070;
        }
        CharSequence[] charSequenceArr = {str, sc6.M0(i3, null)};
        r20 r20Var = new r20(this, (byte) 1);
        i4.M = charSequenceArr;
        i4.N = iArr;
        i4.L = r20Var;
        showDialog(i4);
    }

    public final void A5(TLRPC.User user, boolean z) {
        tl tlVar;
        kqb kqbVar;
        ri3 ri3Var = this.F0;
        tl tlVar2 = null;
        if (ri3Var != null && (tlVar = ri3Var.b0) != null && ri3Var.r0 != null) {
            Long i = cec.i(user);
            if (i != null) {
                tlVar.j(i.longValue(), z);
                tlVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    ce7.s1(ri3Var.f);
                    if (ce7.F2(user)) {
                        if (ri3Var.O0 == null) {
                            ri3Var.O0 = ri3Var.getContext().getResources().getDrawable(2131232315).mutate();
                            ri3Var.O0 = new ul(gl.M(18.0f), gl.M(18.0f), ri3Var.O0);
                        }
                        Drawable drawable = ri3Var.O0;
                        int i2 = pqb.qi;
                        dk3 dk3Var = ri3Var.f0;
                        if (dk3Var != null) {
                            kqbVar = dk3Var.getResourceProvider();
                        } else {
                            kqbVar = null;
                        }
                        nrb.x(ri3Var, drawable, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
                        tlVar.g(ri3Var.O0, z);
                        tlVar.m(false, z);
                    }
                }
                tlVar.g(null, z);
                tlVar.m(false, z);
            }
            tlVar.k(Integer.valueOf(ri3Var.f(pqb.qi)));
            ri3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = cec.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new fh3(this, (byte) 1));
                y3a.s(this.currentAccount);
            } else {
                if (user != null) {
                    ce7.s1(this.currentAccount);
                    if (ce7.F2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232315).mutate();
                            this.M3 = new ul(gl.M(18.0f), gl.M(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(pqb.qi);
                        this.D4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new fh3(this, (byte) 2));
                        y3a.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            tl tlVar3 = this.F3;
            int i4 = pqb.qi;
            tlVar3.k(Integer.valueOf(getThemedColor(i4)));
            ym ymVar = this.G3;
            if (ymVar != null) {
                ymVar.setColor(getThemedColor(i4));
            }
            wi3 wi3Var = this.N0;
            if (wi3Var != null && (wi3Var.getContentView() instanceof y3a)) {
                qoa titleTextView = this.actionBar.getTitleTextView();
                y3a y3aVar = (y3a) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    tl tlVar4 = this.F3;
                    if (rightDrawable == tlVar4) {
                        tlVar2 = tlVar4;
                    }
                }
                y3aVar.y(tlVar2, titleTextView);
            }
        }
    }

    public final void B2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && nq7.F0(parentActivity)) {
                if (z) {
                    showDialog(new nq7(parentActivity, !kye.a(), new mh3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    hd hdVar = ij.v(parentActivity, new zg3(this, (byte) 1)).a;
                    this.V1 = hdVar;
                    showDialog(hdVar);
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
            } else if ((i <= 28 || g11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (arrayList.isEmpty()) {
                if (this.B0) {
                    this.B0 = false;
                    d5();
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

    public final void B4(android.view.View r27, int r28, defpackage.k99 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.B4(android.view.View, int, k99):void");
    }

    public final void B5() {
        jh5 jh5Var;
        boolean k5 = getMessagesController().k5();
        if (this.R3 != k5) {
            t5();
            if (!this.R3 && k5 && (jh5Var = this.q0) != null) {
                jh5Var.w();
            }
            this.R3 = k5;
        }
        wq4 wq4Var = this.u0;
        if (wq4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            wq4Var.setImageResource(2131231201);
            this.u0.setContentDescription(sc6.M0(2131751311, null));
            return;
        }
        wq4Var.setImageResource(2131231112);
        this.u0.setContentDescription(sc6.M0(2131748016, null));
    }

    public final void C2(CharSequence charSequence) {
        int i;
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                fha fhaVar = new fha(getParentActivity(), getResourceProvider());
                this.I2 = fhaVar;
                fhaVar.setLayoutClickListener(new fh3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new gh3(this, (byte) 11));
                ki3 ki3Var = this.D1;
                fha fhaVar2 = this.I2;
                if (fhaVar2 == null) {
                    ki3Var.getClass();
                } else {
                    ki3Var.v2 = fhaVar2;
                    ki3Var.addView(fhaVar2, 0, que.e(-1, 48, 51));
                    ki3Var.V3 = false;
                    ki3Var.S();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I2.getLayoutParams();
                layoutParams.rightMargin = -this.D1.getPaddingRight();
                this.I2.setLayoutParams(layoutParams);
            }
            if (y3()) {
                this.I2.i(this.currentAccount, this.F2);
            } else {
                String str = this.G2;
                if (str != null) {
                    fha fhaVar3 = this.I2;
                    fhaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        fhaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        fha fhaVar4 = this.I2;
                        fhaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            fhaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            ki3 ki3Var2 = this.D1;
            if (y3()) {
                i = 2131754447;
            } else {
                i = 2131745182;
            }
            ki3Var2.setOverrideHint(sc6.M0(i, null));
            Q2();
            if (this.I2.getMode() != 0) {
                this.D1.n2(false, false);
            }
            y5();
        }
    }

    public final void C3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.C3(int):void");
    }

    public final boolean C4(View view, int i, float f, k99 k99Var) {
        sz9 sz9Var;
        long j;
        sz9 sz9Var2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof dl3) && k99Var.d(i) != 21) {
            if (!this.actionBar.z() && !gl.P1() && !this.n2 && (view instanceof xf3)) {
                xf3 xf3Var = (xf3) view;
                if (!getMessagesController().v2(xf3Var.getDialogId()) && !this.H3.c() && xf3Var.a0(f)) {
                    return b5(xf3Var);
                }
            }
            ui3 ui3Var = this.H3;
            if (ui3Var == null || !ui3Var.c()) {
                kj3 kj3Var = this.D0;
                boolean z = true;
                if (kj3Var != null && k99Var == (sz9Var2 = kj3Var.e0)) {
                    Object I = sz9Var2.I(i);
                    kj3 kj3Var2 = this.D0;
                    if (!kj3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = sc6.M0(2131752011, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                hdVar.U = sc6.a0("ClearSearchSingleChatAlertText", null, 2131752010, pp4.j(this.currentAccount, chat, false));
                            } else {
                                hdVar.U = sc6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                hdVar.U = sc6.a0("ClearSearchSingleChatAlertText", null, 2131752010, sc6.M0(2131745621, null));
                            } else {
                                hdVar.U = sc6.a0("ClearSearchSingleUserAlertText", null, 2131752008, uv2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            hdVar.U = sc6.a0("ClearSearchSingleUserAlertText", null, 2131752008, uv2.m(0, X1.first_name, X1.last_name));
                            E = fg3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(sc6.M0(2131752012, null), new l02(this, E, (byte) 1));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        showDialog(hdVar);
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            nrb.X(textView, pqb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    kj3Var = kj3Var2;
                }
                if (kj3Var != null && k99Var == (sz9Var = kj3Var.e0)) {
                    if (this.n2) {
                        B4(view, i, k99Var);
                        return false;
                    }
                    if ((view instanceof hx8) && !sz9Var.N(i)) {
                        j = ((hx8) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        g5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((pk3) k99Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || d3()) && G5(dialog.id)) {
                                if (this.T0 == 1 && d3() && this.o2 && getMessagesController().v2(dialog.id)) {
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
                                    k2c k2cVar = new k2c(bundle);
                                    k2cVar.M0 = this;
                                    presentFragment(k2cVar);
                                    return false;
                                }
                                z2(dialog.id, view);
                                x5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            A4(view);
                            return false;
                        } else if (!this.actionBar.z() || !G3(dialog)) {
                            g5(dialog.id, view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void C5(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        float i3 = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        ri3 ri3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i3;
        ri3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.L && !this.N) {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -q3()) + (-gl.M(81.0f))) - gl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                ri3 ri3Var2 = this.F0;
                ri3Var2.setClipTop((int) (gl.m - ri3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.O) / gl.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (!this.L && this.N) {
                this.F0.setTranslationY((-gl.M(81.0f)) - gl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            } else {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -q3()) + this.y3)) - gl.M(8.0f));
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
            aVar.getTitlesContainer().setPivotY(gl.m);
            this.actionBar.getTitlesContainer().setPivotX(gl.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-gl.M(30.0f));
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
    public final List D() {
        return Arrays.asList(new zl4(sc6.M0(2131751605, null)), new zl4(sc6.M0(2131752033, null), new ah3(this, (byte) 28)), new zl4(sc6.M0(2131751606, null), new ah3(this, (byte) 29)));
    }

    public final String D2() {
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
                    sb.append(sc6.M0(2131745621, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = fg3.k(i2, longValue);
                    } else {
                        r = fg3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return sc6.a0(null, null, 2131745159, sb.toString());
        }
        return sc6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final boolean D3() {
        if (this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2()) {
            return true;
        }
        return false;
    }

    public final void D4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (pdc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new o03((byte) 12));
        gv5 K = gv5.K(this, view);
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
                int i3 = pqb.i6;
                Drawable Y = pqb.Y(getThemedColor(i3), 0, 0);
                jrb M = nrb.M(i3);
                kqb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                nrb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = pdc.h(intValue).f();
                rb0 rb0Var = new rb0((kqb) null);
                rb0Var.q(f);
                pj3 pj3Var = new pj3(this, getParentActivity(), z);
                linearLayout.addView(pj3Var, que.t(34, 34, 16, 12, 0, 0, 0));
                de0 de0Var = new de0(getParentActivity());
                if (z) {
                    de0Var.setScaleX(0.833f);
                    de0Var.setScaleY(0.833f);
                }
                de0Var.setRoundRadius(gl.M(16.0f));
                de0Var.getImageReceiver().d = intValue;
                de0Var.g(f, rb0Var);
                pj3Var.addView(de0Var, que.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                nrb.X(textView, pqb.j5, getResourceProvider());
                textView.setText(cec.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, que.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new zd(this, intValue, K, (byte) 7));
                K.r(linearLayout, que.o(230, 48));
            }
        }
        ShapeDrawable b0 = pqb.b0(gl.M(24.0f), getThemedColor(pqb.d6));
        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
        K.E.set(-gl.M(4.0f), -gl.M(4.0f), -gl.M(4.0f), -gl.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -gl.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void D5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        s8b u3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            ui3 ui3Var = this.H3;
            if ((ui3Var == null || !ui3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.z() && !this.n2) {
                jeb jebVar = jeb.G2;
                int i2 = 0;
                if ((jebVar != null && jebVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
                    z = false;
                }
                if (!E3() && u3().H()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.a3 != 0) {
                    z3 = false;
                } else if (E3()) {
                    z3 = !u3().h.isEmpty();
                } else {
                    if (!z2 && (((arrayList = (u3 = u3()).g) != null && arrayList.size() > 0) || u3.I())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z2 = u3().H();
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
                    ri3 ri3Var = this.F0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ri3Var.p(z, z5);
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
                        ofFloat.addUpdateListener(new ce0(this, (byte) 4));
                        this.K.addListener(new ln2(this, (byte) 8));
                        this.K.setDuration(200L);
                        this.K.setInterpolator(t43.f);
                        this.K.start();
                    } else {
                        ri3 ri3Var2 = this.F0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        ri3Var2.setVisibility(i);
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
                            f3 = p3();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat2;
                        ofFloat2.addUpdateListener(new ij3(this, f5, z3, f3));
                        this.J.addListener(new aj3(this, z3, (byte) 2));
                        this.J.setDuration(200L);
                        this.J.setInterpolator(t43.f);
                        this.J.start();
                        return;
                    }
                    this.L = z3;
                    ri3 ri3Var3 = this.F0;
                    if ((z3 || this.M) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    ri3Var3.setVisibility(i3);
                    if (!z3) {
                        V4(0.0f);
                    } else {
                        this.A3 = -gl.M(81.0f);
                        V4(-p3());
                    }
                    while (true) {
                        ck3[] ck3VarArr = this.f0;
                        if (i2 >= ck3VarArr.length) {
                            break;
                        }
                        ck3 ck3Var = ck3VarArr[i2];
                        if (ck3Var != null) {
                            ck3Var.a.requestLayout();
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

    public final int E2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f) + gl.M(2.0f));
        }
        int i = (this.a3 > 0L ? 1 : (this.a3 == 0L ? 0 : -1));
        int i2 = this.m4;
        if (i != 0) {
            return gl.M(72.0f) + i2;
        }
        return i2 + this.o4;
    }

    public final boolean E3() {
        if (this.Y2 == 1) {
            return true;
        }
        return false;
    }

    public final void E4() {
        boolean z = true;
        try {
            ((j49) ((rb0) this.O1.h.getImageReceiver().n0).K).C(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            yo5 yo5Var = new yo5(0, true, true);
            this.h4 = yo5Var;
            yo5Var.I = true;
            yo5Var.a = this;
            yo5Var.b = new oj3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(pdc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = pdc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        s12 s12Var = this.h4.c;
        if (s12Var != null) {
            s12Var.I0();
        }
        yo5 yo5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        yo5Var2.n(z, new ah3(this, (byte) 5), new ch3(this, (byte) 0), 0);
    }

    public final void E5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            id7 w3 = w3();
            this.U3 = -1;
            boolean z3 = false;
            if (w3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(w3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            rj3 rj3Var = this.A0;
            if (z && rj3Var.getVisibility() == 0) {
                z3 = true;
            }
            rj3Var.m(z2, z3);
        }
    }

    public final boolean F2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (M0 != null && !fd2.l(M0)) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public final boolean F3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!cec.w(X1)) {
            return false;
        }
        ArrayList l = ce7.s1(this.currentAccount).h4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !ce7.s1(this.currentAccount).h4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void F4() {
        if (!this.R3) {
            jh5 jh5Var = this.r0;
            if (jh5Var != null) {
                if (jh5Var.W) {
                    return;
                }
                gl.C2(jh5Var);
            }
            SpannableStringBuilder O2 = gl.O2(sc6.N0("StoriesPremiumHint2").replace('\n', ' '), pqb.xj, 0, new lh3(this, (byte) 16), null);
            jh5 jh5Var2 = new jh5(getParentActivity(), 2);
            jh5Var2.r(8.0f);
            jh5Var2.d = 8000L;
            jh5Var2.j(true);
            jh5Var2.q(true);
            jh5Var2.h = gl.q.x - gl.M(148.0f);
            jh5Var2.u(O2);
            jh5Var2.o(1.0f, -40.0f);
            jh5Var2.i(getThemedColor(pqb.wj));
            this.r0 = jh5Var2;
            jh5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, que.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        jh5 jh5Var3 = this.q0;
        if (jh5Var3 != null) {
            jh5Var3.f(true);
        }
        wx n = ce7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new o56(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        jeb D = jeb.D(getParentActivity(), this.currentAccount);
        D.y = new li3(this);
        D.R(null);
    }

    public final void F5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.F5(int, boolean):void");
    }

    public final void G2() {
        int themedColor;
        ol8 ol8Var;
        gi3 gi3Var;
        sz9 sz9Var;
        frb frbVar;
        kj3 kj3Var = this.D0;
        if (kj3Var != null && (sz9Var = kj3Var.e0) != null && (frbVar = sz9Var.l0) != null) {
            int childCount = frbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = frbVar.getChildAt(i);
                if (childAt instanceof dh5) {
                    dh5 dh5Var = (dh5) childAt;
                    rb0 rb0Var = dh5Var.c;
                    boolean D = fg3.D(dh5Var.f);
                    int i2 = dh5Var.h;
                    if (D) {
                        TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(dh5Var.f));
                        dh5Var.e = X1;
                        rb0Var.q(X1);
                    } else {
                        rb0Var.p(ce7.s1(i2).M0(Long.valueOf(-dh5Var.f)));
                        dh5Var.e = null;
                    }
                    dh5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i3 >= ck3VarArr.length) {
                    break;
                }
                ck3 ck3Var = ck3VarArr[i3];
                if (ck3Var != null && (gi3Var = ck3Var.n) != null) {
                    gi3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.I(getThemedColor(pqb.G8), true);
            this.actionBar.J(getThemedColor(pqb.E8), false, true);
            this.actionBar.J(getThemedColor(pqb.F8), true, true);
            this.actionBar.K(getThemedColor(pqb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(pqb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            tl tlVar = this.F3;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(themedColor2));
            }
            ym ymVar = this.G3;
            if (ymVar != null) {
                ymVar.setColor(themedColor2);
            }
        }
        dl3 dl3Var = this.O1;
        if (dl3Var != null) {
            pqb.F1(dl3Var.getBackground(), pqb.w0(null, pqb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(pqb.v8));
        }
        ki3 ki3Var = this.D1;
        if (ki3Var != null) {
            ki3Var.updateColors();
        }
        rj3 rj3Var = this.A0;
        if (rj3Var != null) {
            jl0 jl0Var = rj3Var.G0;
            if (jl0Var != null) {
                jl0Var.updateColors();
            }
            jo0 jo0Var = rj3Var.A0;
            if (jo0Var != null) {
                jo0Var.e();
            }
            rj3Var.invalidate();
        }
        oi4 oi4Var = this.c0;
        if (oi4Var != null) {
            oi4Var.updateColors();
        }
        kj3 kj3Var2 = this.D0;
        if (kj3Var2 != null && (ol8Var = kj3Var2.s0) != null) {
            ol8Var.c();
        }
        llc llcVar = this.b0;
        if (llcVar != null) {
            llcVar.updateColors();
        }
        oy9 oy9Var = this.a0;
        if (oy9Var != null) {
            oy9Var.updateColors();
        }
        if (this.L0 != null) {
            int o = en2.o(getThemedColor(pqb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            sb sbVar = this.L0;
            if (z) {
                if (((ColorDrawable) sbVar.getForeground()).getColor() != o) {
                    ((ColorDrawable) this.L0.getForeground()).setColor(o);
                }
            } else {
                sbVar.setForeground(new ColorDrawable(o));
            }
        }
        wq4 wq4Var = this.u0;
        if (wq4Var != null) {
            wq4Var.updateColors();
        }
        wq4 wq4Var2 = this.v0;
        if (wq4Var2 != null) {
            wq4Var2.updateColors();
        }
        int i4 = pqb.d6;
        this.t4.a(getThemedColor(i4));
        gk3 gk3Var = this.L1;
        if (gk3Var != null) {
            gk3Var.updateColors();
        }
        fk3 fk3Var = this.M1;
        if (fk3Var != null) {
            fk3Var.setColor(pqb.w0(null, i4, false));
        }
        ii3 ii3Var = this.J1;
        if (ii3Var != null) {
            ii3Var.updateColors();
        }
        ii3 ii3Var2 = this.H1;
        if (ii3Var2 != null) {
            ii3Var2.updateColors();
        }
        w5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        ri3 ri3Var = this.F0;
        if (ri3Var != null) {
            ri3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(pqb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        qj3 qj3Var = this.Y;
        if (qj3Var != null) {
            qj3Var.updateColors();
        }
    }

    public final boolean G3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.f0[0].s;
            id7 id7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.z() || this.actionBar.A(null))) {
                id7[] id7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                id7Var = id7VarArr[c];
            }
            if (id7Var != null) {
                if (id7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean G4(ck3 ck3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (ck3Var != null && dialog != null) {
            if (!getMessagesController().p4.containsKey(Long.valueOf(dialog.id))) {
                if (J3(ck3Var)) {
                    return true;
                }
                id7 r3 = r3(ck3Var);
                if (r3 != null) {
                    int i = r3.g;
                    int i2 = ce7.s5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (fg3.B(j) && (a1 = ce7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
                        }
                        if (!r3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean G5(long j) {
        TLRPC.Chat M0;
        ki3 ki3Var;
        if ((this.U0 <= 1 && ((ki3Var = this.D1) == null || ki3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !fg3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || fd2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        ij.r0(this, sc6.M0(2131745030, null), sc6.M0(2131745022, null), null);
        return false;
    }

    public final void H2() {
        gl.e3(new ah3(this, (byte) 7), 300L);
    }

    public final boolean H3(int i) {
        char c;
        if (i == 0) {
            return D3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            ce7 messagesController = getMessagesController();
            id7[] id7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.u2(id7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(ck3 ck3Var) {
        if (ck3Var == null) {
            return false;
        }
        if (J3(ck3Var)) {
            return true;
        }
        id7 r3 = r3(ck3Var);
        if (r3 != null) {
            int i = r3.g;
            int i2 = ce7.s5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean I2(ck3 ck3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int p3 = p3();
            int q3 = q3();
            if (i != 0 && i != p3 && i != q3 && ck3Var.a.canScrollVertically(-1)) {
                if (q3 < i && i < p3) {
                    int M = gl.M(48.0f);
                    int i2 = i - q3;
                    int i3 = M / 2;
                    kp kpVar = ck3Var.b;
                    if (i2 < i3) {
                        kpVar.z(-i2);
                        return true;
                    }
                    kpVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / gl.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                kp kpVar2 = ck3Var.b;
                if (i4 < 0) {
                    kpVar2.z(-i);
                    return true;
                }
                kpVar2.z(q3 - i);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I3() {
        if (this.E2 == null && this.p2 == null) {
            return true;
        }
        return false;
    }

    public final void I4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat != null) {
            if (fd2.r0(chat)) {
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
        if (gl.P1()) {
            getNotificationCenter().k(ep7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean J2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 != 15 && i2 != 16 && this.j2 == null && this.u2) {
            if (fg3.y(j)) {
                long j2 = -j;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                if (fd2.T(M0) && !M0.megagroup) {
                    if (!this.s2) {
                        TLRPC.Chat M02 = ce7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((fd2.n(M02) || M02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = sc6.M0(2131745316, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M03;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        hdVar.U = sc6.M0(2131743736, null);
                    } else if (i3 == 2) {
                        hdVar.U = sc6.M0(2131746306, null);
                    } else {
                        hdVar.U = sc6.M0(2131752406, null);
                    }
                    alertDialog$Builder.g(sc6.M0(2131747550, null), null);
                    showDialog(hdVar);
                    return false;
                }
                return true;
            } else if (fg3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = sc6.M0(2131745316, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M04;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        hdVar2.U = sc6.M0(2131743735, null);
                    } else if (i4 != 0) {
                        hdVar2.U = sc6.M0(2131746895, null);
                    } else {
                        hdVar2.U = sc6.M0(2131748850, null);
                    }
                    alertDialog$Builder2.g(sc6.M0(2131747550, null), null);
                    showDialog(hdVar2);
                    return false;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public final boolean J3(ck3 ck3Var) {
        if (ck3Var != null && H3(ck3Var.s)) {
            return true;
        }
        return false;
    }

    public final void J4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.J4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void K2(boolean z) {
        to2 to2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        gk3 gk3Var = this.L1;
        if (gk3Var != null && (to2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            gk3Var.j(to2Var, z2, z);
            this.S1.setTitle(sc6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final void K3() {
        d21 d21Var = new d21(getParentActivity(), this.resourceProvider);
        d21Var.h(2131624009, new String[0]);
        d21Var.b.setText(sc6.M0(2131742434, null));
        w21.g(this, d21Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void K4(long j, boolean z, id7 id7Var, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        boolean K3;
        int i4 = 0;
        if (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int K0 = this.f0[0].c.K0();
        if (id7Var != null) {
            int i5 = id7Var.j.get(j, Integer.MIN_VALUE);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 <= i2 && z2) {
            T4(true, true);
            H2();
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
        if (id7Var != null) {
            LongSparseIntArray longSparseIntArray = id7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().F3(id7Var);
            }
            K3 = true;
        } else {
            K3 = getMessagesController().K3(j, z, null, -1L);
        }
        if (K3) {
            if (z3) {
                if (this.T0 != 10) {
                    A3(false);
                }
                Q4(true, false);
            } else {
                ArrayList n3 = n3(this.currentAccount, this.f0[0].s, this.Y2, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= n3.size()) {
                        break;
                    } else if (((TLRPC.Dialog) n3.get(i8)).id == j) {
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
                    ck3 ck3Var = this.f0[0];
                    di3 di3Var = ck3Var.c;
                    if (ck3Var.s == 0 && x3() && this.f0[0].w == 2) {
                        i4 = 1;
                    }
                    di3Var.g1(i4, (int) this.O);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    gl.e3(new ah3(this, (byte) 26), 200L);
                    return;
                }
            }
            T4(false, true);
        }
    }

    public final void L2(defpackage.ck3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.L2(ck3):void");
    }

    public final void L3(int i) {
        Object obj;
        tac G = this.D0.r0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e d0 = rr0.d0(i2, j);
            if (d0 == null) {
                d0 = ProfileActivity.P2(j);
            }
            presentFragment(d0);
        } else if (obj instanceof y57) {
            y57 y57Var = (y57) obj;
            Bundle bundle = new Bundle();
            int i3 = (y57.B0(y57Var.k) > 0L ? 1 : (y57.B0(y57Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = y57Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", y57.B0(message));
            } else {
                bundle.putLong("chat_id", -y57.B0(message));
            }
            bundle.putInt("message_id", y57Var.e1());
            cv1 cv1Var = new cv1(bundle);
            B3(cv1Var, y57Var);
            presentFragment(cv1Var);
        }
    }

    public final void L4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(pqb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        W2();
    }

    public final void M2() {
        getMessagesStorage().getClass();
    }

    public final void M3(int i) {
        Object obj;
        TLRPC.User user;
        nz9 nz9Var = this.D0.r0;
        if (i >= nz9Var.a0 && i < nz9Var.b0) {
            tac G = nz9Var.G(i);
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
            String M0 = sc6.M0(2131754165, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.a0(null, null, 2131754164, "\"" + cec.r(user) + "\"");
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.j(sc6.M0(2131746040, null), new w72(this, (TLRPC.User) obj, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void M4(boolean z) {
        ck3[] ck3VarArr = this.f0;
        if (ck3VarArr != null && !this.U1) {
            for (ck3 ck3Var : ck3VarArr) {
                if (ck3Var.getVisibility() == 0) {
                    if (z) {
                        bi3 bi3Var = ck3Var.y;
                        bi3Var.D();
                        bi3Var.A = true;
                    }
                    ck3Var.b(z);
                    L2(ck3Var);
                }
            }
        }
        rj3 rj3Var = this.A0;
        if (rj3Var != null && rj3Var.getVisibility() == 0) {
            this.A0.d();
        }
    }

    public final void N2() {
        if (this.f0 != null) {
            int E2 = E2();
            int i = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i < ck3VarArr.length) {
                    ck3 ck3Var = ck3VarArr[i];
                    if (ck3Var != null) {
                        zj3 zj3Var = ck3Var.a;
                        zj3Var.setPadding(0, zj3Var.g3, 0, E2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void N3(ck3 ck3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof m65) {
            return;
        }
        boolean z = view instanceof xf3;
        if (z) {
            xf3 xf3Var = (xf3) view;
            if (xf3Var.o2) {
                h5(xf3Var.getDialogId(), view);
                return;
            }
        }
        if (d3()) {
            C4(view, i, 0.0f, ck3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof hnb)) {
            ck3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = ks2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            vd5 vd5Var = new vd5(l);
            vd5Var.Z = new ei3(this);
            presentFragment(vd5Var);
            return;
        }
        if ((view instanceof dl3) && ((i2 = ck3Var.s) == 7 || i2 == 8)) {
            nk3 nk3Var = (nk3) ck3Var.d.N.get(0);
            if (nk3Var != null && nk3Var.a == 17) {
                tL_chatlists_chatlistUpdates = nk3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                id7 id7Var = getMessagesController().N[ck3Var.s - 7];
                if (id7Var != null) {
                    int i5 = id7Var.a;
                    ?? oy0Var = new oy0(this, false);
                    oy0Var.T1 = -1;
                    oy0Var.X1 = "";
                    oy0Var.Y1 = new ArrayList();
                    oy0Var.a2 = "";
                    oy0Var.c2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    oy0Var.d2 = arrayList;
                    oy0Var.u2 = -1;
                    oy0Var.x2 = -5;
                    oy0Var.T1 = i5;
                    oy0Var.V1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    oy0Var.b2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().G0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((id7) arrayList2.get(i4)).a == i5) {
                                oy0Var.X1 = ((id7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    oy0Var.b1();
                    showDialog(oy0Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.z() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((xf3) view).Z1;
            gl.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        B4(view, i, ck3Var.d);
    }

    public final void N4(ck3 ck3Var) {
        int i;
        pl4 pl4Var;
        if (ck3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ck3Var.d.w;
        if (ck3Var.s == 0 && x3() && ck3Var.a.getChildCount() == 0 && ck3Var.w == 2) {
            ((a66) ck3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        ck3Var.d.getClass();
        ck3Var.d.Q();
        int b = ck3Var.d.b();
        if (b == 1 && i2 == 1 && ck3Var.d.d(0) == 5) {
            ck3Var.b(true);
        } else {
            ck3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                ck3Var.E.b(i2);
            }
        }
        try {
            zj3 zj3Var = ck3Var.a;
            if (this.Y2 == 0 && this.a3 == 0) {
                pl4Var = ck3Var.x;
            } else {
                pl4Var = null;
            }
            zj3Var.setEmptyView(pl4Var);
        } catch (Exception e) {
            yc4.g(e, true);
        }
        L2(ck3Var);
    }

    public final void O2() {
        ga2 ga2Var = this.A1;
        if (ga2Var != null) {
            ga2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f));
        }
    }

    public final void O3() {
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).w()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(qg7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.q(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (ce7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(ks2.l("destroyAfterSelect", true)));
        }
    }

    public final void O4() {
        boolean z;
        float f = 0.0f;
        if (this.O != 0.0f && !(z = this.L)) {
            if (z) {
                f = -q3();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
            animatorSet.setInterpolator(t43.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void P2() {
        int i;
        ck3 ck3Var;
        boolean z = true;
        float o3 = o3(true);
        rj3 rj3Var = this.A0;
        if (rj3Var != null) {
            if (rj3Var.getAlpha() == o3) {
                z = false;
            }
            float S1 = gl.S1(0.98f, 1.0f, o3);
            this.A0.setAlpha(o3);
            this.A0.setScaleX(S1);
            this.A0.setScaleY(S1);
            rj3 rj3Var2 = this.A0;
            if (o3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            rj3Var2.setVisibility(i);
            if (z && (ck3Var = this.f0[0]) != null) {
                ck3Var.a.requestLayout();
            }
        }
        n5();
    }

    public final void P3() {
        ce7.s1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    public final void P4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.P4(int):void");
    }

    public final void Q2() {
        int i;
        int i2;
        float f = this.n.e;
        float S1 = gl.S1(0.2f, 1.0f, f);
        mi3 mi3Var = this.E1;
        int i3 = 8;
        if (mi3Var != null) {
            mi3Var.setScaleX(S1);
            this.E1.setScaleY(S1);
            this.E1.setAlpha(f);
            mi3 mi3Var2 = this.E1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            mi3Var2.setVisibility(i2);
        }
        ga2 ga2Var = this.A1;
        if (ga2Var != null) {
            ga2Var.setAlpha(f);
            ga2 ga2Var2 = this.A1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            ga2Var2.setVisibility(i);
            this.A1.getFadeView().setAlpha(f);
            View fadeView = this.A1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Q3(hd[] hdVarArr) {
        pp2.e(hdVarArr, this, this.currentAccount, this.b3);
    }

    public final void Q4(boolean z, boolean z2) {
        int i;
        int i2;
        ui3 ui3Var = this.H3;
        if (ui3Var != null && ui3Var.c()) {
            return;
        }
        if (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.L && !z2 && !this.F0.g()) {
            i2 = -gl.M(81.0f);
        } else {
            i2 = 0;
        }
        ck3[] ck3VarArr = this.f0;
        if (z) {
            lx6 lx6Var = ck3VarArr[0].r;
            lx6Var.b = 1;
            lx6Var.k(i, i2, false, false);
            O4();
            return;
        }
        ck3VarArr[0].c.g1(i, i2);
        O4();
    }

    public final void R2() {
        if (this.actionBar == null) {
            return;
        }
        wq4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e)));
    }

    public final void R3(hd hdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            jt jtVar = new jt(this, j, (byte) 14);
            Pattern pattern = ij.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = pdc.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    nrb.X(textView, pqb.j5, null);
                    textView.setTextSize(1, 16.0f);
                    if (sc6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    rb0 rb0Var = new rb0((kqb) null);
                    rb0Var.s(gl.M(12.0f));
                    de0 de0Var = new de0(parentActivity);
                    de0Var.setRoundRadius(gl.M(20.0f));
                    if (sc6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(de0Var, que.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    me4.w(textView2, pqb.E8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (sc6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(sc6.M0(2131748991, null));
                    boolean z = sc6.a0;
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
                    frameLayout.addView(textView2, que.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (sc6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, que.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (cec.B(user)) {
                            rb0Var.p = 0.8f;
                            rb0Var.f(12);
                            de0Var.n(null, null, rb0Var, user);
                        } else if (user.id == e2) {
                            rb0Var.p = 0.8f;
                            rb0Var.f(1);
                            de0Var.n(null, null, rb0Var, user);
                        } else {
                            rb0Var.p = 1.0f;
                            rb0Var.q(user);
                            de0Var.g(user, rb0Var);
                        }
                    } else {
                        rb0Var.p(chat);
                        de0Var.g(chat, rb0Var);
                    }
                    textView.setText(gl.T2(str));
                    alertDialog$Builder.j(sc6.M0(2131749011, null), new m0(jtVar, (byte) 10));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        ij.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(ep7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void R4(String str, boolean z) {
        j5(true, false, true, false);
        cz9 cz9Var = this.Z;
        if (cz9Var != null) {
            cz9Var.b(true);
        }
        qj3 qj3Var = this.Y;
        if (qj3Var != null) {
            qj3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void S2() {
        float f;
        if (this.j0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wq4.d(this.h0, mqb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void S3(float f, ValueAnimator valueAnimator) {
        this.f0[0].setTranslationY((1.0f - this.w3) * f);
        this.w3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        Z2();
        R2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void S4(float f) {
        ck3[] ck3VarArr;
        this.d0 = f;
        for (ck3 ck3Var : this.f0) {
            zj3 zj3Var = ck3Var.a;
            for (int i = 0; i < zj3Var.getChildCount(); i++) {
                View childAt = zj3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= ck3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void T2() {
        float f;
        if (kha.r.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        wq4.d(this.g0, mqb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void T3() {
        if (this.f0 == null) {
            return;
        }
        if (!this.U1 && !this.isPaused) {
            this.S3 = false;
            getMessagesController().h5(null);
            M4(false);
            return;
        }
        this.S3 = true;
    }

    public final void T4(boolean z, boolean z2) {
        if (this.f0 != null && this.U1 != z) {
            if (z) {
                this.T1 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
            } else {
                this.T1 = null;
            }
            this.U1 = z;
            ck3 ck3Var = this.f0[0];
            ck3Var.d.H = z;
            if (!z && z2) {
                boolean e0 = ck3Var.a.e0();
                ck3[] ck3VarArr = this.f0;
                if (e0) {
                    ck3VarArr[0].a.post(new ah3(this, (byte) 0));
                } else {
                    ck3VarArr[0].d.f();
                }
            }
        }
    }

    public final void U2() {
        float f;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wq4.d(this.k0, mqb.C(f, this.f.e, 1.0f - s3(), 1.0f - this.c.e));
        ri3 ri3Var = this.F0;
        if (ri3Var != null) {
            ri3Var.invalidate();
        }
    }

    public final void U3(int i, gv5 gv5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            gv5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            xj3 xj3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence2 = this.H2;
            ki3 ki3Var = this.D1;
            if (ki3Var != null) {
                charSequence = ki3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            dk3 dk3Var = new dk3(this.arguments);
            dk3Var.E2 = xj3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    dk3Var.F2 = null;
                } else {
                    dk3Var.F2 = arrayList;
                    dk3Var.G2 = null;
                    dk3Var.O2 = false;
                    if (dk3Var.D1 != null) {
                        dk3Var.C2(charSequence);
                    } else {
                        dk3Var.b4 = charSequence;
                    }
                }
            } else if (str != null) {
                dk3Var.X4(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    dk3Var.H2 = null;
                } else {
                    dk3Var.H2 = charSequence2;
                    dk3Var.G2 = null;
                    dk3Var.F2 = null;
                    if (dk3Var.D1 != null) {
                        dk3Var.C2(charSequence);
                    } else {
                        dk3Var.b4 = charSequence;
                    }
                }
            }
            launchActivity.u0(dk3Var, false, true);
        }
    }

    public final void U4(boolean z) {
        ck3 ck3Var;
        if (kha.o() > 1 && l96.e(32768)) {
            ck3[] ck3VarArr = this.f0;
            if (z) {
                if (ck3VarArr != null && (ck3Var = ck3VarArr[0]) != null) {
                    ck3Var.setLayerType(2, null);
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
            if (ck3VarArr != null) {
                int i = 0;
                while (true) {
                    ck3[] ck3VarArr2 = this.f0;
                    if (i >= ck3VarArr2.length) {
                        break;
                    }
                    ck3 ck3Var2 = ck3VarArr2[i];
                    if (ck3Var2 != null) {
                        ck3Var2.setLayerType(0, null);
                        ck3Var2.setClipChildren(true);
                        ck3Var2.setClipToPadding(true);
                        ck3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            ri3 ri3Var = this.F0;
            if (ri3Var != null) {
                ri3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    @Override
    public final boolean V(MotionEvent motionEvent, boolean z) {
        ui3 ui3Var;
        sb sbVar;
        rj3 rj3Var;
        boolean z2;
        boolean z3;
        if (!this.s3 && (((ui3Var = this.H3) == null || !ui3Var.c()) && (((sbVar = this.L0) == null || sbVar.getVisibility() != 0) && ((rj3Var = this.A0) == null || !rj3Var.n)))) {
            if (motionEvent.getY() < this.actionBar.getMeasuredHeight() || (this.X && getMessagesController().E3())) {
                return true;
            }
            rj3 rj3Var2 = this.A0;
            if (rj3Var2 != null && rj3Var2.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getFirstTabId()) {
                z2 = false;
            } else {
                z2 = true;
            }
            rj3 rj3Var3 = this.A0;
            if (rj3Var3 != null && rj3Var3.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getLastTabId()) {
                z3 = false;
            } else {
                z3 = true;
            }
            kha.m(this.currentAccount);
            if (z) {
                if (z3 && !z2) {
                    return true;
                }
            } else {
                return z2;
            }
        }
        return false;
    }

    public final void V2() {
        wq4.d(this.m0, mqb.C(this.b.e, 1.0f - s3(), 1.0f - this.c.e, this.d.e));
    }

    public final void V3() {
        ce7.s1(this.currentAccount).j0(null);
    }

    public final void V4(float f) {
        ck3[] ck3VarArr = this.f0;
        int i = 0;
        if (ck3VarArr != null) {
            int paddingTop = ck3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                ck3[] ck3VarArr2 = this.f0;
                if (i2 >= ck3VarArr2.length) {
                    break;
                }
                ck3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.O) {
            this.O = f;
            w21 w21Var = this.q3;
            if (w21Var != null) {
                w21Var.l();
            }
            if (this.G3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
                ym ymVar = this.G3;
                float f2 = (int) f;
                float f3 = ymVar.f;
                ymVar.h = f2;
                ymVar.setTranslationY(f3 + f2);
                this.G3.setAlpha(bwe.a(currentActionBarHeight, 0.0f, 1.0f));
                ym ymVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                ymVar2.setVisibility(i);
            }
            Z2();
            this.fragmentView.invalidate();
        }
    }

    public final void W2() {
        boolean z;
        sb sbVar;
        if (!this.l2 && ((sbVar = this.L0) == null || sbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        jj3 jj3Var = this.K3;
        if (jj3Var != null) {
            ((kk6) jj3Var.b).F.a(z, true);
        }
    }

    public final void W3() {
        if (this.h4.g()) {
            ce7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
            p5();
        }
    }

    public final void W4(float f) {
        this.z1 = f;
        w5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (kha.o() != 0) {
            l96.e(32768);
        }
        n5();
    }

    public final void X2() {
        R2();
        wq4.d(this.l0, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e));
        S2();
        V2();
        T2();
        U2();
    }

    public final void X3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        HashSet hashSet2;
        if (i == 102) {
            getMessagesController().j0 = true;
            if (z) {
                hashSet2 = hashSet;
            } else {
                hashSet2 = null;
            }
            J4(arrayList, i, false, false, hashSet2);
            ce7 messagesController = getMessagesController();
            messagesController.j0 = false;
            messagesController.getNotificationCenter().k(ep7.r, Boolean.TRUE);
            getMessagesController().H(this.Y2);
            int i2 = this.Y2;
            if (i2 != 0 && n3(this.currentAccount, this.f0[0].s, i2, false).size() == 0) {
                this.f0[0].a.setEmptyView(null);
                this.f0[0].x.setVisibility(4);
                finishFragment();
                return;
            }
            return;
        }
        J4(arrayList, i, false, false, null);
    }

    public final void X4(CharSequence charSequence, String str) {
        if (str != null && !str.isEmpty()) {
            this.G2 = str;
            this.H2 = null;
            this.F2 = null;
            if (this.D1 != null) {
                C2(charSequence);
                return;
            } else {
                this.b4 = charSequence;
                return;
            }
        }
        this.G2 = null;
        this.H2 = null;
    }

    public final void Y2() {
        int i;
        if (s3() > 0.5f) {
            i = 2131745426;
        } else {
            i = 2131745533;
        }
        String M0 = sc6.M0(i, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Y3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        z3(false);
        if (i == 103 && fd2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || fd2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i5 = this.Y2) != 0 && n3(this.currentAccount, this.f0[0].s, i5, false).size() == 1) {
            this.f0[0].x.setVisibility(4);
        }
        int i6 = -1;
        if (i == 102) {
            T4(true, true);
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
            H2();
            i2 = i4;
        } else {
            i2 = -1;
        }
        UndoView v3 = v3();
        if (v3 != null) {
            if (i == 103) {
                i3 = 0;
            } else if (z2) {
                i3 = 1;
            } else {
                i3 = 95;
            }
            v3.j(i3, j, new Runnable() {
                @Override
                public final void run() {
                    dk3.this.I4(i, j, chat2, z, z2);
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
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
            T4(false, true);
        }
    }

    public final void Y4(float f) {
        if (kha.o() <= 0) {
            boolean z = g11.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (kha.o() > 1 && l96.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-gl.M(40.0f));
                ri3 ri3Var = this.F0;
                if (ri3Var != null) {
                    ri3Var.setTranslationX(f2);
                }
                qj3 qj3Var = this.Y;
                if (qj3Var != null) {
                    qj3Var.setTranslationX(f2);
                }
                ui3 ui3Var = this.H3;
                if (ui3Var != null && ui3Var.getFragmentView() != null && !this.E) {
                    this.H3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.d4;
            float f4 = (-gl.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            ri3 ri3Var2 = this.F0;
            if (ri3Var2 != null) {
                ri3Var2.setScaleX(f5);
                this.F0.setScaleY(f5);
                this.F0.setTranslationX(f4);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            qj3 qj3Var2 = this.Y;
            if (qj3Var2 != null) {
                qj3Var2.setTranslationX(f4);
                this.Y.setScaleX(f5);
                this.Y.setScaleY(f5);
            }
            ui3 ui3Var2 = this.H3;
            if (ui3Var2 != null && ui3Var2.getFragmentView() != null) {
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

    public final void Z2() {
        float f;
        int i;
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - bwe.a(((-this.O) - q3()) / gl.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.w3, this.h.e);
        float f2 = this.b.e;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - s3()) * a);
        this.Y.setAlpha(max2);
        qj3 qj3Var = this.Y;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        qj3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void Z3() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", pdc.h(this.currentAccount).e());
        presentFragment(new cv1(bundle));
    }

    public final void Z4(ck3 ck3Var, float f) {
        int i;
        if (this.U != f) {
            this.U = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            ck3Var.a.setViewsOffset(f);
            zj3 zj3Var = ck3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            zj3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > gl.M(90.0f) && !this.V) {
                ri3 ri3Var = this.F0;
                ValueAnimator valueAnimator = ri3Var.I0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    ri3Var.i(ri3Var.q0, true);
                    this.V = true;
                    getOrCreateStoryViewer().t(new lh3(this, (byte) 0));
                }
            }
        }
    }

    public final void a3() {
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
            float S1 = gl.S1(0.98f, 1.0f, f2);
            this.a0.setScaleX(S1);
            this.a0.setScaleY(S1);
            this.a0.setAlpha(f2);
            oy9 oy9Var = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            oy9Var.setVisibility(i2);
        }
        llc llcVar = this.b0;
        fm0 fm0Var = this.s;
        if (llcVar != null) {
            float f3 = 1.0f - fm0Var.e;
            llcVar.setAlpha(f3);
            llc llcVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            llcVar2.setVisibility(i);
        }
        oi4 oi4Var = this.c0;
        if (oi4Var != null) {
            float f4 = fm0Var.e;
            oi4Var.setAlpha(f4);
            oi4 oi4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            oi4Var2.setVisibility(i3);
        }
    }

    public final void a4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        ot6 d0 = ot6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new y87(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void a5() {
        getContactsController().B();
        yr yrVar = new yr(getParentActivity(), this.currentAccount, getResourceProvider(), new fe3(this, r1, (byte) 2), new ih3(r1, (byte) 0));
        nx0 i = km8.i(getParentActivity(), false, 1, getResourceProvider());
        i.O = yrVar;
        i.U0 = (byte) 49;
        i.show();
        nx0[] nx0VarArr = {i};
        i.L(pqb.h5);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.Zk));
        hashSet.add(Integer.valueOf(pqb.Yk));
        hashSet.add(Integer.valueOf(pqb.dl));
        hashSet.add(Integer.valueOf(pqb.cl));
        hashSet.add(Integer.valueOf(pqb.bl));
        hashSet.add(Integer.valueOf(pqb.al));
        hashSet.add(Integer.valueOf(pqb.Ti));
        hashSet.add(Integer.valueOf(pqb.g8));
        hashSet.add(Integer.valueOf(pqb.Ne));
        hashSet.add(Integer.valueOf(pqb.Jj));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.Me));
        hashSet.add(Integer.valueOf(pqb.Le));
        hashSet.add(Integer.valueOf(pqb.Ke));
        hashSet.add(Integer.valueOf(pqb.Je));
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.wj));
        hashSet.add(Integer.valueOf(pqb.xj));
        hashSet.add(Integer.valueOf(pqb.T8));
        hashSet.add(Integer.valueOf(pqb.f9));
        hashSet.add(Integer.valueOf(pqb.W8));
        hashSet.add(Integer.valueOf(pqb.V8));
        hashSet.add(Integer.valueOf(pqb.U8));
        hashSet.add(Integer.valueOf(pqb.S9));
        hashSet.add(Integer.valueOf(pqb.R9));
        hashSet.add(Integer.valueOf(pqb.g9));
        hashSet.add(Integer.valueOf(pqb.m9));
        hashSet.add(Integer.valueOf(pqb.Zl));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.e9));
        hashSet.add(Integer.valueOf(pqb.d9));
        hashSet.add(Integer.valueOf(pqb.c9));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.M7));
        hashSet.add(Integer.valueOf(pqb.N7));
        hashSet.add(Integer.valueOf(pqb.h9));
        hashSet.add(Integer.valueOf(pqb.n9));
        hashSet.add(Integer.valueOf(pqb.l9));
        hashSet.add(Integer.valueOf(pqb.Y8));
        hashSet.add(Integer.valueOf(pqb.o9));
        hashSet.add(Integer.valueOf(pqb.j9));
        hashSet.add(Integer.valueOf(pqb.k9));
        hashSet.add(Integer.valueOf(pqb.L7));
        hashSet.add(Integer.valueOf(pqb.b8));
        hashSet.add(Integer.valueOf(pqb.a8));
        hashSet.add(Integer.valueOf(pqb.Z7));
        hashSet.add(Integer.valueOf(pqb.Y7));
        hashSet.add(Integer.valueOf(pqb.X7));
        hashSet.add(Integer.valueOf(pqb.W7));
        hashSet.add(Integer.valueOf(pqb.V7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.K7));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.p6));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.k7));
        hashSet.add(Integer.valueOf(pqb.qk));
        hashSet.add(Integer.valueOf(pqb.Z5));
        hashSet.add(Integer.valueOf(pqb.B9));
        hashSet.add(Integer.valueOf(pqb.z9));
        hashSet.add(Integer.valueOf(pqb.A9));
        hashSet.add(Integer.valueOf(pqb.y9));
        hashSet.add(Integer.valueOf(pqb.x9));
        hashSet.add(Integer.valueOf(pqb.w9));
        hashSet.add(Integer.valueOf(pqb.v9));
        hashSet.add(Integer.valueOf(pqb.u9));
        hashSet.add(Integer.valueOf(pqb.t9));
        hashSet.add(Integer.valueOf(pqb.s9));
        hashSet.add(Integer.valueOf(pqb.r9));
        hashSet.add(Integer.valueOf(pqb.q9));
        hashSet.add(Integer.valueOf(pqb.p9));
        hashSet.add(Integer.valueOf(pqb.i9));
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.b9));
        hashSet.add(Integer.valueOf(pqb.a9));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.U9));
        hashSet.add(Integer.valueOf(pqb.T9));
        hashSet.add(Integer.valueOf(pqb.yi));
        hashSet.add(Integer.valueOf(pqb.I5));
        hashSet.add(Integer.valueOf(pqb.E8));
        hashSet.add(Integer.valueOf(pqb.G8));
    }

    public final void b3(boolean z) {
        int i;
        int i2;
        if (this.D0 != null && this.actionBar != null) {
            int i3 = gl.n;
            int measuredHeight = this.actionBar.getMeasuredHeight() + gl.M(this.a);
            if (this.b0 != null) {
                i = gl.M(50.0f);
            } else {
                i = 0;
            }
            int i4 = measuredHeight + i;
            gk3 gk3Var = this.L1;
            if (gk3Var != null) {
                i2 = (int) gk3Var.c(gl.M(7.0f));
            } else {
                i2 = 0;
            }
            int i5 = i4 + i2;
            kj3 kj3Var = this.D0;
            SparseArray sparseArray = kj3Var.h;
            kj3Var.X0 = i5;
            kj3Var.Y0 = i3;
            ry9 ry9Var = kj3Var.b0;
            if (z) {
                ry9Var.t1(0, i5, 0, i3);
            } else {
                ry9Var.setPadding(0, i5, 0, i3);
            }
            kj3Var.P0.j(kj3Var.X0, kj3Var.Y0, z);
            mz9 mz9Var = kj3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mz9Var.getLayoutParams();
            int i6 = marginLayoutParams.topMargin;
            int i7 = kj3Var.X0;
            if (i6 != i7 || marginLayoutParams.bottomMargin != kj3Var.Y0) {
                marginLayoutParams.topMargin = i7;
                marginLayoutParams.bottomMargin = kj3Var.Y0;
                mz9Var.requestLayout();
            }
            zz9.R(kj3Var.i0, kj3Var.l0, kj3Var.X0, kj3Var.Y0, z);
            zz9.R(kj3Var.n0, kj3Var.q0, kj3Var.X0, kj3Var.Y0, z);
            zz9.R(kj3Var.u0, kj3Var.x0, kj3Var.X0, kj3Var.Y0, z);
            ol8 ol8Var = kj3Var.s0;
            int i8 = kj3Var.X0;
            int i9 = kj3Var.Y0;
            ol8Var.setClipToPadding(false);
            hcc hccVar = ol8Var.c;
            ol8Var.K = z;
            ol8Var.setPadding(0, i8, 0, i9);
            if (z) {
                hccVar.t1(0, i8, 0, i9);
            } else {
                hccVar.setPadding(0, i8, 0, i9);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) hccVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i8;
            marginLayoutParams2.bottomMargin = -i9;
            ol8Var.K = false;
            ky9 ky9Var = kj3Var.J0;
            if (ky9Var != null) {
                ky9Var.b(kj3Var.X0, kj3Var.Y0, z);
            }
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) sparseArray.valueAt(i10);
                if (view instanceof vh4) {
                    ((vh4) view).j(kj3Var.X0, kj3Var.Y0, z);
                }
            }
            for (int i11 = 0; i11 < kj3Var.getChildCount(); i11++) {
                if (kj3Var.getChildAt(i11) instanceof vh4) {
                    ((vh4) kj3Var.getChildAt(i11)).j(kj3Var.X0, kj3Var.Y0, z);
                }
            }
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ce7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new fn0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean b5(defpackage.xf3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.b5(xf3):boolean");
    }

    public final void c3() {
        if (this.L1 != null) {
            float S1 = gl.S1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(S1);
            this.L1.setScaleY(S1);
            this.L1.setVisibility(0);
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            b0d.a(getParentActivity(), new ft(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
        }
    }

    public final void c5(boolean z) {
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
        this.V3.addListener(new aj3(this, z, (byte) 1));
        this.V3.start();
    }

    @Override
    public final boolean canBeginSlide() {
        rj3 rj3Var;
        if (!this.H3.c()) {
            if (this.T0 == 3 && (rj3Var = this.A0) != null && rj3Var.getVisibility() == 0 && this.A0.L > 0) {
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
            kj3 kj3Var = this.D0;
            if (kj3Var != null) {
                kj3Var.T();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final a createActionBar(Context context) {
        x10 x10Var = new x10(this, context, this.resourceProvider, (byte) 2);
        x10Var.setAllowOverlayTitle(true);
        x10Var.H0 = true;
        if (x10Var.G0 == null) {
            b6 b6Var = new b6(x10Var.getContext(), (byte) 0);
            x10Var.G0 = b6Var;
            x10Var.addView(b6Var);
        }
        nrb.l(x10Var, 3, pqb.t8, getResourceProvider());
        nrb.a(x10Var, pqb.z8, getResourceProvider(), true);
        nrb.l(x10Var, 1, pqb.v8, getResourceProvider());
        nrb.b(x10Var, pqb.y8, getResourceProvider(), true);
        if (x10Var.z1 == null) {
            c6 c6Var = new c6(x10Var, x10Var.getContext(), x10Var.K0, x10Var.P0);
            x10Var.z1 = c6Var;
            c6Var.setClipChildren(false);
            x10Var.addView(x10Var.z1);
        }
        x10Var.getAdditionalSubTitleOverlayContainer().setTranslationX(gl.M(4.0f));
        x10Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-gl.M(3.0f));
        if (!this.inPreviewMode && (!gl.P1() || this.Y2 == 0 || E3())) {
            return x10Var;
        }
        x10Var.setOccupyStatusBar(false);
        return x10Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.createView(android.content.Context):android.view.View");
    }

    public boolean d3() {
        if (this.T0 == 10) {
            return true;
        }
        return false;
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        xw0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void d5() {
        if (!this.B0 && getMessagesController().L0 && getMessagesController().n3 && this.A0 != null && getMessagesController().T0().isEmpty() && !this.isPaused && getUserConfig().Q && !this.inPreviewMode) {
            SharedPreferences e1 = ce7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                gl.e3(new ah3(this, (byte) 2), 1000L);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r25, int r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof xw0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        if (gl.P1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.o(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                kj3 kj3Var = this.D0;
                if (kj3Var != null) {
                    kj3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
                return;
            }
            return;
        }
        this.X1 = true;
    }

    public final void e4(float f, ValueAnimator valueAnimator) {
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
        Z2();
        R2();
    }

    public final void e5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.e5():void");
    }

    public final void f3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.o0) {
            aVar.o(true);
            this.s3 = false;
            r5(true, true);
        }
    }

    public final void f4() {
        presentFragment(new PrivacySettingsActivity());
        gl.g3(this.parentLayout, "newChatsRow");
    }

    public final void f5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = sc6.M0(2131749065, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(sc6.M0(2131749066, null));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    alertDialog$Builder.j(sc6.M0(2131749296, null), new gh3(this, (byte) 5));
                    showDialog(hdVar, new ch3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        gv5 gv5Var = this.M0;
        if (gv5Var != null) {
            gv5Var.v();
        }
    }

    public final void g3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        r6 q = this.actionBar.q(str);
        boolean z = this.X;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new gd0(true));
            nrb.s(this.i1, pqb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = pqb.z8;
            nrb.R(imageView2, pqb.f0(getThemedColor(i), 1, -1), null, nrb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new fh3(this, (byte) 5));
            q.addView(this.i1, que.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(q.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(gl.o());
        this.j1.setTextColor(getThemedColor(pqb.y8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        q.addView(numberTextView2, que.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new e02((byte) 5));
        this.m1 = q.g(100, 2131232301, gl.M(48.0f));
        this.n1 = q.g(104, 2131232264, gl.M(48.0f));
        this.o1 = q.g(107, 2131232059, gl.M(48.0f));
        this.l1 = q.h(102, 2131232116, gl.M(48.0f), sc6.M0(2131751555, null));
        r7 h = q.h(0, 2131231250, gl.M(48.0f), sc6.M0(2131754834, null));
        q.addView(new View(getParentActivity()), que.o(5, -1));
        this.s1 = h.e(105, 2131232059, sc6.M0(2131754157, null));
        this.p1 = h.e(108, 2131232301, sc6.M0(2131751410, null));
        this.q1 = h.e(109, 2131232054, sc6.M0(2131750769, null));
        this.r1 = h.e(110, 2131232337, sc6.M0(2131750667, null));
        this.u1 = h.e(101, 2131232223, sc6.M0(2131748427, null));
        this.t1 = h.e(103, 2131232100, sc6.M0(2131752046, null));
        this.v1 = h.e(106, 2131232075, sc6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new kh3(this, (byte) 1));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        o5(false);
    }

    public final void g4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void g5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.g5(long, android.view.View):void");
    }

    @Override
    public final ql5 getBackButtonState() {
        if (!E3() && !this.H3.f) {
            return ql5.b;
        }
        return ql5.a;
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
        ofFloat2.addUpdateListener(new dh3(this, (byte) 1));
        this.g4.setInterpolator(t43.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        int i;
        kj3 kj3Var = this.D0;
        if ((kj3Var != null && kj3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.p2 != null) {
            i = 2;
        } else if (!this.n2) {
            i = 1;
        } else {
            i = 0;
        }
        kj3 kj3Var2 = new kj3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new jj3(this, (byte) 0));
        this.D0 = kj3Var2;
        this.glassEngine.c(kj3Var2);
        ((wj3) this.fragmentView).addView(this.D0, this.C0);
        kj3 kj3Var3 = this.D0;
        kj3Var3.e0.V = new mj3(this);
        kj3Var3.l0.setOnItemClickListener(new gh3(this, (byte) 0));
        this.D0.q0.setOnItemClickListener(new gh3(this, (byte) 1));
        this.D0.x0.setOnItemClickListener(new hh3(this, (byte) 0));
        this.D0.q0.setOnItemLongClickListener(new gh3(this, (byte) 2));
        this.D0.b0.setOnItemClickListener(new gh3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new ei3(this));
        this.D0.setFilteredSearchViewDelegate(new gh3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.v4);
    }

    public final void h4() {
        PasskeysActivity.d0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void h5(long j, View view) {
        String str;
        w21 K;
        int i = -this.N3;
        this.N3 = i;
        gl.B3(i, view, null);
        yw0.APP_ERROR.a();
        if (j >= 0) {
            str = cec.r(ce7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().M3()) {
            K = e31.b0(this).Q(2131624213, 36, gl.T2(sc6.a0(null, null, 2131743407, str)));
        } else {
            K = e31.b0(this).K(2131624213, gl.T2(sc6.a0(null, null, 2131743407, str)), sc6.M0(2131743406, null), new lh3(this, (byte) 3));
        }
        K.j();
    }

    public final void i3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new ej3(this, parentActivity);
                FrameLayout.LayoutParams d = que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((wj3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void i4() {
        ce7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
        p5();
    }

    public final void i5(boolean z) {
        if (this.f0 != null && this.O3 != z) {
            this.O3 = z;
            int i = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i < ck3VarArr.length) {
                    if (z) {
                        ck3VarArr[i].a.setScrollbarFadingEnabled(false);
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

    @Override
    public final boolean isLightStatusBar() {
        ui3 ui3Var;
        if (!this.l2 && (ui3Var = this.H3) != null && ui3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (en2.h(getThemedColor(pqb.d6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final o05 j() {
        return this.r4;
    }

    public final void j3(final long j, final long j2, boolean z, final k2c k2cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (J2(j)) {
            int i = this.T0;
            if (i != 11 && i != 12 && i != 13) {
                if (z && ((this.h2 != null && this.i2 != null) || this.j2 != null)) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        if (fg3.B(j)) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (X1 != null) {
                                M0 = sc6.M0(2131745316, null);
                                b0 = sc6.b0(this.h2, cec.r(X1));
                                M02 = sc6.M0(2131745360, null);
                            } else {
                                return;
                            }
                        } else if (fg3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = sc6.M0(2131745316, null);
                                b0 = sc6.b0(this.i2, sc6.M0(2131745621, null));
                                M02 = sc6.M0(2131745360, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.h2 != null) {
                                    M0 = sc6.M0(2131745316, null);
                                    b0 = sc6.b0(this.h2, cec.r(X12));
                                    M02 = sc6.M0(2131745360, null);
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
                                    M0 = sc6.M0(2131754359, null);
                                    b0 = sc6.b0(this.j2, str);
                                    M02 = sc6.M0(2131754479, null);
                                } else {
                                    M0 = sc6.M0(2131745316, null);
                                    b0 = sc6.b0(this.i2, str);
                                    M02 = sc6.M0(2131745360, null);
                                }
                            } else {
                                return;
                            }
                        }
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = gl.T2(b0);
                        alertDialog$Builder.j(M02, new ed() {
                            @Override
                            public final void w(hd hdVar2, int i2) {
                                dk3.this.j3(j, j2, false, k2cVar);
                            }
                        });
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        if (showDialog(hdVar) == null) {
                            hdVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable df2Var = new df2(this, j, new n30(this, j, j2, k2cVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        l5(getMessagesController().M0(Long.valueOf(-j)), df2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = sc6.a0(null, null, 2131754059, cec.k(X13, true), cec.k(X14, true));
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = a0;
                    hdVar2.U = TextUtils.concat(gl.T2(sc6.a0(null, null, 2131754060, cec.k(X13, true), cec.k(X14, true))));
                    alertDialog$Builder2.j(sc6.a0("Send", null, 2131745360, new Object[0]), new qt2(df2Var, (byte) 23));
                    alertDialog$Builder2.g(sc6.a0("Cancel", null, 2131752562, new Object[0]), new eu9((byte) 16));
                    showDialog(hdVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(qg7.a(j, j2));
                    if (this.E2.q(this, arrayList, null, false, this.L2, this.M2, this.N2, k2cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (fg3.D(j)) {
                TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                if (!X15.mutual_contact) {
                    UndoView v3 = v3();
                    if (v3 != null) {
                        v3.j(45, j, null);
                        return;
                    }
                    return;
                }
                user = X15;
                chat = null;
            } else {
                TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                if (fd2.N(M04) && fd2.w(1, M04)) {
                    chat = M04;
                    user = null;
                } else {
                    UndoView v32 = v3();
                    if (v32 != null) {
                        v32.j(46, j, null);
                        return;
                    }
                    return;
                }
            }
            hd hdVar3 = new hd(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new zh3(this, hdVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                hdVar3.q(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void j4() {
        ce7.s1(this.currentAccount).v4(0L, "PREMIUM_GRACE");
        p5();
    }

    public final void j5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.j5(boolean, boolean, boolean, boolean):void");
    }

    public final void k3(Canvas canvas, int i) {
        vl5 vl5Var;
        if (this.parentLayout != null && this.actionBar != null) {
            float max = Math.max(this.e.e, s3());
            float f = 1.0f;
            float f2 = 1.0f - this.z1;
            float f3 = max * f2 * f2;
            int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            if (i2 != 0) {
                if (-1 >= i) {
                    f = 0.0f;
                    i = -1;
                }
                if (f > 0.0f && i2 > 0 && i > 0 && (vl5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) vl5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void k4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        ce7.s1(this.currentAccount).v4(0L, tL_pendingSuggestion.suggestion);
        p5();
    }

    public final void k5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !kha.w) {
            if (!this.L || this.F0.g()) {
                o3a[] o3aVarArr = new o3a[1];
                TLRPC.User f = pdc.h(pdc.t0).f();
                qoa titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.F3.f();
                    Drawable drawable = this.F3.f[0];
                    Rect rect = gl.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - gl.M(16.0f);
                    i = gl.M(4.0f) + (rect.centerX() - gl.M(16.0f));
                    ym ymVar = this.G3;
                    if (ymVar != null) {
                        ymVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                vi3 vi3Var = new vi3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), o3aVarArr);
                if (f != null && fg3.g(f.emoji_status) > 0) {
                    vi3Var.setExpireDateHint(fg3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    vi3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof vl) {
                        l = Long.valueOf(((vl) drawable2).h());
                    } else {
                        l = null;
                    }
                    vi3Var.setSelected(l);
                }
                vi3Var.setSaveState(1);
                vi3Var.y(this.F3, titleTextView);
                wi3 wi3Var = new wi3(this, vi3Var);
                this.N0 = wi3Var;
                o3aVarArr[0] = wi3Var;
                wi3Var.showAsDropDown(this.actionBar, gl.M(16.0f), i2, 48);
                o3aVarArr[0].a();
            }
        }
    }

    public final void l3(long j, boolean z) {
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i < ck3VarArr.length) {
                    int childCount = ck3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.f0[i].a.getChildAt(i2);
                            if (childAt instanceof xf3) {
                                xf3 xf3Var = (xf3) childAt;
                                if (xf3Var.getDialogId() == j) {
                                    xf3Var.d0(z, true);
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

    public final void l4() {
        ce7.s1(this.currentAccount).v4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        p5();
    }

    public final void l5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.l5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final void m4(nj0 nj0Var) {
        ArrayList arrayList = nj0Var.c;
        if (arrayList.size() == 1) {
            vy4 vy4Var = new vy4(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            vy4Var.b1(true);
            showDialog(vy4Var);
            return;
        }
        yx4.g1(false, nj0Var);
    }

    public final void m5(boolean z) {
        ck3[] ck3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            ck3VarArr = this.f0;
            if (i2 >= ck3VarArr.length) {
                break;
            }
            ck3VarArr[i2].a.F0();
            i2++;
        }
        if (z && ck3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = ck3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().T0().size()) {
            id7 id7Var = (id7) getMessagesController().T0().get(this.f0[c].h);
            boolean d = id7Var.d();
            ck3[] ck3VarArr2 = this.f0;
            if (d) {
                ck3 ck3Var = ck3VarArr2[c];
                ck3Var.s = this.T0;
                zj3 zj3Var = ck3Var.a;
                int i4 = zj3.C3;
                zj3Var.G1();
            } else {
                if (ck3VarArr2[c ^ 1].s == 7) {
                    ck3VarArr2[c].s = 8;
                } else {
                    ck3VarArr2[c].s = 7;
                }
                ck3VarArr2[c].a.setScrollEnabled(true);
                ce7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                id7[] id7VarArr = messagesController.N;
                id7 id7Var2 = id7VarArr[c2];
                if (id7Var2 != id7Var) {
                    id7VarArr[c2] = id7Var;
                    int i5 = c2 ^ 1;
                    if (id7VarArr[i5] == id7Var) {
                        id7VarArr[i5] = null;
                    }
                    if (id7VarArr[c2] == null) {
                        if (id7Var2 != null) {
                            id7Var2.k.clear();
                            id7Var2.l.clear();
                        }
                    } else {
                        messagesController.h5(null);
                    }
                }
            }
            ck3[] ck3VarArr3 = this.f0;
            if (ck3VarArr3.length > 1) {
                ck3VarArr3[1].F = id7Var.p;
            }
            ck3 ck3Var2 = ck3VarArr3[c];
            hi3 hi3Var = ck3Var2.d;
            hi3Var.h = ck3Var2.s;
            hi3Var.f();
            ck3 ck3Var3 = this.f0[c];
            di3 di3Var = ck3Var3.c;
            if (ck3Var3.s == 0 && x3() && this.f0[c].w == 2) {
                i = 1;
            }
            di3Var.g1(i, (int) this.O);
            L2(this.f0[c]);
        }
    }

    public final java.util.ArrayList n3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.n3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void n4() {
        pj0 a = pj0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        nj0 nj0Var = a.c;
        if (nj0Var != null && !set.contains(nj0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = ce7.s1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ep7.f(i).k(ep7.j5, new Object[0]);
        }
        ce7.s1(this.currentAccount).v4(0L, "BIRTHDAY_CONTACTS_TODAY");
        p5();
        w21 G = e31.b0(this).G(2131624034, 4, sc6.M0(2131753315, null));
        G.j = 5000;
        G.j();
    }

    public final void n5() {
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
        oy9 oy9Var = this.a0;
        if (oy9Var != null && oy9Var.getVisibility() != 8) {
            f = this.a0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.L) {
            f2 = gl.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.L;
        float f11 = this.O;
        float f12 = this.z1;
        if (z) {
            f3 = (f * f12) + me4.A(1.0f, f12, f2, f11);
            f4 = this.z3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.z3;
        }
        float f13 = f3 + f4 + this.U;
        qj3 qj3Var = this.Y;
        if (qj3Var != null && qj3Var.getVisibility() == 0) {
            f5 = this.Y.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = gl.M(4.0f) * f5;
        rj3 rj3Var = this.A0;
        if (rj3Var != null) {
            rj3Var.setTranslationY(f13 - M);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + gl.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        gk3 gk3Var = this.L1;
        if (gk3Var != null) {
            float f14 = f6 - M;
            int i2 = -gl.M(3.0f);
            if (this.b0 == null) {
                i = gl.M(44.0f);
            } else {
                i = 0;
            }
            gk3Var.setTranslationY(gl.S1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        fk3 fk3Var = this.M1;
        if (fk3Var != null) {
            fk3Var.setTranslationY(f13 - M);
            float V1 = gl.V1(Math.min(f9, f7), gl.M(7.0f), gl.M(50.0f));
            fk3 fk3Var2 = this.M1;
            float min = Math.min(gl.M(40.0f), (f10 + f8) - V1);
            Matrix matrix = fk3Var2.b;
            if (fk3Var2.e != V1 || fk3Var2.f != min) {
                fk3Var2.e = V1;
                fk3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, V1);
                LinearGradient linearGradient = fk3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                fk3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f7, f9));
        }
    }

    public final float o3(boolean z) {
        float f;
        if (z) {
            f = 1.0f - this.b.e;
        } else {
            f = 1.0f;
        }
        return f * (1.0f - s3()) * this.r.e;
    }

    public final void o4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w21 I = e31.b0(this).I(2131624034, sc6.M0(2131746577, null), sc6.M0(2131746576, null));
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
                String M0 = sc6.M0(2131746573, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131746574, null);
                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                showDialog(hdVar);
                return;
            }
            return;
        }
        ks2.v(null, 2131743526, e31.b0(this), 2131624012, 36);
    }

    public final void o5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.o5(boolean):void");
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
                kj3 kj3Var = this.D0;
                if (kj3Var != null) {
                    kj3Var.T();
                    return false;
                }
            }
        } else {
            gv5 gv5Var = this.M0;
            if (gv5Var != null) {
                if (z) {
                    gv5Var.v();
                    this.M0 = null;
                    return false;
                }
            } else {
                rj3 rj3Var = this.A0;
                if (rj3Var != null && rj3Var.n) {
                    if (z) {
                        rj3Var.setIsEditing(false);
                        c5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.z()) {
                        if (z) {
                            kj3 kj3Var2 = this.D0;
                            if (kj3Var2 != null && kj3Var2.getVisibility() == 0) {
                                this.D0.S(false);
                            }
                            z3(true);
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
                        rj3 rj3Var2 = this.A0;
                        if (rj3Var2 != null && rj3Var2.getVisibility() == 0 && !this.j3) {
                            rj3 rj3Var3 = this.A0;
                            if (!rj3Var3.Q && !this.o3) {
                                ArrayList arrayList = rj3Var3.h;
                                if (!arrayList.isEmpty() && rj3Var3.M != ((yg4) arrayList.get(0)).a) {
                                    if (z) {
                                        rj3 rj3Var4 = this.A0;
                                        ArrayList arrayList2 = rj3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            rj3Var4.i((yg4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        ki3 ki3Var = this.D1;
                        if (ki3Var != null && ki3Var.U0()) {
                            if (z) {
                                this.D1.N0(true);
                            }
                        } else {
                            ri3 ri3Var = this.F0;
                            if (ri3Var.P == 0 && ri3Var.T.K0() != 0) {
                                ri3Var.h.B0(0);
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
        sb sbVar;
        rj3 rj3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.o(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                kj3 kj3Var = this.D0;
                if (kj3Var != null) {
                    kj3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (rj3Var = this.A0) != null && rj3Var.getVisibility() == 0 && this.r.f) {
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
        if (!isInPreviewMode() && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        W2();
        this.s0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        jh5 jh5Var;
        super.onBecomeFullyVisible();
        if (E3()) {
            SharedPreferences e1 = ce7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = n3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                ce7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                a5();
            }
        }
        if (this.s0 && !this.t0 && (jh5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            jh5Var.w();
        }
        gl.e3(new lh3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gv5 gv5Var = this.M0;
        if (gv5Var != null) {
            gv5Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        hd hdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (hdVar = this.V1) != null && dialog == hdVar && getParentActivity() != null) {
            B2(false);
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
            this.W1 = ce7.f1().getBoolean("askAboutContacts", true);
            kha.t();
        }
        ep7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new hba(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.e(ep7.l4);
            if (!this.n2) {
                this.L3.e(ep7.L4);
                this.L3.e(ep7.D4);
                this.L3.b(ep7.R2);
                this.L3.b(ep7.d2);
            }
            hba hbaVar = this.L3;
            hbaVar.b(ep7.r);
            hbaVar.b(ep7.O2);
            hbaVar.b(ep7.P2);
            hbaVar.b(ep7.Q2);
            hbaVar.b(2);
            hbaVar.b(ep7.Y);
            hbaVar.b(ep7.N);
            hbaVar.b(ep7.I2);
            hbaVar.b(ep7.h0);
            hbaVar.b(ep7.f0);
            hbaVar.b(ep7.I);
            hbaVar.b(ep7.J);
            hbaVar.b(ep7.L);
            hbaVar.b(ep7.P0);
            hbaVar.b(ep7.s0);
            hbaVar.b(ep7.t5);
            hbaVar.b(ep7.S0);
            hbaVar.b(ep7.T1);
            hbaVar.b(ep7.e5);
            hbaVar.b(ep7.K2);
            hbaVar.b(ep7.d0);
            hbaVar.b(ep7.s1);
            hbaVar.b(ep7.b5);
            hbaVar.b(ep7.c5);
            hbaVar.b(ep7.M);
            hbaVar.b(ep7.p5);
            hbaVar.b(ep7.i5);
            this.L3.e(ep7.n0);
        }
        hba hbaVar2 = this.L3;
        hbaVar2.b(ep7.v);
        hbaVar2.b(ep7.V4);
        hbaVar2.b(ep7.d5);
        hbaVar2.b(ep7.T);
        hbaVar2.b(ep7.O4);
        hbaVar2.b(ep7.w5);
        hbaVar2.b(ep7.y5);
        hbaVar2.b(ep7.b3);
        hbaVar2.b(ep7.f3);
        hbaVar2.b(ep7.j5);
        hbaVar2.b(ep7.A3);
        hbaVar2.b(ep7.C3);
        hbaVar2.b(ep7.V5);
        hbaVar2.b(ep7.W5);
        hbaVar2.b(ep7.S3);
        hbaVar2.b(ep7.T3);
        if (this.T0 == 0) {
            this.L3.b(ep7.C5);
            this.L3.b(ep7.P1);
        }
        w4(getAccountInstance());
        s8b O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new w7b(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            m93 m93Var = this.X3;
            if (m93Var.getParent() != null) {
                ((ViewGroup) m93Var.getParent()).removeView(m93Var);
            }
            this.X3 = null;
        }
        if (E3()) {
            s8b O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            wv9 F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        pj0 a = pj0.a(this.currentAccount);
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
                boolean z2 = g11.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new xe(a, (byte) 3));
            }
        }
        if (this.X) {
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        this.o4 = i;
        if (this.X) {
            i2 = gl.M(64.0f);
        }
        this.p4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        gl.r(this.T3);
        gl.r(this.Q3);
        this.P3.A();
        super.onFragmentDestroy();
        hba hbaVar = this.L3;
        if (hbaVar != null) {
            hbaVar.a();
            this.L3 = null;
        }
        ki3 ki3Var = this.D1;
        if (ki3Var != null) {
            ki3Var.g1();
        }
        fha fhaVar = this.I2;
        if (fhaVar != null) {
            fhaVar.j();
        }
        fe3 fe3Var = this.J2;
        if (fe3Var != null) {
            gl.r(fe3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = yy4.l1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            ki3 ki3Var = this.D1;
            int i = 0;
            if (ki3Var != null && ki3Var.U0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    ck3[] ck3VarArr = this.f0;
                    if (i >= ck3VarArr.length) {
                        break;
                    }
                    ck3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(0.0f);
                    w21 w21Var = this.q3;
                    if (w21Var != null) {
                        w21Var.l();
                    }
                }
                kj3 kj3Var = this.D0;
                if (kj3Var != null) {
                    kj3Var.setTranslationY(this.J0);
                    return;
                }
                return;
            }
            while (true) {
                ck3[] ck3VarArr2 = this.f0;
                if (i >= ck3VarArr2.length) {
                    break;
                }
                ck3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(f);
                w21 w21Var2 = this.q3;
                if (w21Var2 != null) {
                    w21Var2.l();
                }
            }
            kj3 kj3Var2 = this.D0;
            if (kj3Var2 != null) {
                kj3Var2.setTranslationY(this.K0 + this.J0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        gl.r(this.Q3);
        this.P3.A();
        w21 w21Var = this.T;
        if (w21Var != null) {
            w21Var.b();
            this.T = null;
        }
        ui3 ui3Var = this.H3;
        if (ui3Var != null) {
            ui3Var.r = true;
            bj3 bj3Var = ui3Var.a;
            if (bj3Var != null) {
                bj3Var.onPause();
            }
        }
        gv5 gv5Var = this.M0;
        if (gv5Var != null) {
            gv5Var.v();
        }
        ki3 ki3Var = this.D1;
        if (ki3Var != null) {
            ki3Var.i1();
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
            ck3[] ck3VarArr = this.f0;
            if (i < ck3VarArr.length) {
                ck3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ab0 ab0Var;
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
                                dr7.n(this.currentAccount).Y();
                                break;
                            } else {
                                nq7.E0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                ho5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                gl.d3(new lh3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = ce7.f1().edit();
                                this.W1 = false;
                                edit.putBoolean("askAboutContacts", false).commit();
                                break;
                            }
                    }
                }
            }
            if (this.B0) {
                this.B0 = false;
                d5();
            }
        } else if (i == 4) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (ab0Var = FilesMigrationService.e) != null) {
                ab0Var.E0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        dk3 dk3Var;
        ck3 ck3Var;
        hi3 hi3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        sz9 sz9Var;
        sb sbVar;
        super.onResume();
        v4();
        ri3 ri3Var = this.F0;
        char c = 0;
        if (ri3Var != null) {
            ArrayList arrayList = ri3Var.y;
            s8b s8bVar = ri3Var.s;
            s8bVar.k(s8bVar.g);
            s8bVar.k(s8bVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = s8bVar.x(((vg3) arrayList.get(i)).c);
                if (x != null) {
                    s8bVar.Z(x);
                }
            }
        }
        ui3 ui3Var = this.H3;
        if (ui3Var != null) {
            ui3Var.r = false;
            bj3 bj3Var = ui3Var.a;
            if (bj3Var != null) {
                bj3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i2 >= ck3VarArr.length) {
                    break;
                }
                ck3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().h5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    ck3[] ck3VarArr2 = this.f0;
                    if (i3 >= ck3VarArr2.length) {
                        break;
                    }
                    ck3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        E5(-1, false);
        ki3 ki3Var = this.D1;
        if (ki3Var != null) {
            ki3Var.j1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        kj3 kj3Var = this.D0;
        if (kj3Var != null && (sz9Var = kj3Var.e0) != null) {
            sz9Var.f();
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
                if ((i4 <= 28 || g11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                dk3Var = this;
                ev2 ev2Var = new ev2(dk3Var, z4, z2, z3, parentActivity);
                if (dk3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                gl.e3(ev2Var, j);
            } else {
                dk3Var = this;
            }
        } else {
            dk3Var = this;
            if (!dk3Var.n2 && dk3Var.Y2 == 0 && dk3Var.a3 == 0 && e6f.b() && !e6f.a()) {
                if (dk3Var.getParentActivity() != null) {
                    if (!ce7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
                        int i5 = pqb.L5;
                        alertDialog$Builder.l(2131624118, 72, dk3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, dk3Var.getResourceProvider());
                        String M0 = sc6.M0(2131747017, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = M0;
                        alertDialog$Builder.j(sc6.M0(2131747019, null), new gh3(dk3Var, (byte) 8));
                        alertDialog$Builder.g(sc6.M0(2131751729, null), new ma3((byte) 15));
                        dk3Var.showDialog(hdVar);
                    }
                } else {
                    return;
                }
            } else if (dk3Var.Y2 == 0 && dk3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (dk3Var.getParentActivity() != null) {
                    if (!ce7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dk3Var.getParentActivity());
                        int i6 = pqb.L5;
                        alertDialog$Builder2.l(2131624118, 72, dk3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, dk3Var.getResourceProvider());
                        String M02 = sc6.M0(2131747033, null);
                        hd hdVar2 = alertDialog$Builder2.a;
                        hdVar2.U = M02;
                        alertDialog$Builder2.j(sc6.M0(2131747019, null), new gh3(dk3Var, (byte) 9));
                        alertDialog$Builder2.g(sc6.M0(2131751729, null), new ma3((byte) 16));
                        dk3Var.showDialog(hdVar2);
                    }
                } else {
                    return;
                }
            }
        }
        dk3Var.d5();
        if (dk3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                ck3[] ck3VarArr3 = dk3Var.f0;
                if (i7 >= ck3VarArr3.length) {
                    break;
                }
                ck3 ck3Var2 = ck3VarArr3[i7];
                if (ck3Var2.s == 0 && ck3Var2.w == 2 && ck3Var2.c.K0() == 0 && dk3Var.x3()) {
                    dk3Var.f0[i7].c.g1(1, (int) dk3Var.O);
                }
                ck3[] ck3VarArr4 = dk3Var.f0;
                if (i7 == 0) {
                    ck3VarArr4[i7].d.getClass();
                } else {
                    ck3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        dk3Var.f5();
        dk3Var.setBulletinDelegate(new s10(dk3Var, (byte) 9));
        if (dk3Var.s3) {
            gl.W2(dk3Var.getParentActivity(), dk3Var.classGuid);
        }
        dk3Var.F5(0, false);
        dk3Var.v5(false, true);
        dk3Var.D5(false);
        dk3Var.M2();
        dk3Var.W2();
        if (dk3Var.A0 != null && (ck3Var = dk3Var.f0[0]) != null && (hi3Var = ck3Var.d) != null) {
            int i8 = hi3Var.h;
            if (i8 == 7 || i8 == 8) {
                id7[] id7VarArr = dk3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                id7 id7Var = id7VarArr[c];
                if (id7Var != null) {
                    dk3Var.A0.k(id7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (kha.o() <= 0) {
            boolean z2 = g11.a;
        } else if (this.f4 && this.g4 == null) {
            Y4(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(pqb.d6));
            G2();
            q5();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        sb sbVar;
        dk3 dk3Var;
        ui3 ui3Var = this.H3;
        if (ui3Var != null && ui3Var.c()) {
            this.H3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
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
        if (!z && (dk3Var = this.Z2) != null) {
            dk3Var.removeSelfFromStack();
        }
        W2();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ui3 ui3Var = this.H3;
        if (ui3Var != null && ui3Var.c()) {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            sb sbVar = this.L0;
            if (sbVar != null && sbVar.getVisibility() == 0) {
                sb sbVar2 = this.L0;
                if (z) {
                    sbVar2.setAlpha(1.0f - f);
                } else {
                    sbVar2.setAlpha(f);
                }
            }
        }
        W2();
    }

    public final int p3() {
        if (this.L) {
            return gl.M(48.0f) + gl.M(81.0f);
        }
        return gl.M(48.0f);
    }

    public final void p4(TL_account.TL_birthday tL_birthday) {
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
        getConnectionsManager().sendRequest(updatebirthday, new fn0(this, Y1, tL_birthday2, (byte) 21), 1024);
        ce7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        p5();
    }

    public final void p5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.p5():void");
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            U4(true);
            return;
        }
        this.g4 = null;
        this.f4 = false;
        U4(false);
        Y4(1.0f);
    }

    @Override
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i >= ck3VarArr.length) {
                    break;
                }
                ck3VarArr[i].d.getClass();
                i++;
            }
        }
        jh5 jh5Var = this.q0;
        if (jh5Var != null) {
            jh5Var.f(true);
        }
        jh5 jh5Var2 = this.r0;
        if (jh5Var2 != null) {
            jh5Var2.f(true);
        }
        w21.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return gl.M(81.0f);
        }
        return 0;
    }

    public final void q4() {
        ce7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        p5();
        w21 K = e31.b0(this).K(2131623982, sc6.M0(2131753699, null), sc6.M0(2131745215, null), new ah3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void q5() {
        ry9 ry9Var;
        zj3 zj3Var;
        boolean z;
        int i;
        try {
            ki3 ki3Var = this.D1;
            if (ki3Var != null && ki3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(pqb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(pqb.y8));
            }
            rj3 rj3Var = this.A0;
            int i2 = 0;
            if (rj3Var != null && (rj3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.z()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = pqb.xi;
                } else {
                    i = pqb.K8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.L(getThemedColor(pqb.Q8), false);
                    this.actionBar.L(getThemedColor(pqb.R8), true);
                }
                if (this.actionBar.z()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(pqb.d6));
                }
                w5();
            }
            if (this.f0 != null) {
                while (true) {
                    ck3[] ck3VarArr = this.f0;
                    if (i2 >= ck3VarArr.length) {
                        break;
                    }
                    ck3 ck3Var = ck3VarArr[i2];
                    if (ck3Var != null && (zj3Var = ck3Var.a) != null) {
                        zj3Var.setGlowColor(getThemedColor(pqb.d6));
                    }
                    i2++;
                }
            }
            kj3 kj3Var = this.D0;
            if (kj3Var != null && (ry9Var = kj3Var.b0) != null) {
                ry9Var.setGlowColor(getThemedColor(pqb.d6));
            }
            mi3 mi3Var = this.E1;
            if (mi3Var != null) {
                mi3Var.setScrimViewBackgroundColor(getThemedColor(pqb.d6));
            }
            jh5 jh5Var = this.q0;
            if (jh5Var != null) {
                jh5Var.i(getThemedColor(pqb.wj));
            }
            jh5 jh5Var2 = this.r0;
            if (jh5Var2 != null) {
                jh5Var2.i(getThemedColor(pqb.wj));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final id7 r3(ck3 ck3Var) {
        char c;
        if (ck3Var != null) {
            int i = ck3Var.s;
            if (i == 7 || i == 8) {
                id7[] id7VarArr = getMessagesController().N;
                if (ck3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return id7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void r4() {
        ce7.s1(this.currentAccount).v4(0L, "PREMIUM_CHRISTMAS");
        p5();
        w21 G = e31.b0(this).G(2131624034, 4, sc6.M0(2131753315, null));
        G.j = 5000;
        G.j();
    }

    public final void r5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.r5(boolean, boolean):void");
    }

    public final float s3() {
        ui3 ui3Var = this.H3;
        if (ui3Var != null && ui3Var.c()) {
            return this.H3.e;
        }
        return 0.0f;
    }

    public final void s4() {
        ce7.s1(this.currentAccount).v4(0L, "PREMIUM_RESTORE");
        p5();
    }

    public final void s5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.s5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        ri3 ri3Var = this.F0;
        if (ri3Var != null) {
            if (this.H0 && !z) {
                ri3Var.setVisibility(0);
            } else {
                ri3Var.setVisibility(8);
            }
        }
        u5(true);
        p5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            X2();
            Z2();
            c3();
            P2();
            a3();
            qj3 qj3Var = this.Y;
            fm0 fm0Var = this.b;
            qj3Var.setBlurredBackgroundVisibility(fm0Var.e);
            float a = nne.a(fm0Var.e);
            de0 de0Var = this.d3;
            if (de0Var != null) {
                de0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                de0 de0Var2 = this.d3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                de0Var2.setVisibility(i3);
            }
            if (this.w0 != null) {
                float S1 = gl.S1(0.9f, 1.0f, a);
                this.w0.setScaleX(S1);
                this.w0.setScaleY(S1);
                this.w0.setAlpha(a);
                d51 d51Var = this.w0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                d51Var.setVisibility(i2);
                this.x0.setAlpha(a);
                mz1 mz1Var = this.x0;
                if (i5 > 0) {
                    i4 = 0;
                }
                mz1Var.setVisibility(i4);
            }
        } else if (i == 2) {
            X2();
            Z2();
        } else if (i == 3) {
            V2();
        } else if (i == 4) {
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        } else if (i == 5) {
            U2();
        } else if (i == 6) {
            X2();
            Z2();
        } else if (i == 7) {
            Q2();
        } else if (i == 8) {
            P2();
            a3();
        } else if (i == 9) {
            a3();
        }
    }

    public final float t3() {
        return -gl.V1(this.b.e, gl.M(4.0f), gl.M(48.0f));
    }

    public final void t4() {
        String str;
        ce7 s1 = ce7.s1(this.currentAccount);
        if (this.C3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        s1.v4(0L, str);
        p5();
    }

    public final void t5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        wq4 wq4Var = this.u0;
        if (wq4Var != null) {
            wq4Var.setTranslationY(f);
        }
        wq4 wq4Var2 = this.v0;
        if (wq4Var2 != null) {
            wq4Var2.setTranslationY(f - gl.M(52.0f));
            jh5 jh5Var = this.q0;
            if (jh5Var != null) {
                jh5Var.setTranslationY(f - gl.M(52.0f));
            }
        }
    }

    public final s8b u3() {
        return getMessagesController().O1();
    }

    public final void u4() {
        ce7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
        p5();
    }

    public final void u5(boolean z) {
        boolean z2;
        boolean z3 = this.n2;
        if ((!z3 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && ((!this.l2 || z3) && !this.a4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        wq4 wq4Var = this.u0;
        if (wq4Var != null) {
            wq4Var.e(z2, z);
        }
        wq4 wq4Var2 = this.v0;
        if (wq4Var2 != null) {
            wq4Var2.e(z2, z);
        }
    }

    @Override
    public final void v() {
        Q4(true, true);
    }

    @Override
    public final void v0(float f, int i) {
        r7 r7Var;
        if (i == 3 && (r7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (kha.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = ot6.d0(this.currentAccount).E;
                    String n0 = PremiumPreviewFragment.n0(2);
                    if (tL_help_premiumPromo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < tL_help_premiumPromo.video_sections.size()) {
                                if (tL_help_premiumPromo.video_sections.get(i2).equals(n0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            tc4.H(this.currentAccount).Y(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final UndoView v3() {
        i3();
        UndoView[] undoViewArr = this.z0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            wj3 wj3Var = (wj3) this.fragmentView;
            wj3Var.removeView(undoViewArr[0]);
            wj3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void v4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.v4():void");
    }

    public final void v5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.o0 != null) {
            r7 r7Var = this.n0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().H.size()) {
                        if (getFileLoader().T(((y57) getDownloadController().H.get(i2)).S0())) {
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
                S2();
                boolean z5 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i3 = this.f2;
                if (i3 == 3 || i3 == 5) {
                    z4 = true;
                }
                a8 a8Var = this.p0;
                if (z5) {
                    if (z4) {
                        i = 2131748354;
                    } else {
                        i = 2131748353;
                    }
                } else {
                    i = 2131748352;
                }
                a8Var.setSubtext(sc6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final id7 w3() {
        ck3[] ck3VarArr = this.f0;
        if (ck3VarArr != null && ck3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (id7) T0.get(i);
            }
        }
        return null;
    }

    public final void w5() {
        int i;
        int i2;
        if (this.u3 && this.actionBar != null) {
            if (this.Y2 == 0 && this.a3 == 0) {
                i = pqb.v8;
            } else {
                i = pqb.O8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = pqb.y8;
            aVar.H(en2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.H(en2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = pqb.t8;
            } else {
                i2 = pqb.N8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.G(en2.f(this.z1, themedColor2, getThemedColor(pqb.z8)), false);
        }
    }

    public final boolean x3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            ce7 messagesController = getMessagesController();
            messagesController.getClass();
            if (kha.m1 && messagesController.R.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void x4(long j) {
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
                x4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        if ((!this.actionBar.z() || this.actionBar.A(null)) && G4(this.f0[0], dialog)) {
            z = true;
        } else {
            z = false;
        }
        int i2 = -1;
        if (z) {
            T4(true, true);
            H2();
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
                    T4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            ce7 messagesController = getMessagesController();
            rg7 messagesStorage = messagesController.getMessagesStorage();
            fb7 fb7Var = new fb7(messagesController, j2);
            dp3 dp3Var = messagesStorage.a;
            df2 df2Var = new df2(messagesStorage, j2, fb7Var, (byte) 5);
            j2 = j2;
            dp3Var.c(df2Var);
        }
        getMessagesController().w3(j2, 0L);
        ce7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void x5() {
        fha fhaVar;
        int i;
        ki3 ki3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (ki3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            y5();
            if (arrayList.isEmpty()) {
                if (this.T0 == 3 && this.h2 == null) {
                    i = 2131750527;
                } else {
                    i = 2131745389;
                }
                String M0 = sc6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.N(M0, true, 350L, t43.h);
                }
                if (this.D1.getTag() != null) {
                    this.D1.O0(false, false, false);
                    this.D1.U();
                    this.D1.setTag(null);
                    this.fragmentView.requestLayout();
                }
            } else {
                if (this.D1.getTag() == null) {
                    if (!y3() && this.G2 == null) {
                        this.D1.setFieldText("");
                    }
                    this.D1.setTag(1);
                    if (!this.c4 && (fhaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = sc6.M0(2131745149, null);
                        fhaVar.j();
                        fhaVar.G = M02;
                        ((qoa) fhaVar.a[0].f).l(M02, false);
                        jz9 jz9Var = new jz9(fhaVar, (byte) 21);
                        fhaVar.H = jz9Var;
                        gl.e3(jz9Var, 1000L);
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
                        M1 = fg3.j(getMessagesController().P2(longValue));
                    }
                    j += M1;
                }
                this.E1.i(i2, j, true);
                this.D1.K2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(sc6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.N(sc6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, t43.h);
                }
            }
            this.W3 = arrayList.isEmpty();
        } else if (this.T0 == 10) {
            A3(arrayList.isEmpty());
        }
    }

    public final boolean y3() {
        ArrayList arrayList = this.F2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean y4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk3.y4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void y5() {
        fha fhaVar = this.I2;
        if (fhaVar != null) {
            int i = this.currentAccount;
            fhaVar.h(i);
            fhaVar.d = pdc.h(k5.a(i).a).e();
            ArrayList arrayList = fhaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            hw3 hw3Var = fhaVar.a[0];
            if (fhaVar.b == 1) {
                ((qoa) hw3Var.e).l(fhaVar.c(hw3Var), false);
            }
        }
    }

    public final boolean z2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof xf3) {
                ((xf3) view).d0(false, true);
            } else if (view instanceof hx8) {
                ((hx8) view).A(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof xf3) {
            ((xf3) view).d0(true, true);
        } else if (view instanceof hx8) {
            ((hx8) view).A(true, true);
        }
        return true;
    }

    public final void z3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.y();
        this.K2.clear();
        gd0 gd0Var = this.g1;
        if (gd0Var != null) {
            gd0Var.c(true, 0.0f);
        }
        rj3 rj3Var = this.A0;
        if (rj3Var != null) {
            rj3Var.c(pqb.K8, pqb.I8, pqb.J8, pqb.L8, pqb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        V4(-p3());
        int i2 = 0;
        while (true) {
            ck3[] ck3VarArr = this.f0;
            if (i2 >= ck3VarArr.length) {
                break;
            }
            ck3 ck3Var = ck3VarArr[i2];
            if (ck3Var != null) {
                ck3Var.a.L0(true);
            }
            i2++;
        }
        if (this.L) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, gl.M(i + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new ph3(this, max, (byte) 1));
        this.x3.addListener(new dj3(this, max, (byte) 0));
        this.x3.setInterpolator(t43.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                id7 id7Var = (id7) arrayList.get(i3);
                kg4.y0(id7Var, id7Var.g, id7Var.b, id7Var.c, id7Var.n, id7Var.m, id7Var.h, id7Var.i, id7Var.j, false, false, true, true, false, this, null);
                i3++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().x4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        o5(true);
        if (this.f0 != null) {
            int i4 = z2;
            while (true) {
                ck3[] ck3VarArr2 = this.f0;
                if (i4 >= ck3VarArr2.length) {
                    break;
                }
                ck3VarArr2[i4].d.I = z2;
                i4++;
            }
        }
        int i5 = ce7.s5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        F5(196608 | i6, true);
    }

    public final boolean z4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !cec.B(user) && !cec.z(user)) {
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

    public final void z5(boolean z) {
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
                y57 y57Var = (y57) obj;
                if (y57Var.F0() != null && y57Var.F0().size >= 157286400) {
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
            y57 y57Var2 = (y57) obj2;
            if (y57Var2.F0() != null && y57Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().M3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }
}
