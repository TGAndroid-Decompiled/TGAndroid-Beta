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
public class gk3 extends e implements hq7, fm4, d94, nl6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final kg3 G4 = new kg3((byte) 1);
    public static float H4;
    public tj3 A0;
    public ha2 A1;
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
    public mj3 D0;
    public ni3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public qma E0;
    public pi3 E1;
    public ak3 E2;
    public Drawable E3;
    public boolean F;
    public ui3 F0;
    public r7 F1;
    public ArrayList F2;
    public ul F3;
    public boolean G;
    public hk3 G0;
    public final TextPaint G1;
    public String G2;
    public zm G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public li3 H1;
    public CharSequence H2;
    public xi3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public lia I2;
    public final mi3 I3;
    public ValueAnimator J;
    public float J0;
    public li3 J1;
    public ie3 J2;
    public final mi3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public h44 K3;
    public boolean L;
    public tb L0;
    public jk3 L1;
    public boolean L2;
    public nca L3;
    public boolean M;
    public jw5 M0;
    public ik3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public zi3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public fl3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public vcc P1;
    public int P2;
    public final nca P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final oh3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public uo2 S1;
    public int S2;
    public boolean S3;
    public w21 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final oh3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public id V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public vx7 X0;
    public boolean X1;
    public boolean X2;
    public p93 X3;
    public sj3 Y;
    public ag3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public j0a Z;
    public ag3 Z0;
    public TLObject Z1;
    public gk3 Z2;
    public ArrayList Z3;
    public final byte a;
    public vz9 a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final fm0 b;
    public tmc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final fm0 c;
    public vi4 c0;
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
    public fk3[] f0;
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
    public cq5 h4;
    public br3 i0;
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
    public r09 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public ni5 q0;
    public a8 q1;
    public String q2;
    public w21 q3;
    public final gr3 q4;
    public final fm0 r;
    public ni5 r0;
    public a8 r1;
    public final th7 r2;
    public final pn r3;
    public final j15 r4;
    public final fm0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final j15 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final g15 t4;
    public br4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final ll0 u4;
    public br4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final ll0 v4;
    public final k7d w;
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
    public wh3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public gk3(Bundle bundle) {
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
        v43 v43Var = v43.h;
        this.b = new fm0(1, this, v43Var, 350L, false);
        this.c = new fm0(2, this, v43Var, 350L, false);
        this.d = new fm0(3, this, v43Var, 350L, false);
        this.e = new fm0(4, this, v43Var, 350L, false);
        this.f = new fm0(5, this, v43Var, 350L, false);
        this.h = new fm0(6, this, v43Var, 350L, false);
        this.n = new fm0(7, this, v43Var, 350L, false);
        this.r = new fm0(8, this, v43Var, 350L, false);
        this.s = new fm0(9, this, v43Var, 350L, false);
        this.w = new k7d(new oh3(this, (byte) 7));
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
        this.r3 = new pn((int[]) null);
        this.I3 = new mi3(this, (byte) 0);
        this.J3 = new mi3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = gb4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        js3 js3Var = new js3((byte) 23);
        yd ydVar = new yd(i2, (byte) 5);
        ?? obj = new Object();
        obj.d = new LinkedHashMap();
        obj.a = js3Var;
        obj.b = (HashSet) hashMap.get(Integer.valueOf(i2));
        obj.c = ydVar;
        this.P3 = obj;
        this.Q3 = new oh3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new oh3(this, (byte) 9);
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
        g15 d = this.glassEngine.d(new jh3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            gr3 gr3Var = new gr3(false);
            this.q4 = gr3Var;
            j15 j15Var = new j15(d);
            this.s4 = j15Var;
            j15Var.f = d;
            j15Var.d = gr3Var;
            j15Var.e = -2;
            j15 j15Var2 = new j15(null);
            this.r4 = j15Var2;
            j15Var2.f = d;
            j15Var2.d = gr3Var;
            j15Var2.e = -3;
            ll0Var2 = new ll0(j15Var, j15Var, j15Var);
            this.w4 = ll0Var2;
            ll0Var2.k = true;
            if (oa6.e(262144)) {
                M = hl.M(8.0f);
            } else {
                M = hl.M(48.0f);
            }
            ll0Var2.d = M;
            ll0Var2.e = M;
            ll0Var = new ll0(j15Var2, j15Var2, j15Var2);
            this.u4 = ll0Var;
            ll0Var.k = true;
            int M2 = hl.M(48.0f);
            ll0Var.d = M2;
            ll0Var.e = M2;
            ll0Var3 = new ll0(j15Var2, j15Var2, j15Var2);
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
        n05 n05Var = this.glassEngine;
        ll0Var2.j = n05Var;
        ll0Var.j = n05Var;
        ll0Var3.j = n05Var;
        ll0Var4.j = n05Var;
    }

    public static void B3(cv1 cv1Var, a77 a77Var) {
        CharSequence charSequence;
        if (a77Var != null && a77Var.r2()) {
            try {
                if (!TextUtils.isEmpty(a77Var.z)) {
                    charSequence = a77Var.z;
                } else {
                    charSequence = a77Var.v;
                }
                CharSequence w1 = hl.w1(charSequence, a77Var.a2, null);
                if (w1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) w1;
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
                        cv1Var.Kb(a77Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    public static ag3 m3(fk3 fk3Var) {
        ck3 ck3Var = fk3Var.a;
        for (int i = 0; i < ck3Var.getChildCount(); i++) {
            View childAt = ck3Var.getChildAt(i);
            if (childAt instanceof ag3) {
                ag3 ag3Var = (ag3) childAt;
                if (ag3Var.Y()) {
                    return ag3Var;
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
            ef7 s1 = ef7.s1(i);
            if (s1.k2 == 0 && !s1.getUserConfig().T) {
                SharedPreferences sharedPreferences = ef7.s1(s1.currentAccount).X3;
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
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new ka7(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new q97(s1, (byte) 7));
            }
            if (!s1.getUserConfig().U && !s1.l2) {
                s1.l2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new q97(s1, (byte) 13));
            }
            s1.d3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.u3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.u3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new q97(s1, (byte) 5));
            }
            s1.o3(0, wec.h(i).f(), false);
            wv2.r(i).f();
            qu6.d0(i).w(false);
            hl.e3(new lh3(k5Var, (byte) 1), 200L);
            Iterator it = s1.z3.iterator();
            while (it.hasNext()) {
                qu6.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public final void A2(ti4 ti4Var) {
        mj3 mj3Var;
        if (this.s3 && (mj3Var = this.D0) != null) {
            ArrayList arrayList = mj3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (ti4Var.b((ti4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(ti4Var);
            sj3 sj3Var = this.Y;
            ArrayList arrayList2 = sj3Var.H;
            arrayList2.add(ti4Var);
            sj3Var.K = arrayList2.size() - 1;
            sj3Var.f();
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
                ni5 ni5Var = this.q0;
                if (ni5Var != null) {
                    ni5Var.f(true);
                }
                ni5 ni5Var2 = this.r0;
                if (ni5Var2 != null) {
                    ni5Var2.f(true);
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
        nx0 i4 = tn8.i(getParentActivity(), false, 1, null);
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
        if (qia.m1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = xd6.M0(2131748428, null);
        } else {
            str = null;
        }
        if (qia.m1) {
            i3 = 2131746965;
        } else {
            i3 = 2131749070;
        }
        CharSequence[] charSequenceArr = {str, xd6.M0(i3, null)};
        r20 r20Var = new r20(this, (byte) 1);
        i4.M = charSequenceArr;
        i4.N = iArr;
        i4.L = r20Var;
        showDialog(i4);
    }

    public final void A5(TLRPC.User user, boolean z) {
        ul ulVar;
        trb trbVar;
        ui3 ui3Var = this.F0;
        ul ulVar2 = null;
        if (ui3Var != null && (ulVar = ui3Var.b0) != null && ui3Var.r0 != null) {
            Long i = jfc.i(user);
            if (i != null) {
                ulVar.j(i.longValue(), z);
                ulVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    ef7.s1(ui3Var.f);
                    if (ef7.F2(user)) {
                        if (ui3Var.O0 == null) {
                            ui3Var.O0 = ui3Var.getContext().getResources().getDrawable(2131232315).mutate();
                            ui3Var.O0 = new vl(hl.M(18.0f), hl.M(18.0f), ui3Var.O0);
                        }
                        Drawable drawable = ui3Var.O0;
                        int i2 = xrb.qi;
                        gk3 gk3Var = ui3Var.f0;
                        if (gk3Var != null) {
                            trbVar = gk3Var.getResourceProvider();
                        } else {
                            trbVar = null;
                        }
                        vsb.x(ui3Var, drawable, i2, trbVar, PorterDuff.Mode.MULTIPLY);
                        ulVar.g(ui3Var.O0, z);
                        ulVar.m(false, z);
                    }
                }
                ulVar.g(null, z);
                ulVar.m(false, z);
            }
            ulVar.k(Integer.valueOf(ui3Var.f(xrb.qi)));
            ui3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = jfc.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new ih3(this, (byte) 1));
                f5a.s(this.currentAccount);
            } else {
                if (user != null) {
                    ef7.s1(this.currentAccount);
                    if (ef7.F2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232315).mutate();
                            this.M3 = new vl(hl.M(18.0f), hl.M(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(xrb.qi);
                        this.D4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new ih3(this, (byte) 2));
                        f5a.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            ul ulVar3 = this.F3;
            int i4 = xrb.qi;
            ulVar3.k(Integer.valueOf(getThemedColor(i4)));
            zm zmVar = this.G3;
            if (zmVar != null) {
                zmVar.setColor(getThemedColor(i4));
            }
            zi3 zi3Var = this.N0;
            if (zi3Var != null && (zi3Var.getContentView() instanceof f5a)) {
                xpa titleTextView = this.actionBar.getTitleTextView();
                f5a f5aVar = (f5a) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    ul ulVar4 = this.F3;
                    if (rightDrawable == ulVar4) {
                        ulVar2 = ulVar4;
                    }
                }
                f5aVar.y(ulVar2, titleTextView);
            }
        }
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            X2();
            Z2();
            c3();
            P2();
            a3();
            sj3 sj3Var = this.Y;
            fm0 fm0Var = this.b;
            sj3Var.setBlurredBackgroundVisibility(fm0Var.e);
            float a = ope.a(fm0Var.e);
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
                float S1 = hl.S1(0.9f, 1.0f, a);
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

    public final void B2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && ur7.F0(parentActivity)) {
                if (z) {
                    showDialog(new ur7(parentActivity, !e0f.a(), new ph3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    id idVar = jj.v(parentActivity, new ch3(this, (byte) 1)).a;
                    this.V1 = idVar;
                    showDialog(idVar);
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

    public final void B4(android.view.View r27, int r28, defpackage.qa9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.B4(android.view.View, int, qa9):void");
    }

    public final void B5() {
        ni5 ni5Var;
        boolean k5 = getMessagesController().k5();
        if (this.R3 != k5) {
            t5();
            if (!this.R3 && k5 && (ni5Var = this.q0) != null) {
                ni5Var.w();
            }
            this.R3 = k5;
        }
        br4 br4Var = this.u0;
        if (br4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            br4Var.setImageResource(2131231201);
            this.u0.setContentDescription(xd6.M0(2131751311, null));
            return;
        }
        br4Var.setImageResource(2131231112);
        this.u0.setContentDescription(xd6.M0(2131748016, null));
    }

    public final void C2(CharSequence charSequence) {
        int i;
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                lia liaVar = new lia(getParentActivity(), getResourceProvider());
                this.I2 = liaVar;
                liaVar.setLayoutClickListener(new ih3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new jh3(this, (byte) 11));
                ni3 ni3Var = this.D1;
                lia liaVar2 = this.I2;
                if (liaVar2 == null) {
                    ni3Var.getClass();
                } else {
                    ni3Var.v2 = liaVar2;
                    ni3Var.addView(liaVar2, 0, rwe.e(-1, 48, 51));
                    ni3Var.V3 = false;
                    ni3Var.S();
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
                    lia liaVar3 = this.I2;
                    liaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        liaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        lia liaVar4 = this.I2;
                        liaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            liaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            ni3 ni3Var2 = this.D1;
            if (y3()) {
                i = 2131754447;
            } else {
                i = 2131745182;
            }
            ni3Var2.setOverrideHint(xd6.M0(i, null));
            Q2();
            if (this.I2.getMode() != 0) {
                this.D1.n2(false, false);
            }
            y5();
        }
    }

    public final void C3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.C3(int):void");
    }

    public final boolean C4(View view, int i, float f, qa9 qa9Var) {
        z0a z0aVar;
        long j;
        z0a z0aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof fl3) && qa9Var.d(i) != 21) {
            if (!this.actionBar.y() && !hl.P1() && !this.n2 && (view instanceof ag3)) {
                ag3 ag3Var = (ag3) view;
                if (!getMessagesController().v2(ag3Var.getDialogId()) && !this.H3.c() && ag3Var.b0(f)) {
                    return b5(ag3Var);
                }
            }
            xi3 xi3Var = this.H3;
            if (xi3Var == null || !xi3Var.c()) {
                mj3 mj3Var = this.D0;
                boolean z = true;
                if (mj3Var != null && qa9Var == (z0aVar2 = mj3Var.e0)) {
                    Object I = z0aVar2.I(i);
                    mj3 mj3Var2 = this.D0;
                    if (!mj3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = xd6.M0(2131752011, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                idVar.U = xd6.a0("ClearSearchSingleChatAlertText", null, 2131752010, up4.j(this.currentAccount, chat, false));
                            } else {
                                idVar.U = xd6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                idVar.U = xd6.a0("ClearSearchSingleChatAlertText", null, 2131752010, xd6.M0(2131745621, null));
                            } else {
                                idVar.U = xd6.a0("ClearSearchSingleUserAlertText", null, 2131752008, wv2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            idVar.U = xd6.a0("ClearSearchSingleUserAlertText", null, 2131752008, wv2.m(0, X1.first_name, X1.last_name));
                            E = ig3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(xd6.M0(2131752012, null), new l02(this, E, (byte) 1));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        showDialog(idVar);
                        TextView textView = (TextView) idVar.c(-1);
                        if (textView != null) {
                            vsb.X(textView, xrb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    mj3Var = mj3Var2;
                }
                if (mj3Var != null && qa9Var == (z0aVar = mj3Var.e0)) {
                    if (this.n2) {
                        B4(view, i, qa9Var);
                        return false;
                    }
                    if ((view instanceof qy8) && !z0aVar.N(i)) {
                        j = ((qy8) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        g5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((rk3) qa9Var).J(i);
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
                                    r3c r3cVar = new r3c(bundle);
                                    r3cVar.M0 = this;
                                    presentFragment(r3cVar);
                                    return false;
                                }
                                z2(dialog.id, view);
                                x5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            A4(view);
                            return false;
                        } else if (!this.actionBar.y() || !G3(dialog)) {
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
        ui3 ui3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i3;
        ui3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.L && !this.N) {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -q3()) + (-hl.M(81.0f))) - hl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                ui3 ui3Var2 = this.F0;
                ui3Var2.setClipTop((int) (hl.m - ui3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.O) / hl.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (!this.L && this.N) {
                this.F0.setTranslationY((-hl.M(81.0f)) - hl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            } else {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -q3()) + this.y3)) - hl.M(8.0f));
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
            aVar.getTitlesContainer().setPivotY(hl.m);
            this.actionBar.getTitlesContainer().setPivotX(hl.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-hl.M(30.0f));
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
        return Arrays.asList(new em4(xd6.M0(2131751605, null)), new em4(xd6.M0(2131752033, null), new dh3(this, (byte) 28)), new em4(xd6.M0(2131751606, null), new dh3(this, (byte) 29)));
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
                    sb.append(xd6.M0(2131745621, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = ig3.k(i2, longValue);
                    } else {
                        r = ig3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return xd6.a0(null, null, 2131745159, sb.toString());
        }
        return xd6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
            if (wec.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new p03((byte) 12));
        jw5 K = jw5.K(this, view);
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
                int i3 = xrb.i6;
                Drawable Y = xrb.Y(getThemedColor(i3), 0, 0);
                rsb M = vsb.M(i3);
                trb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                vsb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = wec.h(intValue).f();
                rb0 rb0Var = new rb0((trb) null);
                rb0Var.q(f);
                rj3 rj3Var = new rj3(this, getParentActivity(), z);
                linearLayout.addView(rj3Var, rwe.t(34, 34, 16, 12, 0, 0, 0));
                de0 de0Var = new de0(getParentActivity());
                if (z) {
                    de0Var.setScaleX(0.833f);
                    de0Var.setScaleY(0.833f);
                }
                de0Var.setRoundRadius(hl.M(16.0f));
                de0Var.getImageReceiver().d = intValue;
                de0Var.g(f, rb0Var);
                rj3Var.addView(de0Var, rwe.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                vsb.X(textView, xrb.j5, getResourceProvider());
                textView.setText(jfc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, rwe.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ae(this, intValue, K, (byte) 7));
                K.r(linearLayout, rwe.o(230, 48));
            }
        }
        ShapeDrawable b0 = xrb.b0(hl.M(24.0f), getThemedColor(xrb.d6));
        b0.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
        K.E.set(-hl.M(4.0f), -hl.M(4.0f), -hl.M(4.0f), -hl.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -hl.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void D5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        z9b u3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            xi3 xi3Var = this.H3;
            if ((xi3Var == null || !xi3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.y() && !this.n2) {
                qfb qfbVar = qfb.H2;
                int i2 = 0;
                if ((qfbVar != null && qfbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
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
                    ui3 ui3Var = this.F0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ui3Var.p(z, z5);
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
                        this.K.addListener(new mn2(this, (byte) 8));
                        this.K.setDuration(200L);
                        this.K.setInterpolator(v43.f);
                        this.K.start();
                    } else {
                        ui3 ui3Var2 = this.F0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        ui3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new lj3(this, f5, z3, f3));
                        this.J.addListener(new dj3(this, z3, (byte) 2));
                        this.J.setDuration(200L);
                        this.J.setInterpolator(v43.f);
                        this.J.start();
                        return;
                    }
                    this.L = z3;
                    ui3 ui3Var3 = this.F0;
                    if ((z3 || this.M) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    ui3Var3.setVisibility(i3);
                    if (!z3) {
                        V4(0.0f);
                    } else {
                        this.A3 = -hl.M(81.0f);
                        V4(-p3());
                    }
                    while (true) {
                        fk3[] fk3VarArr = this.f0;
                        if (i2 >= fk3VarArr.length) {
                            break;
                        }
                        fk3 fk3Var = fk3VarArr[i2];
                        if (fk3Var != null) {
                            fk3Var.a.requestLayout();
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
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + hl.M(9.0f) + hl.M(7.0f) + hl.M(2.0f));
        }
        int i = (this.a3 > 0L ? 1 : (this.a3 == 0L ? 0 : -1));
        int i2 = this.m4;
        if (i != 0) {
            return hl.M(72.0f) + i2;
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
            ((p59) ((rb0) this.O1.h.getImageReceiver().n0).K).C(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            cq5 cq5Var = new cq5(0, true, true);
            this.h4 = cq5Var;
            cq5Var.I = true;
            cq5Var.a = this;
            cq5Var.b = new qj3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(wec.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = wec.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        s12 s12Var = this.h4.c;
        if (s12Var != null) {
            s12Var.I0();
        }
        cq5 cq5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        cq5Var2.n(z, new dh3(this, (byte) 5), new fh3(this, (byte) 0), 0);
    }

    public final void E5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            ke7 w3 = w3();
            this.U3 = -1;
            boolean z3 = false;
            if (w3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(w3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            tj3 tj3Var = this.A0;
            if (z && tj3Var.getVisibility() == 0) {
                z3 = true;
            }
            tj3Var.m(z2, z3);
        }
    }

    public final boolean F2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (M0 != null && !gd2.l(M0)) {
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
        if (!jfc.w(X1)) {
            return false;
        }
        ArrayList l = ef7.s1(this.currentAccount).h4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !ef7.s1(this.currentAccount).h4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void F4() {
        if (!this.R3) {
            ni5 ni5Var = this.r0;
            if (ni5Var != null) {
                if (ni5Var.W) {
                    return;
                }
                hl.C2(ni5Var);
            }
            SpannableStringBuilder O2 = hl.O2(xd6.N0("StoriesPremiumHint2").replace('\n', ' '), xrb.xj, 0, new oh3(this, (byte) 16), null);
            ni5 ni5Var2 = new ni5(getParentActivity(), 2);
            ni5Var2.r(8.0f);
            ni5Var2.d = 8000L;
            ni5Var2.j(true);
            ni5Var2.q(true);
            ni5Var2.h = hl.q.x - hl.M(148.0f);
            ni5Var2.u(O2);
            ni5Var2.o(1.0f, -40.0f);
            ni5Var2.i(getThemedColor(xrb.wj));
            this.r0 = ni5Var2;
            ni5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, rwe.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        ni5 ni5Var3 = this.q0;
        if (ni5Var3 != null) {
            ni5Var3.f(true);
        }
        wx n = ef7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new s66(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        qfb D = qfb.D(getParentActivity(), this.currentAccount);
        D.y = new oi3(this);
        D.R(null);
    }

    public final void F5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.F5(int, boolean):void");
    }

    public final void G2() {
        int themedColor;
        xm8 xm8Var;
        ji3 ji3Var;
        z0a z0aVar;
        nsb nsbVar;
        mj3 mj3Var = this.D0;
        if (mj3Var != null && (z0aVar = mj3Var.e0) != null && (nsbVar = z0aVar.l0) != null) {
            int childCount = nsbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = nsbVar.getChildAt(i);
                if (childAt instanceof hi5) {
                    hi5 hi5Var = (hi5) childAt;
                    rb0 rb0Var = hi5Var.c;
                    boolean D = ig3.D(hi5Var.f);
                    int i2 = hi5Var.h;
                    if (D) {
                        TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(hi5Var.f));
                        hi5Var.e = X1;
                        rb0Var.q(X1);
                    } else {
                        rb0Var.p(ef7.s1(i2).M0(Long.valueOf(-hi5Var.f)));
                        hi5Var.e = null;
                    }
                    hi5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                fk3[] fk3VarArr = this.f0;
                if (i3 >= fk3VarArr.length) {
                    break;
                }
                fk3 fk3Var = fk3VarArr[i3];
                if (fk3Var != null && (ji3Var = fk3Var.n) != null) {
                    ji3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.I(getThemedColor(xrb.G8), true);
            this.actionBar.J(getThemedColor(xrb.E8), false, true);
            this.actionBar.J(getThemedColor(xrb.F8), true, true);
            this.actionBar.K(getThemedColor(xrb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(xrb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            ul ulVar = this.F3;
            if (ulVar != null) {
                ulVar.k(Integer.valueOf(themedColor2));
            }
            zm zmVar = this.G3;
            if (zmVar != null) {
                zmVar.setColor(themedColor2);
            }
        }
        fl3 fl3Var = this.O1;
        if (fl3Var != null) {
            xrb.F1(fl3Var.getBackground(), xrb.w0(null, xrb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(xrb.v8));
        }
        ni3 ni3Var = this.D1;
        if (ni3Var != null) {
            ni3Var.updateColors();
        }
        tj3 tj3Var = this.A0;
        if (tj3Var != null) {
            jl0 jl0Var = tj3Var.G0;
            if (jl0Var != null) {
                jl0Var.updateColors();
            }
            jo0 jo0Var = tj3Var.A0;
            if (jo0Var != null) {
                jo0Var.e();
            }
            tj3Var.invalidate();
        }
        vi4 vi4Var = this.c0;
        if (vi4Var != null) {
            vi4Var.updateColors();
        }
        mj3 mj3Var2 = this.D0;
        if (mj3Var2 != null && (xm8Var = mj3Var2.s0) != null) {
            xm8Var.c();
        }
        tmc tmcVar = this.b0;
        if (tmcVar != null) {
            tmcVar.updateColors();
        }
        vz9 vz9Var = this.a0;
        if (vz9Var != null) {
            vz9Var.updateColors();
        }
        if (this.L0 != null) {
            int o = fn2.o(getThemedColor(xrb.d6), 100);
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
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.updateColors();
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.updateColors();
        }
        int i4 = xrb.d6;
        this.t4.a(getThemedColor(i4));
        jk3 jk3Var = this.L1;
        if (jk3Var != null) {
            jk3Var.updateColors();
        }
        ik3 ik3Var = this.M1;
        if (ik3Var != null) {
            ik3Var.setColor(xrb.w0(null, i4, false));
        }
        li3 li3Var = this.J1;
        if (li3Var != null) {
            li3Var.updateColors();
        }
        li3 li3Var2 = this.H1;
        if (li3Var2 != null) {
            li3Var2.updateColors();
        }
        w5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        ui3 ui3Var = this.F0;
        if (ui3Var != null) {
            ui3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(xrb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        sj3 sj3Var = this.Y;
        if (sj3Var != null) {
            sj3Var.updateColors();
        }
    }

    public final boolean G3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.f0[0].s;
            ke7 ke7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.y() || this.actionBar.z(null))) {
                ke7[] ke7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                ke7Var = ke7VarArr[c];
            }
            if (ke7Var != null) {
                if (ke7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean G4(fk3 fk3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (fk3Var != null && dialog != null) {
            if (!getMessagesController().p4.containsKey(Long.valueOf(dialog.id))) {
                if (J3(fk3Var)) {
                    return true;
                }
                ke7 r3 = r3(fk3Var);
                if (r3 != null) {
                    int i = r3.g;
                    int i2 = ef7.s5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (ig3.B(j) && (a1 = ef7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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
        ni3 ni3Var;
        if ((this.U0 <= 1 && ((ni3Var = this.D1) == null || ni3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !ig3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || gd2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        jj.r0(this, xd6.M0(2131745030, null), xd6.M0(2131745022, null), null);
        return false;
    }

    public final void H2() {
        hl.e3(new dh3(this, (byte) 7), 300L);
    }

    public final boolean H3(int i) {
        char c;
        if (i == 0) {
            return D3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            ef7 messagesController = getMessagesController();
            ke7[] ke7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.u2(ke7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(fk3 fk3Var) {
        if (fk3Var == null) {
            return false;
        }
        if (J3(fk3Var)) {
            return true;
        }
        ke7 r3 = r3(fk3Var);
        if (r3 != null) {
            int i = r3.g;
            int i2 = ef7.s5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean I2(fk3 fk3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int p3 = p3();
            int q3 = q3();
            if (i != 0 && i != p3 && i != q3 && fk3Var.a.canScrollVertically(-1)) {
                if (q3 < i && i < p3) {
                    int M = hl.M(48.0f);
                    int i2 = i - q3;
                    int i3 = M / 2;
                    kp kpVar = fk3Var.b;
                    if (i2 < i3) {
                        kpVar.z(-i2);
                        return true;
                    }
                    kpVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / hl.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                kp kpVar2 = fk3Var.b;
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
            if (gd2.r0(chat)) {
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
        if (hl.P1()) {
            getNotificationCenter().k(lq7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean J2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 != 15 && i2 != 16 && this.j2 == null && this.u2) {
            if (ig3.y(j)) {
                long j2 = -j;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                if (gd2.T(M0) && !M0.megagroup) {
                    if (!this.s2) {
                        TLRPC.Chat M02 = ef7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((gd2.n(M02) || M02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = xd6.M0(2131745316, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M03;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        idVar.U = xd6.M0(2131743736, null);
                    } else if (i3 == 2) {
                        idVar.U = xd6.M0(2131746306, null);
                    } else {
                        idVar.U = xd6.M0(2131752406, null);
                    }
                    alertDialog$Builder.g(xd6.M0(2131747550, null), null);
                    showDialog(idVar);
                    return false;
                }
                return true;
            } else if (ig3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = xd6.M0(2131745316, null);
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.S = M04;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        idVar2.U = xd6.M0(2131743735, null);
                    } else if (i4 != 0) {
                        idVar2.U = xd6.M0(2131746895, null);
                    } else {
                        idVar2.U = xd6.M0(2131748850, null);
                    }
                    alertDialog$Builder2.g(xd6.M0(2131747550, null), null);
                    showDialog(idVar2);
                    return false;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public final boolean J3(fk3 fk3Var) {
        if (fk3Var != null && H3(fk3Var.s)) {
            return true;
        }
        return false;
    }

    public final void J4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.J4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void K2(boolean z) {
        uo2 uo2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        jk3 jk3Var = this.L1;
        if (jk3Var != null && (uo2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            jk3Var.j(uo2Var, z2, z);
            this.S1.setTitle(xd6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final void K3() {
        d21 d21Var = new d21(getParentActivity(), this.resourceProvider);
        d21Var.h(2131624009, new String[0]);
        d21Var.b.setText(xd6.M0(2131742361, null));
        w21.g(this, d21Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void K4(long j, boolean z, ke7 ke7Var, int i, boolean z2) {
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
        if (ke7Var != null) {
            int i5 = ke7Var.j.get(j, Integer.MIN_VALUE);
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
        if (ke7Var != null) {
            LongSparseIntArray longSparseIntArray = ke7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().F3(ke7Var);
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
                    fk3 fk3Var = this.f0[0];
                    gi3 gi3Var = fk3Var.c;
                    if (fk3Var.s == 0 && x3() && this.f0[0].w == 2) {
                        i4 = 1;
                    }
                    gi3Var.g1(i4, (int) this.O);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    hl.e3(new dh3(this, (byte) 26), 200L);
                    return;
                }
            }
            T4(false, true);
        }
    }

    public final void L2(defpackage.fk3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.L2(fk3):void");
    }

    public final void L3(int i) {
        Object obj;
        acc G = this.D0.r0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e e0 = rr0.e0(i2, j);
            if (e0 == null) {
                e0 = ProfileActivity.P2(j);
            }
            presentFragment(e0);
        } else if (obj instanceof a77) {
            a77 a77Var = (a77) obj;
            Bundle bundle = new Bundle();
            int i3 = (a77.B0(a77Var.k) > 0L ? 1 : (a77.B0(a77Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = a77Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", a77.B0(message));
            } else {
                bundle.putLong("chat_id", -a77.B0(message));
            }
            bundle.putInt("message_id", a77Var.e1());
            cv1 cv1Var = new cv1(bundle);
            B3(cv1Var, a77Var);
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
        createBitmap.eraseColor(getThemedColor(xrb.d6));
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
        u0a u0aVar = this.D0.r0;
        if (i >= u0aVar.a0 && i < u0aVar.b0) {
            acc G = u0aVar.G(i);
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
            String M0 = xd6.M0(2131754165, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.a0(null, null, 2131754164, "\"" + jfc.r(user) + "\"");
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder.j(xd6.M0(2131746040, null), new x72(this, (TLRPC.User) obj, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void M4(boolean z) {
        fk3[] fk3VarArr = this.f0;
        if (fk3VarArr != null && !this.U1) {
            for (fk3 fk3Var : fk3VarArr) {
                if (fk3Var.getVisibility() == 0) {
                    if (z) {
                        ei3 ei3Var = fk3Var.y;
                        ei3Var.D();
                        ei3Var.A = true;
                    }
                    fk3Var.b(z);
                    L2(fk3Var);
                }
            }
        }
        tj3 tj3Var = this.A0;
        if (tj3Var != null && tj3Var.getVisibility() == 0) {
            this.A0.d();
        }
    }

    public final void N2() {
        if (this.f0 != null) {
            int E2 = E2();
            int i = 0;
            while (true) {
                fk3[] fk3VarArr = this.f0;
                if (i < fk3VarArr.length) {
                    fk3 fk3Var = fk3VarArr[i];
                    if (fk3Var != null) {
                        ck3 ck3Var = fk3Var.a;
                        ck3Var.setPadding(0, ck3Var.g3, 0, E2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void N3(fk3 fk3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof p75) {
            return;
        }
        boolean z = view instanceof ag3;
        if (z) {
            ag3 ag3Var = (ag3) view;
            if (ag3Var.o2) {
                h5(ag3Var.getDialogId(), view);
                return;
            }
        }
        if (d3()) {
            C4(view, i, 0.0f, fk3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof pob)) {
            fk3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = ls2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            ze5 ze5Var = new ze5(l);
            ze5Var.Z = new hi3(this);
            presentFragment(ze5Var);
            return;
        }
        if ((view instanceof fl3) && ((i2 = fk3Var.s) == 7 || i2 == 8)) {
            pk3 pk3Var = (pk3) fk3Var.d.N.get(0);
            if (pk3Var != null && pk3Var.a == 17) {
                tL_chatlists_chatlistUpdates = pk3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                ke7 ke7Var = getMessagesController().N[fk3Var.s - 7];
                if (ke7Var != null) {
                    int i5 = ke7Var.a;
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
                            } else if (((ke7) arrayList2.get(i4)).a == i5) {
                                oy0Var.X1 = ((ke7) arrayList2.get(i4)).b;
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
        } else if (z && !this.actionBar.y() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((ag3) view).Z1;
            hl.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        B4(view, i, fk3Var.d);
    }

    public final void N4(fk3 fk3Var) {
        int i;
        ul4 ul4Var;
        if (fk3Var.getVisibility() != 0) {
            return;
        }
        int i2 = fk3Var.d.w;
        if (fk3Var.s == 0 && x3() && fk3Var.a.getChildCount() == 0 && fk3Var.w == 2) {
            ((e76) fk3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        fk3Var.d.getClass();
        fk3Var.d.Q();
        int b = fk3Var.d.b();
        if (b == 1 && i2 == 1 && fk3Var.d.d(0) == 5) {
            fk3Var.b(true);
        } else {
            fk3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                fk3Var.E.b(i2);
            }
        }
        try {
            ck3 ck3Var = fk3Var.a;
            if (this.Y2 == 0 && this.a3 == 0) {
                ul4Var = fk3Var.x;
            } else {
                ul4Var = null;
            }
            ck3Var.setEmptyView(ul4Var);
        } catch (Exception e) {
            ed4.g(e, true);
        }
        L2(fk3Var);
    }

    public final void O2() {
        ha2 ha2Var = this.A1;
        if (ha2Var != null) {
            ha2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + hl.M(9.0f) + hl.M(7.0f));
        }
    }

    public final void O3() {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).w()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(th7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.q(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (ef7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(ls2.l("destroyAfterSelect", true)));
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
            animatorSet.setInterpolator(v43.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void P2() {
        int i;
        fk3 fk3Var;
        boolean z = true;
        float o3 = o3(true);
        tj3 tj3Var = this.A0;
        if (tj3Var != null) {
            if (tj3Var.getAlpha() == o3) {
                z = false;
            }
            float S1 = hl.S1(0.98f, 1.0f, o3);
            this.A0.setAlpha(o3);
            this.A0.setScaleX(S1);
            this.A0.setScaleY(S1);
            tj3 tj3Var2 = this.A0;
            if (o3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            tj3Var2.setVisibility(i);
            if (z && (fk3Var = this.f0[0]) != null) {
                fk3Var.a.requestLayout();
            }
        }
        n5();
    }

    public final void P3() {
        ef7.s1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    public final void P4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.P4(int):void");
    }

    public final void Q2() {
        int i;
        int i2;
        float f = this.n.e;
        float S1 = hl.S1(0.2f, 1.0f, f);
        pi3 pi3Var = this.E1;
        int i3 = 8;
        if (pi3Var != null) {
            pi3Var.setScaleX(S1);
            this.E1.setScaleY(S1);
            this.E1.setAlpha(f);
            pi3 pi3Var2 = this.E1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            pi3Var2.setVisibility(i2);
        }
        ha2 ha2Var = this.A1;
        if (ha2Var != null) {
            ha2Var.setAlpha(f);
            ha2 ha2Var2 = this.A1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            ha2Var2.setVisibility(i);
            this.A1.getFadeView().setAlpha(f);
            View fadeView = this.A1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Q3(id[] idVarArr) {
        qp2.e(idVarArr, this, this.currentAccount, this.b3);
    }

    public final void Q4(boolean z, boolean z2) {
        int i;
        int i2;
        xi3 xi3Var = this.H3;
        if (xi3Var != null && xi3Var.c()) {
            return;
        }
        if (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.L && !z2 && !this.F0.g()) {
            i2 = -hl.M(81.0f);
        } else {
            i2 = 0;
        }
        fk3[] fk3VarArr = this.f0;
        if (z) {
            my6 my6Var = fk3VarArr[0].r;
            my6Var.b = 1;
            my6Var.k(i, i2, false, false);
            O4();
            return;
        }
        fk3VarArr[0].c.g1(i, i2);
        O4();
    }

    public final void R2() {
        if (this.actionBar == null) {
            return;
        }
        br4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e)));
    }

    public final void R3(id idVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            jt jtVar = new jt(this, j, (byte) 14);
            Pattern pattern = jj.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = wec.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    vsb.X(textView, xrb.j5, null);
                    textView.setTextSize(1, 16.0f);
                    if (xd6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    rb0 rb0Var = new rb0((trb) null);
                    rb0Var.s(hl.M(12.0f));
                    de0 de0Var = new de0(parentActivity);
                    de0Var.setRoundRadius(hl.M(20.0f));
                    if (xd6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(de0Var, rwe.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    se4.x(textView2, xrb.E8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (xd6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(xd6.M0(2131748991, null));
                    boolean z = xd6.a0;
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
                    frameLayout.addView(textView2, rwe.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (xd6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, rwe.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (jfc.B(user)) {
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
                    textView.setText(hl.T2(str));
                    alertDialog$Builder.j(xd6.M0(2131749011, null), new m0(jtVar, (byte) 10));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        jj.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(lq7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void R4(String str, boolean z) {
        j5(true, false, true, false);
        j0a j0aVar = this.Z;
        if (j0aVar != null) {
            j0aVar.b(true);
        }
        sj3 sj3Var = this.Y;
        if (sj3Var != null) {
            sj3Var.r.setText(str);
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
        br4.d(this.h0, irb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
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
        fk3[] fk3VarArr;
        this.d0 = f;
        for (fk3 fk3Var : this.f0) {
            ck3 ck3Var = fk3Var.a;
            for (int i = 0; i < ck3Var.getChildCount(); i++) {
                View childAt = ck3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= fk3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void T2() {
        float f;
        if (qia.r.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        br4.d(this.g0, irb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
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
            fk3 fk3Var = this.f0[0];
            fk3Var.d.H = z;
            if (!z && z2) {
                boolean e0 = fk3Var.a.e0();
                fk3[] fk3VarArr = this.f0;
                if (e0) {
                    fk3VarArr[0].a.post(new dh3(this, (byte) 0));
                } else {
                    fk3VarArr[0].d.f();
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
        br4.d(this.k0, irb.C(f, this.f.e, 1.0f - s3(), 1.0f - this.c.e));
        ui3 ui3Var = this.F0;
        if (ui3Var != null) {
            ui3Var.invalidate();
        }
    }

    public final void U3(int i, jw5 jw5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            jw5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            ak3 ak3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence2 = this.H2;
            ni3 ni3Var = this.D1;
            if (ni3Var != null) {
                charSequence = ni3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            gk3 gk3Var = new gk3(this.arguments);
            gk3Var.E2 = ak3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    gk3Var.F2 = null;
                } else {
                    gk3Var.F2 = arrayList;
                    gk3Var.G2 = null;
                    gk3Var.O2 = false;
                    if (gk3Var.D1 != null) {
                        gk3Var.C2(charSequence);
                    } else {
                        gk3Var.b4 = charSequence;
                    }
                }
            } else if (str != null) {
                gk3Var.X4(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    gk3Var.H2 = null;
                } else {
                    gk3Var.H2 = charSequence2;
                    gk3Var.G2 = null;
                    gk3Var.F2 = null;
                    if (gk3Var.D1 != null) {
                        gk3Var.C2(charSequence);
                    } else {
                        gk3Var.b4 = charSequence;
                    }
                }
            }
            launchActivity.u0(gk3Var, false, true);
        }
    }

    public final void U4(boolean z) {
        fk3 fk3Var;
        if (qia.o() > 1 && oa6.e(32768)) {
            fk3[] fk3VarArr = this.f0;
            if (z) {
                if (fk3VarArr != null && (fk3Var = fk3VarArr[0]) != null) {
                    fk3Var.setLayerType(2, null);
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
            if (fk3VarArr != null) {
                int i = 0;
                while (true) {
                    fk3[] fk3VarArr2 = this.f0;
                    if (i >= fk3VarArr2.length) {
                        break;
                    }
                    fk3 fk3Var2 = fk3VarArr2[i];
                    if (fk3Var2 != null) {
                        fk3Var2.setLayerType(0, null);
                        fk3Var2.setClipChildren(true);
                        fk3Var2.setClipToPadding(true);
                        fk3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            ui3 ui3Var = this.F0;
            if (ui3Var != null) {
                ui3Var.setLayerType(0, null);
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
        xi3 xi3Var;
        tb tbVar;
        tj3 tj3Var;
        boolean z2;
        boolean z3;
        if (!this.s3 && (((xi3Var = this.H3) == null || !xi3Var.c()) && (((tbVar = this.L0) == null || tbVar.getVisibility() != 0) && ((tj3Var = this.A0) == null || !tj3Var.n)))) {
            if (motionEvent.getY() < this.actionBar.getMeasuredHeight() || (this.X && getMessagesController().E3())) {
                return true;
            }
            tj3 tj3Var2 = this.A0;
            if (tj3Var2 != null && tj3Var2.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getFirstTabId()) {
                z2 = false;
            } else {
                z2 = true;
            }
            tj3 tj3Var3 = this.A0;
            if (tj3Var3 != null && tj3Var3.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getLastTabId()) {
                z3 = false;
            } else {
                z3 = true;
            }
            qia.m(this.currentAccount);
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
        br4.d(this.m0, irb.C(this.b.e, 1.0f - s3(), 1.0f - this.c.e, this.d.e));
    }

    public final void V3() {
        ef7.s1(this.currentAccount).j0(null);
    }

    public final void V4(float f) {
        fk3[] fk3VarArr = this.f0;
        int i = 0;
        if (fk3VarArr != null) {
            int paddingTop = fk3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                fk3[] fk3VarArr2 = this.f0;
                if (i2 >= fk3VarArr2.length) {
                    break;
                }
                fk3VarArr2[i2].a.setTopGlowOffset(paddingTop);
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
                zm zmVar = this.G3;
                float f2 = (int) f;
                float f3 = zmVar.f;
                zmVar.h = f2;
                zmVar.setTranslationY(f3 + f2);
                this.G3.setAlpha(xxe.a(currentActionBarHeight, 0.0f, 1.0f));
                zm zmVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                zmVar2.setVisibility(i);
            }
            Z2();
            this.fragmentView.invalidate();
        }
    }

    public final void W2() {
        boolean z;
        tb tbVar;
        if (!this.l2 && ((tbVar = this.L0) == null || tbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        h44 h44Var = this.K3;
        if (h44Var != null) {
            ((ol6) h44Var.b).F.a(z, true);
        }
    }

    public final void W3() {
        if (this.h4.g()) {
            ef7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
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
        if (qia.o() != 0) {
            oa6.e(32768);
        }
        n5();
    }

    @Override
    public final void X(float f, int i) {
        r7 r7Var;
        if (i == 3 && (r7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (qia.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = qu6.d0(this.currentAccount).E;
                    String o0 = PremiumPreviewFragment.o0(2);
                    if (tL_help_premiumPromo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < tL_help_premiumPromo.video_sections.size()) {
                                if (tL_help_premiumPromo.video_sections.get(i2).equals(o0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            zc4.H(this.currentAccount).Y(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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
        R2();
        br4.d(this.l0, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e));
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
            ef7 messagesController = getMessagesController();
            messagesController.j0 = false;
            messagesController.getNotificationCenter().k(lq7.r, Boolean.TRUE);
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
        String M0 = xd6.M0(i, null);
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
        if (i == 103 && gd2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || gd2.t0(chat2)) {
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
                    gk3.this.I4(i, j, chat2, z, z2);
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
        if (qia.o() <= 0) {
            boolean z = g11.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (qia.o() > 1 && oa6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-hl.M(40.0f));
                ui3 ui3Var = this.F0;
                if (ui3Var != null) {
                    ui3Var.setTranslationX(f2);
                }
                sj3 sj3Var = this.Y;
                if (sj3Var != null) {
                    sj3Var.setTranslationX(f2);
                }
                xi3 xi3Var = this.H3;
                if (xi3Var != null && xi3Var.getFragmentView() != null && !this.E) {
                    this.H3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.d4;
            float f4 = (-hl.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            ui3 ui3Var2 = this.F0;
            if (ui3Var2 != null) {
                ui3Var2.setScaleX(f5);
                this.F0.setScaleY(f5);
                this.F0.setTranslationX(f4);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            sj3 sj3Var2 = this.Y;
            if (sj3Var2 != null) {
                sj3Var2.setTranslationX(f4);
                this.Y.setScaleX(f5);
                this.Y.setScaleY(f5);
            }
            xi3 xi3Var2 = this.H3;
            if (xi3Var2 != null && xi3Var2.getFragmentView() != null) {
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
        float a = 1.0f - xxe.a(((-this.O) - q3()) / hl.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.w3, this.h.e);
        float f2 = this.b.e;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - s3()) * a);
        this.Y.setAlpha(max2);
        sj3 sj3Var = this.Y;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        sj3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void Z3() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", wec.h(this.currentAccount).e());
        presentFragment(new cv1(bundle));
    }

    public final void Z4(fk3 fk3Var, float f) {
        int i;
        if (this.U != f) {
            this.U = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            fk3Var.a.setViewsOffset(f);
            ck3 ck3Var = fk3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            ck3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > hl.M(90.0f) && !this.V) {
                ui3 ui3Var = this.F0;
                ValueAnimator valueAnimator = ui3Var.I0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    ui3Var.i(ui3Var.q0, true);
                    this.V = true;
                    getOrCreateStoryViewer().u(new oh3(this, (byte) 0));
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
            float S1 = hl.S1(0.98f, 1.0f, f2);
            this.a0.setScaleX(S1);
            this.a0.setScaleY(S1);
            this.a0.setAlpha(f2);
            vz9 vz9Var = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            vz9Var.setVisibility(i2);
        }
        tmc tmcVar = this.b0;
        fm0 fm0Var = this.s;
        if (tmcVar != null) {
            float f3 = 1.0f - fm0Var.e;
            tmcVar.setAlpha(f3);
            tmc tmcVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            tmcVar2.setVisibility(i);
        }
        vi4 vi4Var = this.c0;
        if (vi4Var != null) {
            float f4 = fm0Var.e;
            vi4Var.setAlpha(f4);
            vi4 vi4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            vi4Var2.setVisibility(i3);
        }
    }

    public final void a4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        qu6 d0 = qu6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new aa7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void a5() {
        getContactsController().B();
        yr yrVar = new yr(getParentActivity(), this.currentAccount, getResourceProvider(), new ie3(this, r1, (byte) 2), new lh3(r1, (byte) 0));
        nx0 i = tn8.i(getParentActivity(), false, 1, getResourceProvider());
        i.O = yrVar;
        i.U0 = (byte) 49;
        i.show();
        nx0[] nx0VarArr = {i};
        i.L(xrb.h5);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.Zk));
        hashSet.add(Integer.valueOf(xrb.Yk));
        hashSet.add(Integer.valueOf(xrb.dl));
        hashSet.add(Integer.valueOf(xrb.cl));
        hashSet.add(Integer.valueOf(xrb.bl));
        hashSet.add(Integer.valueOf(xrb.al));
        hashSet.add(Integer.valueOf(xrb.Ti));
        hashSet.add(Integer.valueOf(xrb.g8));
        hashSet.add(Integer.valueOf(xrb.Ne));
        hashSet.add(Integer.valueOf(xrb.Jj));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.Me));
        hashSet.add(Integer.valueOf(xrb.Le));
        hashSet.add(Integer.valueOf(xrb.Ke));
        hashSet.add(Integer.valueOf(xrb.Je));
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.xj));
        hashSet.add(Integer.valueOf(xrb.T8));
        hashSet.add(Integer.valueOf(xrb.f9));
        hashSet.add(Integer.valueOf(xrb.W8));
        hashSet.add(Integer.valueOf(xrb.V8));
        hashSet.add(Integer.valueOf(xrb.U8));
        hashSet.add(Integer.valueOf(xrb.S9));
        hashSet.add(Integer.valueOf(xrb.R9));
        hashSet.add(Integer.valueOf(xrb.g9));
        hashSet.add(Integer.valueOf(xrb.m9));
        hashSet.add(Integer.valueOf(xrb.Zl));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.e9));
        hashSet.add(Integer.valueOf(xrb.d9));
        hashSet.add(Integer.valueOf(xrb.c9));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.M7));
        hashSet.add(Integer.valueOf(xrb.N7));
        hashSet.add(Integer.valueOf(xrb.h9));
        hashSet.add(Integer.valueOf(xrb.n9));
        hashSet.add(Integer.valueOf(xrb.l9));
        hashSet.add(Integer.valueOf(xrb.Y8));
        hashSet.add(Integer.valueOf(xrb.o9));
        hashSet.add(Integer.valueOf(xrb.j9));
        hashSet.add(Integer.valueOf(xrb.k9));
        hashSet.add(Integer.valueOf(xrb.L7));
        hashSet.add(Integer.valueOf(xrb.b8));
        hashSet.add(Integer.valueOf(xrb.a8));
        hashSet.add(Integer.valueOf(xrb.Z7));
        hashSet.add(Integer.valueOf(xrb.Y7));
        hashSet.add(Integer.valueOf(xrb.X7));
        hashSet.add(Integer.valueOf(xrb.W7));
        hashSet.add(Integer.valueOf(xrb.V7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.K7));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.p6));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.k7));
        hashSet.add(Integer.valueOf(xrb.qk));
        hashSet.add(Integer.valueOf(xrb.Z5));
        hashSet.add(Integer.valueOf(xrb.B9));
        hashSet.add(Integer.valueOf(xrb.z9));
        hashSet.add(Integer.valueOf(xrb.A9));
        hashSet.add(Integer.valueOf(xrb.y9));
        hashSet.add(Integer.valueOf(xrb.x9));
        hashSet.add(Integer.valueOf(xrb.w9));
        hashSet.add(Integer.valueOf(xrb.v9));
        hashSet.add(Integer.valueOf(xrb.u9));
        hashSet.add(Integer.valueOf(xrb.t9));
        hashSet.add(Integer.valueOf(xrb.s9));
        hashSet.add(Integer.valueOf(xrb.r9));
        hashSet.add(Integer.valueOf(xrb.q9));
        hashSet.add(Integer.valueOf(xrb.p9));
        hashSet.add(Integer.valueOf(xrb.i9));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.b9));
        hashSet.add(Integer.valueOf(xrb.a9));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.U9));
        hashSet.add(Integer.valueOf(xrb.T9));
        hashSet.add(Integer.valueOf(xrb.yi));
        hashSet.add(Integer.valueOf(xrb.I5));
        hashSet.add(Integer.valueOf(xrb.E8));
        hashSet.add(Integer.valueOf(xrb.G8));
    }

    public final void b3(boolean z) {
        int i;
        int i2;
        if (this.D0 != null && this.actionBar != null) {
            int i3 = hl.n;
            int measuredHeight = this.actionBar.getMeasuredHeight() + hl.M(this.a);
            if (this.b0 != null) {
                i = hl.M(50.0f);
            } else {
                i = 0;
            }
            int i4 = measuredHeight + i;
            jk3 jk3Var = this.L1;
            if (jk3Var != null) {
                i2 = (int) jk3Var.c(hl.M(7.0f));
            } else {
                i2 = 0;
            }
            int i5 = i4 + i2;
            mj3 mj3Var = this.D0;
            SparseArray sparseArray = mj3Var.h;
            mj3Var.X0 = i5;
            mj3Var.Y0 = i3;
            yz9 yz9Var = mj3Var.b0;
            if (z) {
                yz9Var.t1(0, i5, 0, i3);
            } else {
                yz9Var.setPadding(0, i5, 0, i3);
            }
            mj3Var.P0.j(mj3Var.X0, mj3Var.Y0, z);
            t0a t0aVar = mj3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t0aVar.getLayoutParams();
            int i6 = marginLayoutParams.topMargin;
            int i7 = mj3Var.X0;
            if (i6 != i7 || marginLayoutParams.bottomMargin != mj3Var.Y0) {
                marginLayoutParams.topMargin = i7;
                marginLayoutParams.bottomMargin = mj3Var.Y0;
                t0aVar.requestLayout();
            }
            g1a.R(mj3Var.i0, mj3Var.l0, mj3Var.X0, mj3Var.Y0, z);
            g1a.R(mj3Var.n0, mj3Var.q0, mj3Var.X0, mj3Var.Y0, z);
            g1a.R(mj3Var.u0, mj3Var.x0, mj3Var.X0, mj3Var.Y0, z);
            xm8 xm8Var = mj3Var.s0;
            int i8 = mj3Var.X0;
            int i9 = mj3Var.Y0;
            xm8Var.setClipToPadding(false);
            odc odcVar = xm8Var.c;
            xm8Var.K = z;
            xm8Var.setPadding(0, i8, 0, i9);
            if (z) {
                odcVar.t1(0, i8, 0, i9);
            } else {
                odcVar.setPadding(0, i8, 0, i9);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) odcVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i8;
            marginLayoutParams2.bottomMargin = -i9;
            xm8Var.K = false;
            rz9 rz9Var = mj3Var.J0;
            if (rz9Var != null) {
                rz9Var.b(mj3Var.X0, mj3Var.Y0, z);
            }
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) sparseArray.valueAt(i10);
                if (view instanceof ci4) {
                    ((ci4) view).j(mj3Var.X0, mj3Var.Y0, z);
                }
            }
            for (int i11 = 0; i11 < mj3Var.getChildCount(); i11++) {
                if (mj3Var.getChildAt(i11) instanceof ci4) {
                    ((ci4) mj3Var.getChildAt(i11)).j(mj3Var.X0, mj3Var.Y0, z);
                }
            }
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ef7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new fn0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean b5(defpackage.ag3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.b5(ag3):boolean");
    }

    public final void c3() {
        if (this.L1 != null) {
            float S1 = hl.S1(0.98f, 1.0f, 1.0f);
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
            t1d.a(getParentActivity(), new ft(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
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
        this.V3.addListener(new dj3(this, z, (byte) 1));
        this.V3.start();
    }

    @Override
    public final boolean canBeginSlide() {
        tj3 tj3Var;
        if (!this.H3.c()) {
            if (this.T0 == 3 && (tj3Var = this.A0) != null && tj3Var.getVisibility() == 0 && this.A0.L > 0) {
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
            mj3 mj3Var = this.D0;
            if (mj3Var != null) {
                mj3Var.T();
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
        vsb.l(x10Var, 3, xrb.t8, getResourceProvider());
        vsb.a(x10Var, xrb.z8, getResourceProvider(), true);
        vsb.l(x10Var, 1, xrb.v8, getResourceProvider());
        vsb.b(x10Var, xrb.y8, getResourceProvider(), true);
        if (x10Var.z1 == null) {
            c6 c6Var = new c6(x10Var, x10Var.getContext(), x10Var.K0, x10Var.P0);
            x10Var.z1 = c6Var;
            c6Var.setClipChildren(false);
            x10Var.addView(x10Var.z1);
        }
        x10Var.getAdditionalSubTitleOverlayContainer().setTranslationX(hl.M(4.0f));
        x10Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-hl.M(3.0f));
        if (!this.inPreviewMode && (!hl.P1() || this.Y2 == 0 || E3())) {
            return x10Var;
        }
        x10Var.setOccupyStatusBar(false);
        return x10Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.createView(android.content.Context):android.view.View");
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
            SharedPreferences e1 = ef7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                hl.e3(new dh3(this, (byte) 2), 1000L);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r25, int r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.didReceivedNotification(int, int, java.lang.Object[]):void");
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
        if (hl.P1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.o(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                mj3 mj3Var = this.D0;
                if (mj3Var != null) {
                    mj3Var.e0.Q(this.Y1, tLObject);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.e5():void");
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
        hl.g3(this.parentLayout, "newChatsRow");
    }

    public final void f5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xd6.M0(2131749065, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = hl.T2(xd6.M0(2131749066, null));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    alertDialog$Builder.j(xd6.M0(2131749296, null), new jh3(this, (byte) 5));
                    showDialog(idVar, new fh3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        jw5 jw5Var = this.M0;
        if (jw5Var != null) {
            jw5Var.v();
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
            vsb.s(this.i1, xrb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = xrb.z8;
            vsb.R(imageView2, xrb.f0(getThemedColor(i), 1, -1), null, vsb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new ih3(this, (byte) 5));
            q.addView(this.i1, rwe.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(q.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(hl.o());
        this.j1.setTextColor(getThemedColor(xrb.y8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        q.addView(numberTextView2, rwe.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new e02((byte) 5));
        this.m1 = q.g(100, 2131232301, hl.M(48.0f));
        this.n1 = q.g(104, 2131232264, hl.M(48.0f));
        this.o1 = q.g(107, 2131232059, hl.M(48.0f));
        this.l1 = q.h(102, 2131232116, hl.M(48.0f), xd6.M0(2131751555, null));
        r7 h = q.h(0, 2131231250, hl.M(48.0f), xd6.M0(2131754834, null));
        q.addView(new View(getParentActivity()), rwe.o(5, -1));
        this.s1 = h.e(105, 2131232059, xd6.M0(2131754157, null));
        this.p1 = h.e(108, 2131232301, xd6.M0(2131751410, null));
        this.q1 = h.e(109, 2131232054, xd6.M0(2131750769, null));
        this.r1 = h.e(110, 2131232337, xd6.M0(2131750667, null));
        this.u1 = h.e(101, 2131232223, xd6.M0(2131748427, null));
        this.t1 = h.e(103, 2131232100, xd6.M0(2131752046, null));
        this.v1 = h.e(106, 2131232075, xd6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new nh3(this, (byte) 1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.g5(long, android.view.View):void");
    }

    @Override
    public final um5 getBackButtonState() {
        if (!E3() && !this.H3.f) {
            return um5.b;
        }
        return um5.a;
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
        ofFloat2.addUpdateListener(new gh3(this, (byte) 1));
        this.g4.setInterpolator(v43.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        int i;
        mj3 mj3Var = this.D0;
        if ((mj3Var != null && mj3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.p2 != null) {
            i = 2;
        } else if (!this.n2) {
            i = 1;
        } else {
            i = 0;
        }
        mj3 mj3Var2 = new mj3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new pdd(this, (byte) 29));
        this.D0 = mj3Var2;
        this.glassEngine.c(mj3Var2);
        ((zj3) this.fragmentView).addView(this.D0, this.C0);
        mj3 mj3Var3 = this.D0;
        mj3Var3.e0.V = new oj3(this);
        mj3Var3.l0.setOnItemClickListener(new jh3(this, (byte) 0));
        this.D0.q0.setOnItemClickListener(new jh3(this, (byte) 1));
        this.D0.x0.setOnItemClickListener(new kh3(this, (byte) 0));
        this.D0.q0.setOnItemLongClickListener(new jh3(this, (byte) 2));
        this.D0.b0.setOnItemClickListener(new jh3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new hi3(this));
        this.D0.setFilteredSearchViewDelegate(new jh3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.v4);
    }

    public final void h4() {
        PasskeysActivity.e0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void h5(long j, View view) {
        String str;
        w21 K;
        int i = -this.N3;
        this.N3 = i;
        hl.B3(i, view, null);
        yw0.APP_ERROR.a();
        if (j >= 0) {
            str = jfc.r(ef7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().M3()) {
            K = e31.b0(this).Q(2131624213, 36, hl.T2(xd6.a0(null, null, 2131743407, str)));
        } else {
            K = e31.b0(this).K(2131624213, hl.T2(xd6.a0(null, null, 2131743407, str)), xd6.M0(2131743406, null), new oh3(this, (byte) 3));
        }
        K.j();
    }

    public final void i3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new hj3(this, parentActivity);
                FrameLayout.LayoutParams d = rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((zj3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void i4() {
        ef7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
        p5();
    }

    public final void i5(boolean z) {
        if (this.f0 != null && this.O3 != z) {
            this.O3 = z;
            int i = 0;
            while (true) {
                fk3[] fk3VarArr = this.f0;
                if (i < fk3VarArr.length) {
                    if (z) {
                        fk3VarArr[i].a.setScrollbarFadingEnabled(false);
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
        xi3 xi3Var;
        if (!this.l2 && (xi3Var = this.H3) != null && xi3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (fn2.h(getThemedColor(xrb.d6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final j15 j() {
        return this.r4;
    }

    public final void j3(final long j, final long j2, boolean z, final r3c r3cVar) {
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
                        if (ig3.B(j)) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (X1 != null) {
                                M0 = xd6.M0(2131745316, null);
                                b0 = xd6.b0(this.h2, jfc.r(X1));
                                M02 = xd6.M0(2131745360, null);
                            } else {
                                return;
                            }
                        } else if (ig3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = xd6.M0(2131745316, null);
                                b0 = xd6.b0(this.i2, xd6.M0(2131745621, null));
                                M02 = xd6.M0(2131745360, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.h2 != null) {
                                    M0 = xd6.M0(2131745316, null);
                                    b0 = xd6.b0(this.h2, jfc.r(X12));
                                    M02 = xd6.M0(2131745360, null);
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
                                    M0 = xd6.M0(2131754359, null);
                                    b0 = xd6.b0(this.j2, str);
                                    M02 = xd6.M0(2131754479, null);
                                } else {
                                    M0 = xd6.M0(2131745316, null);
                                    b0 = xd6.b0(this.i2, str);
                                    M02 = xd6.M0(2131745360, null);
                                }
                            } else {
                                return;
                            }
                        }
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        idVar.U = hl.T2(b0);
                        alertDialog$Builder.j(M02, new fd() {
                            @Override
                            public final void u(id idVar2, int i2) {
                                gk3.this.j3(j, j2, false, r3cVar);
                            }
                        });
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        if (showDialog(idVar) == null) {
                            idVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable ef2Var = new ef2(this, j, new n30(this, j, j2, r3cVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        l5(getMessagesController().M0(Long.valueOf(-j)), ef2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = xd6.a0(null, null, 2131754059, jfc.k(X13, true), jfc.k(X14, true));
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.S = a0;
                    idVar2.U = TextUtils.concat(hl.T2(xd6.a0(null, null, 2131754060, jfc.k(X13, true), jfc.k(X14, true))));
                    alertDialog$Builder2.j(xd6.a0("Send", null, 2131745360, new Object[0]), new hu2(ef2Var, (byte) 22));
                    alertDialog$Builder2.g(xd6.a0("Cancel", null, 2131752562, new Object[0]), new bv9((byte) 27));
                    showDialog(idVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(th7.a(j, j2));
                    if (this.E2.q(this, arrayList, null, false, this.L2, this.M2, this.N2, r3cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (ig3.D(j)) {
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
                if (gd2.N(M04) && gd2.w(1, M04)) {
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
            id idVar3 = new id(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new ci3(this, idVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                idVar3.q(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void j4() {
        ef7.s1(this.currentAccount).v4(0L, "PREMIUM_GRACE");
        p5();
    }

    public final void j5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.j5(boolean, boolean, boolean, boolean):void");
    }

    public final void k3(Canvas canvas, int i) {
        zm5 zm5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (zm5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) zm5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void k4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        ef7.s1(this.currentAccount).v4(0L, tL_pendingSuggestion.suggestion);
        p5();
    }

    public final void k5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !qia.w) {
            if (!this.L || this.F0.g()) {
                v4a[] v4aVarArr = new v4a[1];
                TLRPC.User f = wec.h(wec.t0).f();
                xpa titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.F3.f();
                    Drawable drawable = this.F3.f[0];
                    Rect rect = hl.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - hl.M(16.0f);
                    i = hl.M(4.0f) + (rect.centerX() - hl.M(16.0f));
                    zm zmVar = this.G3;
                    if (zmVar != null) {
                        zmVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                yi3 yi3Var = new yi3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), v4aVarArr);
                if (f != null && ig3.g(f.emoji_status) > 0) {
                    yi3Var.setExpireDateHint(ig3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    yi3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof wl) {
                        l = Long.valueOf(((wl) drawable2).h());
                    } else {
                        l = null;
                    }
                    yi3Var.setSelected(l);
                }
                yi3Var.setSaveState(1);
                yi3Var.y(this.F3, titleTextView);
                zi3 zi3Var = new zi3(this, yi3Var);
                this.N0 = zi3Var;
                v4aVarArr[0] = zi3Var;
                zi3Var.showAsDropDown(this.actionBar, hl.M(16.0f), i2, 48);
                v4aVarArr[0].a();
            }
        }
    }

    public final void l3(long j, boolean z) {
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                fk3[] fk3VarArr = this.f0;
                if (i < fk3VarArr.length) {
                    int childCount = fk3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.f0[i].a.getChildAt(i2);
                            if (childAt instanceof ag3) {
                                ag3 ag3Var = (ag3) childAt;
                                if (ag3Var.getDialogId() == j) {
                                    ag3Var.e0(z, true);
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
        ef7.s1(this.currentAccount).v4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        p5();
    }

    public final void l5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.l5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final void m4(nj0 nj0Var) {
        ArrayList arrayList = nj0Var.c;
        if (arrayList.size() == 1) {
            qz4 qz4Var = new qz4(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            qz4Var.b1(true);
            showDialog(qz4Var);
            return;
        }
        ty4.g1(false, nj0Var);
    }

    public final void m5(boolean z) {
        fk3[] fk3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            fk3VarArr = this.f0;
            if (i2 >= fk3VarArr.length) {
                break;
            }
            fk3VarArr[i2].a.F0();
            i2++;
        }
        if (z && fk3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = fk3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().T0().size()) {
            ke7 ke7Var = (ke7) getMessagesController().T0().get(this.f0[c].h);
            boolean d = ke7Var.d();
            fk3[] fk3VarArr2 = this.f0;
            if (d) {
                fk3 fk3Var = fk3VarArr2[c];
                fk3Var.s = this.T0;
                ck3 ck3Var = fk3Var.a;
                int i4 = ck3.C3;
                ck3Var.G1();
            } else {
                if (fk3VarArr2[c ^ 1].s == 7) {
                    fk3VarArr2[c].s = 8;
                } else {
                    fk3VarArr2[c].s = 7;
                }
                fk3VarArr2[c].a.setScrollEnabled(true);
                ef7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                ke7[] ke7VarArr = messagesController.N;
                ke7 ke7Var2 = ke7VarArr[c2];
                if (ke7Var2 != ke7Var) {
                    ke7VarArr[c2] = ke7Var;
                    int i5 = c2 ^ 1;
                    if (ke7VarArr[i5] == ke7Var) {
                        ke7VarArr[i5] = null;
                    }
                    if (ke7VarArr[c2] == null) {
                        if (ke7Var2 != null) {
                            ke7Var2.k.clear();
                            ke7Var2.l.clear();
                        }
                    } else {
                        messagesController.h5(null);
                    }
                }
            }
            fk3[] fk3VarArr3 = this.f0;
            if (fk3VarArr3.length > 1) {
                fk3VarArr3[1].F = ke7Var.p;
            }
            fk3 fk3Var2 = fk3VarArr3[c];
            ki3 ki3Var = fk3Var2.d;
            ki3Var.h = fk3Var2.s;
            ki3Var.f();
            fk3 fk3Var3 = this.f0[c];
            gi3 gi3Var = fk3Var3.c;
            if (fk3Var3.s == 0 && x3() && this.f0[c].w == 2) {
                i = 1;
            }
            gi3Var.g1(i, (int) this.O);
            L2(this.f0[c]);
        }
    }

    public final java.util.ArrayList n3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.n3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void n4() {
        pj0 a = pj0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        nj0 nj0Var = a.c;
        if (nj0Var != null && !set.contains(nj0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = ef7.s1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            lq7.f(i).k(lq7.j5, new Object[0]);
        }
        ef7.s1(this.currentAccount).v4(0L, "BIRTHDAY_CONTACTS_TODAY");
        p5();
        w21 G = e31.b0(this).G(2131624034, 4, xd6.M0(2131753315, null));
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
        vz9 vz9Var = this.a0;
        if (vz9Var != null && vz9Var.getVisibility() != 8) {
            f = this.a0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.L) {
            f2 = hl.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.L;
        float f11 = this.O;
        float f12 = this.z1;
        if (z) {
            f3 = (f * f12) + se4.A(1.0f, f12, f2, f11);
            f4 = this.z3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.z3;
        }
        float f13 = f3 + f4 + this.U;
        sj3 sj3Var = this.Y;
        if (sj3Var != null && sj3Var.getVisibility() == 0) {
            f5 = this.Y.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = hl.M(4.0f) * f5;
        tj3 tj3Var = this.A0;
        if (tj3Var != null) {
            tj3Var.setTranslationY(f13 - M);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + hl.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        jk3 jk3Var = this.L1;
        if (jk3Var != null) {
            float f14 = f6 - M;
            int i2 = -hl.M(3.0f);
            if (this.b0 == null) {
                i = hl.M(44.0f);
            } else {
                i = 0;
            }
            jk3Var.setTranslationY(hl.S1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        ik3 ik3Var = this.M1;
        if (ik3Var != null) {
            ik3Var.setTranslationY(f13 - M);
            float V1 = hl.V1(Math.min(f9, f7), hl.M(7.0f), hl.M(50.0f));
            ik3 ik3Var2 = this.M1;
            float min = Math.min(hl.M(40.0f), (f10 + f8) - V1);
            Matrix matrix = ik3Var2.b;
            if (ik3Var2.e != V1 || ik3Var2.f != min) {
                ik3Var2.e = V1;
                ik3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, V1);
                LinearGradient linearGradient = ik3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                ik3Var2.invalidate();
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
            w21 I = e31.b0(this).I(2131624034, xd6.M0(2131746577, null), xd6.M0(2131746576, null));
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
                String M0 = xd6.M0(2131746573, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131746574, null);
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                showDialog(idVar);
                return;
            }
            return;
        }
        ls2.u(null, 2131743526, e31.b0(this), 2131624012, 36);
    }

    public final void o5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.o5(boolean):void");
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
                mj3 mj3Var = this.D0;
                if (mj3Var != null) {
                    mj3Var.T();
                    return false;
                }
            }
        } else {
            jw5 jw5Var = this.M0;
            if (jw5Var != null) {
                if (z) {
                    jw5Var.v();
                    this.M0 = null;
                    return false;
                }
            } else {
                tj3 tj3Var = this.A0;
                if (tj3Var != null && tj3Var.n) {
                    if (z) {
                        tj3Var.setIsEditing(false);
                        c5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.y()) {
                        if (z) {
                            mj3 mj3Var2 = this.D0;
                            if (mj3Var2 != null && mj3Var2.getVisibility() == 0) {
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
                        tj3 tj3Var2 = this.A0;
                        if (tj3Var2 != null && tj3Var2.getVisibility() == 0 && !this.j3) {
                            tj3 tj3Var3 = this.A0;
                            if (!tj3Var3.Q && !this.o3) {
                                ArrayList arrayList = tj3Var3.h;
                                if (!arrayList.isEmpty() && tj3Var3.M != ((eh4) arrayList.get(0)).a) {
                                    if (z) {
                                        tj3 tj3Var4 = this.A0;
                                        ArrayList arrayList2 = tj3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            tj3Var4.i((eh4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        ni3 ni3Var = this.D1;
                        if (ni3Var != null && ni3Var.U0()) {
                            if (z) {
                                this.D1.N0(true);
                            }
                        } else {
                            ui3 ui3Var = this.F0;
                            if (ui3Var.P == 0 && ui3Var.T.K0() != 0) {
                                ui3Var.h.B0(0);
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
        tj3 tj3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.o(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                mj3 mj3Var = this.D0;
                if (mj3Var != null) {
                    mj3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (tj3Var = this.A0) != null && tj3Var.getVisibility() == 0 && this.r.f) {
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
        W2();
        this.s0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        ni5 ni5Var;
        super.onBecomeFullyVisible();
        if (E3()) {
            SharedPreferences e1 = ef7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = n3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                ef7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                a5();
            }
        }
        if (this.s0 && !this.t0 && (ni5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            ni5Var.w();
        }
        hl.e3(new oh3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        jw5 jw5Var = this.M0;
        if (jw5Var != null) {
            jw5Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        id idVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (idVar = this.V1) != null && dialog == idVar && getParentActivity() != null) {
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
            this.W1 = ef7.f1().getBoolean("askAboutContacts", true);
            qia.t();
        }
        lq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new nca(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.g(lq7.l4);
            if (!this.n2) {
                this.L3.g(lq7.L4);
                this.L3.g(lq7.D4);
                this.L3.b(lq7.Q2);
                this.L3.b(lq7.d2);
            }
            nca ncaVar = this.L3;
            ncaVar.b(lq7.r);
            ncaVar.b(lq7.N2);
            ncaVar.b(lq7.O2);
            ncaVar.b(lq7.P2);
            ncaVar.b(2);
            ncaVar.b(lq7.Y);
            ncaVar.b(lq7.N);
            ncaVar.b(lq7.H2);
            ncaVar.b(lq7.h0);
            ncaVar.b(lq7.f0);
            ncaVar.b(lq7.I);
            ncaVar.b(lq7.J);
            ncaVar.b(lq7.L);
            ncaVar.b(lq7.P0);
            ncaVar.b(lq7.s0);
            ncaVar.b(lq7.t5);
            ncaVar.b(lq7.S0);
            ncaVar.b(lq7.T1);
            ncaVar.b(lq7.e5);
            ncaVar.b(lq7.J2);
            ncaVar.b(lq7.d0);
            ncaVar.b(lq7.s1);
            ncaVar.b(lq7.b5);
            ncaVar.b(lq7.c5);
            ncaVar.b(lq7.M);
            ncaVar.b(lq7.p5);
            ncaVar.b(lq7.i5);
            this.L3.g(lq7.n0);
        }
        nca ncaVar2 = this.L3;
        ncaVar2.b(lq7.v);
        ncaVar2.b(lq7.V4);
        ncaVar2.b(lq7.d5);
        ncaVar2.b(lq7.T);
        ncaVar2.b(lq7.O4);
        ncaVar2.b(lq7.w5);
        ncaVar2.b(lq7.y5);
        ncaVar2.b(lq7.a3);
        ncaVar2.b(lq7.e3);
        ncaVar2.b(lq7.j5);
        ncaVar2.b(lq7.z3);
        ncaVar2.b(lq7.B3);
        ncaVar2.b(lq7.V5);
        ncaVar2.b(lq7.W5);
        ncaVar2.b(lq7.R3);
        ncaVar2.b(lq7.S3);
        if (this.T0 == 0) {
            this.L3.b(lq7.C5);
            this.L3.b(lq7.P1);
        }
        w4(getAccountInstance());
        z9b O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new d9b(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            p93 p93Var = this.X3;
            if (p93Var.getParent() != null) {
                ((ViewGroup) p93Var.getParent()).removeView(p93Var);
            }
            this.X3 = null;
        }
        if (E3()) {
            z9b O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            ex9 F1 = getMessagesController().F1();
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new ye(a, (byte) 3));
            }
        }
        if (this.X) {
            i = hl.M(72.0f);
        } else {
            i = 0;
        }
        this.o4 = i;
        if (this.X) {
            i2 = hl.M(64.0f);
        }
        this.p4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        hl.r(this.T3);
        hl.r(this.Q3);
        this.P3.A();
        super.onFragmentDestroy();
        nca ncaVar = this.L3;
        if (ncaVar != null) {
            ncaVar.a();
            this.L3 = null;
        }
        ni3 ni3Var = this.D1;
        if (ni3Var != null) {
            ni3Var.g1();
        }
        lia liaVar = this.I2;
        if (liaVar != null) {
            liaVar.j();
        }
        ie3 ie3Var = this.J2;
        if (ie3Var != null) {
            hl.r(ie3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = tz4.l1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            ni3 ni3Var = this.D1;
            int i = 0;
            if (ni3Var != null && ni3Var.U0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    fk3[] fk3VarArr = this.f0;
                    if (i >= fk3VarArr.length) {
                        break;
                    }
                    fk3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(0.0f);
                    w21 w21Var = this.q3;
                    if (w21Var != null) {
                        w21Var.l();
                    }
                }
                mj3 mj3Var = this.D0;
                if (mj3Var != null) {
                    mj3Var.setTranslationY(this.J0);
                    return;
                }
                return;
            }
            while (true) {
                fk3[] fk3VarArr2 = this.f0;
                if (i >= fk3VarArr2.length) {
                    break;
                }
                fk3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(f);
                w21 w21Var2 = this.q3;
                if (w21Var2 != null) {
                    w21Var2.l();
                }
            }
            mj3 mj3Var2 = this.D0;
            if (mj3Var2 != null) {
                mj3Var2.setTranslationY(this.K0 + this.J0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        hl.r(this.Q3);
        this.P3.A();
        w21 w21Var = this.T;
        if (w21Var != null) {
            w21Var.b();
            this.T = null;
        }
        xi3 xi3Var = this.H3;
        if (xi3Var != null) {
            xi3Var.r = true;
            ej3 ej3Var = xi3Var.a;
            if (ej3Var != null) {
                ej3Var.onPause();
            }
        }
        jw5 jw5Var = this.M0;
        if (jw5Var != null) {
            jw5Var.v();
        }
        ni3 ni3Var = this.D1;
        if (ni3Var != null) {
            ni3Var.i1();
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
            fk3[] fk3VarArr = this.f0;
            if (i < fk3VarArr.length) {
                fk3VarArr[i].d.getClass();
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
                                ls7.n(this.currentAccount).Y();
                                break;
                            } else {
                                ur7.E0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                lp5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                hl.d3(new oh3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = ef7.f1().edit();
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
        gk3 gk3Var;
        fk3 fk3Var;
        ki3 ki3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        z0a z0aVar;
        tb tbVar;
        super.onResume();
        v4();
        ui3 ui3Var = this.F0;
        char c = 0;
        if (ui3Var != null) {
            ArrayList arrayList = ui3Var.y;
            z9b z9bVar = ui3Var.s;
            z9bVar.k(z9bVar.g);
            z9bVar.k(z9bVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = z9bVar.x(((yg3) arrayList.get(i)).c);
                if (x != null) {
                    z9bVar.Z(x);
                }
            }
        }
        xi3 xi3Var = this.H3;
        if (xi3Var != null) {
            xi3Var.r = false;
            ej3 ej3Var = xi3Var.a;
            if (ej3Var != null) {
                ej3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                fk3[] fk3VarArr = this.f0;
                if (i2 >= fk3VarArr.length) {
                    break;
                }
                fk3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().h5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    fk3[] fk3VarArr2 = this.f0;
                    if (i3 >= fk3VarArr2.length) {
                        break;
                    }
                    fk3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        E5(-1, false);
        ni3 ni3Var = this.D1;
        if (ni3Var != null) {
            ni3Var.j1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        mj3 mj3Var = this.D0;
        if (mj3Var != null && (z0aVar = mj3Var.e0) != null) {
            z0aVar.f();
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
                gk3Var = this;
                gv2 gv2Var = new gv2(gk3Var, z4, z2, z3, parentActivity);
                if (gk3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                hl.e3(gv2Var, j);
            } else {
                gk3Var = this;
            }
        } else {
            gk3Var = this;
            if (!gk3Var.n2 && gk3Var.Y2 == 0 && gk3Var.a3 == 0 && x7f.b() && !x7f.a()) {
                if (gk3Var.getParentActivity() != null) {
                    if (!ef7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gk3Var.getParentActivity());
                        int i5 = xrb.L5;
                        alertDialog$Builder.l(2131624118, 72, gk3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, gk3Var.getResourceProvider());
                        String M0 = xd6.M0(2131747017, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.U = M0;
                        alertDialog$Builder.j(xd6.M0(2131747019, null), new jh3(gk3Var, (byte) 8));
                        alertDialog$Builder.g(xd6.M0(2131751729, null), new pa3((byte) 17));
                        gk3Var.showDialog(idVar);
                    }
                } else {
                    return;
                }
            } else if (gk3Var.Y2 == 0 && gk3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (gk3Var.getParentActivity() != null) {
                    if (!ef7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gk3Var.getParentActivity());
                        int i6 = xrb.L5;
                        alertDialog$Builder2.l(2131624118, 72, gk3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, gk3Var.getResourceProvider());
                        String M02 = xd6.M0(2131747033, null);
                        id idVar2 = alertDialog$Builder2.a;
                        idVar2.U = M02;
                        alertDialog$Builder2.j(xd6.M0(2131747019, null), new jh3(gk3Var, (byte) 9));
                        alertDialog$Builder2.g(xd6.M0(2131751729, null), new pa3((byte) 18));
                        gk3Var.showDialog(idVar2);
                    }
                } else {
                    return;
                }
            }
        }
        gk3Var.d5();
        if (gk3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                fk3[] fk3VarArr3 = gk3Var.f0;
                if (i7 >= fk3VarArr3.length) {
                    break;
                }
                fk3 fk3Var2 = fk3VarArr3[i7];
                if (fk3Var2.s == 0 && fk3Var2.w == 2 && fk3Var2.c.K0() == 0 && gk3Var.x3()) {
                    gk3Var.f0[i7].c.g1(1, (int) gk3Var.O);
                }
                fk3[] fk3VarArr4 = gk3Var.f0;
                if (i7 == 0) {
                    fk3VarArr4[i7].d.getClass();
                } else {
                    fk3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        gk3Var.f5();
        gk3Var.setBulletinDelegate(new s10(gk3Var, (byte) 9));
        if (gk3Var.s3) {
            hl.W2(gk3Var.getParentActivity(), gk3Var.classGuid);
        }
        gk3Var.F5(0, false);
        gk3Var.v5(false, true);
        gk3Var.D5(false);
        gk3Var.M2();
        gk3Var.W2();
        if (gk3Var.A0 != null && (fk3Var = gk3Var.f0[0]) != null && (ki3Var = fk3Var.d) != null) {
            int i8 = ki3Var.h;
            if (i8 == 7 || i8 == 8) {
                ke7[] ke7VarArr = gk3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                ke7 ke7Var = ke7VarArr[c];
                if (ke7Var != null) {
                    gk3Var.A0.k(ke7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (qia.o() <= 0) {
            boolean z2 = g11.a;
        } else if (this.f4 && this.g4 == null) {
            Y4(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(xrb.d6));
            G2();
            q5();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tb tbVar;
        gk3 gk3Var;
        xi3 xi3Var = this.H3;
        if (xi3Var != null && xi3Var.c()) {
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
        if (!z && (gk3Var = this.Z2) != null) {
            gk3Var.removeSelfFromStack();
        }
        W2();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        xi3 xi3Var = this.H3;
        if (xi3Var != null && xi3Var.c()) {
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
        W2();
    }

    public final int p3() {
        if (this.L) {
            return hl.M(48.0f) + hl.M(81.0f);
        }
        return hl.M(48.0f);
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
        ef7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        p5();
    }

    public final void p5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.p5():void");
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
                fk3[] fk3VarArr = this.f0;
                if (i >= fk3VarArr.length) {
                    break;
                }
                fk3VarArr[i].d.getClass();
                i++;
            }
        }
        ni5 ni5Var = this.q0;
        if (ni5Var != null) {
            ni5Var.f(true);
        }
        ni5 ni5Var2 = this.r0;
        if (ni5Var2 != null) {
            ni5Var2.f(true);
        }
        w21.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return hl.M(81.0f);
        }
        return 0;
    }

    public final void q4() {
        ef7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        p5();
        w21 K = e31.b0(this).K(2131623982, xd6.M0(2131753699, null), xd6.M0(2131745215, null), new dh3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void q5() {
        yz9 yz9Var;
        ck3 ck3Var;
        boolean z;
        int i;
        try {
            ni3 ni3Var = this.D1;
            if (ni3Var != null && ni3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(xrb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(xrb.y8));
            }
            tj3 tj3Var = this.A0;
            int i2 = 0;
            if (tj3Var != null && (tj3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.y()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = xrb.xi;
                } else {
                    i = xrb.K8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.L(getThemedColor(xrb.Q8), false);
                    this.actionBar.L(getThemedColor(xrb.R8), true);
                }
                if (this.actionBar.y()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(xrb.d6));
                }
                w5();
            }
            if (this.f0 != null) {
                while (true) {
                    fk3[] fk3VarArr = this.f0;
                    if (i2 >= fk3VarArr.length) {
                        break;
                    }
                    fk3 fk3Var = fk3VarArr[i2];
                    if (fk3Var != null && (ck3Var = fk3Var.a) != null) {
                        ck3Var.setGlowColor(getThemedColor(xrb.d6));
                    }
                    i2++;
                }
            }
            mj3 mj3Var = this.D0;
            if (mj3Var != null && (yz9Var = mj3Var.b0) != null) {
                yz9Var.setGlowColor(getThemedColor(xrb.d6));
            }
            pi3 pi3Var = this.E1;
            if (pi3Var != null) {
                pi3Var.setScrimViewBackgroundColor(getThemedColor(xrb.d6));
            }
            ni5 ni5Var = this.q0;
            if (ni5Var != null) {
                ni5Var.i(getThemedColor(xrb.wj));
            }
            ni5 ni5Var2 = this.r0;
            if (ni5Var2 != null) {
                ni5Var2.i(getThemedColor(xrb.wj));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final ke7 r3(fk3 fk3Var) {
        char c;
        if (fk3Var != null) {
            int i = fk3Var.s;
            if (i == 7 || i == 8) {
                ke7[] ke7VarArr = getMessagesController().N;
                if (fk3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return ke7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void r4() {
        ef7.s1(this.currentAccount).v4(0L, "PREMIUM_CHRISTMAS");
        p5();
        w21 G = e31.b0(this).G(2131624034, 4, xd6.M0(2131753315, null));
        G.j = 5000;
        G.j();
    }

    public final void r5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.r5(boolean, boolean):void");
    }

    public final float s3() {
        xi3 xi3Var = this.H3;
        if (xi3Var != null && xi3Var.c()) {
            return this.H3.e;
        }
        return 0.0f;
    }

    public final void s4() {
        ef7.s1(this.currentAccount).v4(0L, "PREMIUM_RESTORE");
        p5();
    }

    public final void s5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.s5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        ui3 ui3Var = this.F0;
        if (ui3Var != null) {
            if (this.H0 && !z) {
                ui3Var.setVisibility(0);
            } else {
                ui3Var.setVisibility(8);
            }
        }
        u5(true);
        p5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final float t3() {
        return -hl.V1(this.b.e, hl.M(4.0f), hl.M(48.0f));
    }

    public final void t4() {
        String str;
        ef7 s1 = ef7.s1(this.currentAccount);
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
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.setTranslationY(f);
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.setTranslationY(f - hl.M(52.0f));
            ni5 ni5Var = this.q0;
            if (ni5Var != null) {
                ni5Var.setTranslationY(f - hl.M(52.0f));
            }
        }
    }

    @Override
    public final void u() {
        Q4(true, true);
    }

    public final z9b u3() {
        return getMessagesController().O1();
    }

    public final void u4() {
        ef7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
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
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.e(z2, z);
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.e(z2, z);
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
            zj3 zj3Var = (zj3) this.fragmentView;
            zj3Var.removeView(undoViewArr[0]);
            zj3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void v4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.v4():void");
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
                        if (getFileLoader().T(((a77) getDownloadController().H.get(i2)).S0())) {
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
                a8Var.setSubtext(xd6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final ke7 w3() {
        fk3[] fk3VarArr = this.f0;
        if (fk3VarArr != null && fk3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (ke7) T0.get(i);
            }
        }
        return null;
    }

    public final void w5() {
        int i;
        int i2;
        if (this.u3 && this.actionBar != null) {
            if (this.Y2 == 0 && this.a3 == 0) {
                i = xrb.v8;
            } else {
                i = xrb.O8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = xrb.y8;
            aVar.H(fn2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.H(fn2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = xrb.t8;
            } else {
                i2 = xrb.N8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.G(fn2.f(this.z1, themedColor2, getThemedColor(xrb.z8)), false);
        }
    }

    public final boolean x3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            ef7 messagesController = getMessagesController();
            messagesController.getClass();
            if (qia.m1 && messagesController.R.f(2305843009213693953L) != null) {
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
        if ((!this.actionBar.y() || this.actionBar.z(null)) && G4(this.f0[0], dialog)) {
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
            ef7 messagesController = getMessagesController();
            uh7 messagesStorage = messagesController.getMessagesStorage();
            hc7 hc7Var = new hc7(messagesController, j2);
            gp3 gp3Var = messagesStorage.a;
            ef2 ef2Var = new ef2(messagesStorage, j2, hc7Var, (byte) 5);
            j2 = j2;
            gp3Var.c(ef2Var);
        }
        getMessagesController().w3(j2, 0L);
        ef7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void x5() {
        lia liaVar;
        int i;
        ni3 ni3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (ni3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            y5();
            if (arrayList.isEmpty()) {
                if (this.T0 == 3 && this.h2 == null) {
                    i = 2131750527;
                } else {
                    i = 2131745389;
                }
                String M0 = xd6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.N(M0, true, 350L, v43.h);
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
                    if (!this.c4 && (liaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = xd6.M0(2131745149, null);
                        liaVar.j();
                        liaVar.G = M02;
                        ((xpa) liaVar.a[0].f).l(M02, false);
                        q0a q0aVar = new q0a(liaVar, (byte) 21);
                        liaVar.H = q0aVar;
                        hl.e3(q0aVar, 1000L);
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
                        M1 = ig3.j(getMessagesController().P2(longValue));
                    }
                    j += M1;
                }
                this.E1.i(i2, j, true);
                this.D1.K2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(xd6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.N(xd6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, v43.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk3.y4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void y5() {
        lia liaVar = this.I2;
        if (liaVar != null) {
            int i = this.currentAccount;
            liaVar.h(i);
            liaVar.d = wec.h(k5.a(i).a).e();
            ArrayList arrayList = liaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            kw3 kw3Var = liaVar.a[0];
            if (liaVar.b == 1) {
                ((xpa) kw3Var.e).l(liaVar.c(kw3Var), false);
            }
        }
    }

    @Override
    public final j15 z() {
        return this.s4;
    }

    public final boolean z2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof ag3) {
                ((ag3) view).e0(false, true);
            } else if (view instanceof qy8) {
                ((qy8) view).y(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof ag3) {
            ((ag3) view).e0(true, true);
        } else if (view instanceof qy8) {
            ((qy8) view).y(true, true);
        }
        return true;
    }

    public final void z3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.x();
        this.K2.clear();
        gd0 gd0Var = this.g1;
        if (gd0Var != null) {
            gd0Var.c(true, 0.0f);
        }
        tj3 tj3Var = this.A0;
        if (tj3Var != null) {
            tj3Var.c(xrb.K8, xrb.I8, xrb.J8, xrb.L8, xrb.d6);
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
            fk3[] fk3VarArr = this.f0;
            if (i2 >= fk3VarArr.length) {
                break;
            }
            fk3 fk3Var = fk3VarArr[i2];
            if (fk3Var != null) {
                fk3Var.a.L0(true);
            }
            i2++;
        }
        if (this.L) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, hl.M(i + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new sh3(this, max, (byte) 1));
        this.x3.addListener(new gj3(this, max, (byte) 0));
        this.x3.setInterpolator(v43.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                ke7 ke7Var = (ke7) arrayList.get(i3);
                qg4.y0(ke7Var, ke7Var.g, ke7Var.b, ke7Var.c, ke7Var.n, ke7Var.m, ke7Var.h, ke7Var.i, ke7Var.j, false, false, true, true, false, this, null);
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
                fk3[] fk3VarArr2 = this.f0;
                if (i4 >= fk3VarArr2.length) {
                    break;
                }
                fk3VarArr2[i4].d.I = z2;
                i4++;
            }
        }
        int i5 = ef7.s5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        F5(196608 | i6, true);
    }

    public final boolean z4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !jfc.B(user) && !jfc.z(user)) {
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
                a77 a77Var = (a77) obj;
                if (a77Var.F0() != null && a77Var.F0().size >= 157286400) {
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
            a77 a77Var2 = (a77) obj2;
            if (a77Var2.F0() != null && a77Var2.F0().size >= 157286400) {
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
