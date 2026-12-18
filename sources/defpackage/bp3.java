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
public class bp3 extends e implements r18, us4, df4, hv6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final il3 K4 = new il3((byte) 1);
    public static float L4;
    public s12 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final jn0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final jn0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public tm3 C4;
    public po3 D0;
    public dd2 D1;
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
    public io3 G0;
    public jn3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public e0b H0;
    public ln3 H1;
    public vo3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public qn3 I0;
    public t7 I1;
    public ArrayList I2;
    public pm I3;
    public boolean J;
    public cp3 J0;
    public final TextPaint J1;
    public String J2;
    public zn J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public hn3 K1;
    public CharSequence K2;
    public tn3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public cwa L2;
    public final in3 L3;
    public ValueAnimator M;
    public float M0;
    public hn3 M1;
    public gj3 M2;
    public final in3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public kn4 N3;
    public boolean O;
    public wb O0;
    public ep3 O1;
    public boolean O2;
    public zpa O3;
    public boolean P;
    public y56 P0;
    public dp3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public vn3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public aq3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public vrc S1;
    public int S2;
    public final zpa S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final lm3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public as2 V1;
    public int V2;
    public boolean V3;
    public w41 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final lm3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public ee Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public v98 a1;
    public boolean a2;
    public boolean a3;
    public ed3 a4;
    public final fo0 b;
    public oo3 b0;
    public yk3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final fo0 c;
    public ida c0;
    public yk3 c1;
    public TLObject c2;
    public bp3 c3;
    public ArrayList c4;
    public final fo0 d;
    public vca d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final fo0 e;
    public o3d e0;
    public boolean e1;
    public int e2;
    public TLRPC.Chat e3;
    public CharSequence e4;
    public final fo0 f;
    public jp4 f0;
    public final ArrayList f1;
    public boolean f2;
    public TLRPC.ChatFull f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public xf0 g3;
    public float g4;
    public final fo0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public ld0 h3;
    public boolean h4;
    public ap3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public t7 j0;
    public af0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public t7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public fz5 k4;
    public ew3 l0;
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
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public w41 n4;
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
    public final fo0 r;
    public cd9 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final fo0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public pr5 t0;
    public c8 t1;
    public String t2;
    public w41 t3;
    public int t4;
    public pr5 u0;
    public c8 u1;
    public final rr7 u2;
    public final ro u3;
    public final jw3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final ca5 v4;
    public final kod w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final ca5 w4;
    public boolean x;
    public sx4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final y95 x4;
    public int y;
    public sx4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final jn0 y4;
    public f71 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final jn0 z4;

    public bp3(Bundle bundle) {
        super(bundle);
        byte b;
        jn0 jn0Var;
        jn0 jn0Var2;
        jn0 jn0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        i83 i83Var = i83.h;
        this.b = new fo0(1, this, i83Var, 350L, false);
        this.c = new fo0(2, this, i83Var, 350L, false);
        this.d = new fo0(3, this, i83Var, 350L, false);
        this.e = new fo0(4, this, i83Var, 350L, false);
        this.f = new fo0(5, this, i83Var, 350L, false);
        this.h = new fo0(6, this, i83Var, 350L, false);
        this.n = new fo0(7, this, i83Var, 350L, false);
        this.r = new fo0(8, this, i83Var, 350L, false);
        this.s = new fo0(9, this, i83Var, 350L, false);
        this.w = new kod(new lm3(this, (byte) 7));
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
        this.u3 = new ro((int[]) null);
        this.L3 = new in3(this, (byte) 0);
        this.M3 = new in3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = qh4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new zpa(new au3((byte) 27), (HashSet) hashMap.get(Integer.valueOf(i2)), new ue(i2, (byte) 5));
        this.T3 = new lm3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new lm3(this, (byte) 9);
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
        y95 d = this.glassEngine.d(new hm3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            jw3 jw3Var = new jw3(false);
            this.u4 = jw3Var;
            ca5 ca5Var = new ca5(d);
            this.w4 = ca5Var;
            ca5Var.f = d;
            ca5Var.d = jw3Var;
            ca5Var.e = -2;
            ca5 ca5Var2 = new ca5(null);
            this.v4 = ca5Var2;
            ca5Var2.f = d;
            ca5Var2.d = jw3Var;
            ca5Var2.e = -3;
            jn0Var2 = new jn0(ca5Var, ca5Var, ca5Var);
            this.A4 = jn0Var2;
            jn0Var2.k = true;
            if (fk6.e(262144)) {
                M = cm.M(8.0f);
            } else {
                M = cm.M(48.0f);
            }
            jn0Var2.d = M;
            jn0Var2.e = M;
            jn0Var = new jn0(ca5Var2, ca5Var2, ca5Var2);
            this.y4 = jn0Var;
            jn0Var.k = true;
            int M2 = cm.M(48.0f);
            jn0Var.d = M2;
            jn0Var.e = M2;
            jn0Var3 = new jn0(ca5Var2, ca5Var2, ca5Var2);
            this.z4 = jn0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            jn0Var = new jn0(d, d, d);
            this.y4 = jn0Var;
            jn0Var2 = new jn0(d, d, d);
            this.A4 = jn0Var2;
            jn0Var3 = new jn0(d, d, d);
            this.z4 = jn0Var3;
        }
        jn0 jn0Var4 = new jn0(d, d, d);
        this.B4 = jn0Var4;
        b95 b95Var = this.glassEngine;
        jn0Var2.j = b95Var;
        jn0Var.j = b95Var;
        jn0Var3.j = b95Var;
        jn0Var4.j = b95Var;
    }

    public static void F4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = J4;
        if (!zArr[i]) {
            ep7 s1 = ep7.s1(i);
            if (s1.p2 == 0 && !s1.getUserConfig().W) {
                SharedPreferences sharedPreferences = ep7.s1(s1.currentAccount).c4;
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
                s1.p2 = 4;
                for (int i2 = 0; i2 < 3; i2++) {
                    TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                    if (i2 == 0) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                    } else if (i2 == 1) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                    } else {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                    }
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new ik7(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new pj7(s1, (byte) 7));
            }
            if (!s1.getUserConfig().X && !s1.q2) {
                s1.q2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new pj7(s1, (byte) 13));
            }
            s1.d3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.z3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.z3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new pj7(s1, (byte) 6));
            }
            s1.o3(0, ztc.h(i).f(), false);
            gz2.r(i).f();
            l47.d0(i).w(false);
            cm.g3(new pi3(k5Var, (byte) 4), 200L);
            Iterator it = s1.E3.iterator();
            while (it.hasNext()) {
                l47.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public static void J3(zw1 zw1Var, ug7 ug7Var) {
        CharSequence charSequence;
        if (ug7Var != null && ug7Var.v2()) {
            try {
                if (!TextUtils.isEmpty(ug7Var.z)) {
                    charSequence = ug7Var.z;
                } else {
                    charSequence = ug7Var.v;
                }
                CharSequence y1 = cm.y1(charSequence, ug7Var.a2, null);
                if (y1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) y1;
                    bw4[] bw4VarArr = (bw4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bw4.class);
                    if (bw4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(bw4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(bw4VarArr[0]);
                        for (int i = 1; i < bw4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(bw4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(bw4VarArr[i]);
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
                        zw1Var.Rb(ug7Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public static yk3 u3(ap3 ap3Var) {
        xo3 xo3Var = ap3Var.a;
        for (int i = 0; i < xo3Var.getChildCount(); i++) {
            View childAt = xo3Var.getChildAt(i);
            if (childAt instanceof yk3) {
                yk3 yk3Var = (yk3) childAt;
                if (yk3Var.V()) {
                    return yk3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        tn3 tn3Var = this.K3;
        if (tn3Var != null && tn3Var.c()) {
            return this.K3.e;
        }
        return 0.0f;
    }

    public final void A4() {
        ep7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        z5();
        w41 G = d51.b0(this).G(2131624048, 4, on6.M0(2131753317, null));
        G.j = 5000;
        G.j();
    }

    public final void A5() {
        mca mcaVar;
        xo3 xo3Var;
        boolean z;
        int i;
        try {
            jn3 jn3Var = this.G1;
            if (jn3Var != null && jn3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(j6c.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(j6c.s8));
            }
            po3 po3Var = this.D0;
            int i2 = 0;
            if (po3Var != null && (po3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.B()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.D0.getSelectorDrawable();
                if (z) {
                    i = j6c.pi;
                } else {
                    i = j6c.E8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.D0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.O(getThemedColor(j6c.K8), false);
                    this.actionBar.O(getThemedColor(j6c.L8), true);
                }
                if (this.actionBar.B()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(j6c.X5));
                }
                G5();
            }
            if (this.i0 != null) {
                while (true) {
                    ap3[] ap3VarArr = this.i0;
                    if (i2 >= ap3VarArr.length) {
                        break;
                    }
                    ap3 ap3Var = ap3VarArr[i2];
                    if (ap3Var != null && (xo3Var = ap3Var.a) != null) {
                        xo3Var.setGlowColor(getThemedColor(j6c.X5));
                    }
                    i2++;
                }
            }
            io3 io3Var = this.G0;
            if (io3Var != null && (mcaVar = io3Var.e0) != null) {
                mcaVar.setGlowColor(getThemedColor(j6c.X5));
            }
            ln3 ln3Var = this.H1;
            if (ln3Var != null) {
                ln3Var.setScrimViewBackgroundColor(getThemedColor(j6c.X5));
            }
            pr5 pr5Var = this.t0;
            if (pr5Var != null) {
                pr5Var.i(getThemedColor(j6c.oj));
            }
            pr5 pr5Var2 = this.u0;
            if (pr5Var2 != null) {
                pr5Var2.i(getThemedColor(j6c.oj));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final float B3() {
        return -cm.X1(this.b.e, cm.M(4.0f), cm.M(48.0f));
    }

    public final void B4() {
        ep7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        z5();
    }

    public final void B5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.B5(boolean, boolean):void");
    }

    public final vnb C3() {
        return getMessagesController().O1();
    }

    public final void C4() {
        String str;
        ep7 s1 = ep7.s1(this.currentAccount);
        if (this.F3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        s1.w4(0L, str);
        z5();
    }

    public final void C5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.C5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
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
            uo3 uo3Var = (uo3) this.fragmentView;
            uo3Var.removeView(undoViewArr[0]);
            uo3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void D4() {
        ep7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        z5();
    }

    public final void D5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        sx4 sx4Var = this.x0;
        if (sx4Var != null) {
            sx4Var.setTranslationY(f);
        }
        sx4 sx4Var2 = this.y0;
        if (sx4Var2 != null) {
            sx4Var2.setTranslationY(f - cm.M(52.0f));
            pr5 pr5Var = this.t0;
            if (pr5Var != null) {
                pr5Var.setTranslationY(f - cm.M(52.0f));
            }
        }
    }

    @Override
    public final ca5 E() {
        return this.w4;
    }

    public final ko7 E3() {
        ap3[] ap3VarArr = this.i0;
        if (ap3VarArr != null && ap3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (ko7) T0.get(i);
            }
        }
        return null;
    }

    public final void E4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.E4():void");
    }

    public final void E5(boolean z) {
        boolean z2;
        boolean z3 = this.q2;
        if ((!z3 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && ((!this.o2 || z3) && !this.d4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        sx4 sx4Var = this.x0;
        if (sx4Var != null) {
            sx4Var.e(z2, z);
        }
        sx4 sx4Var2 = this.y0;
        if (sx4Var2 != null) {
            sx4Var2.e(z2, z);
        }
    }

    public final boolean F3() {
        if (!this.q2 && this.W0 == 0 && this.d3 == 0 && this.b3 == 0) {
            ep7 messagesController = getMessagesController();
            messagesController.getClass();
            if (hwa.m1 && messagesController.W.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void F5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.r0 != null) {
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().K.size()) {
                        if (getFileLoader().U(((ug7) getDownloadController().K.get(i2)).T0())) {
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
                        i = 2131748290;
                    } else {
                        i = 2131748289;
                    }
                } else {
                    i = 2131748288;
                }
                c8Var.setSubtext(on6.M0(i, null));
                this.r0.b(z5, z4, z);
            }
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
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j2);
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
                G4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        if ((!this.actionBar.B() || this.actionBar.C(null)) && P4(this.i0[0], dialog)) {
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
                    } else if (((TLRPC.Dialog) this.W1.get(i3)).id == j2) {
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
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            ep7 messagesController = getMessagesController();
            sr7 messagesStorage = messagesController.getMessagesStorage();
            fm7 fm7Var = new fm7(messagesController, j2);
            iu3 iu3Var = messagesStorage.a;
            ei2 ei2Var = new ei2(messagesStorage, j2, fm7Var, (byte) 5);
            j2 = j2;
            iu3Var.b(ei2Var);
        }
        getMessagesController().w3(j2, 0L);
        ep7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        int i;
        int i2;
        if (this.x3 && this.actionBar != null) {
            if (this.b3 == 0 && this.d3 == 0) {
                i = j6c.p8;
            } else {
                i = j6c.I8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = j6c.s8;
            aVar.J(lq2.f(this.C1, themedColor, getThemedColor(i3)), false);
            this.actionBar.J(lq2.f(this.C1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.b3 == 0 && this.d3 == 0) {
                i2 = j6c.n8;
            } else {
                i2 = j6c.H8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.I(lq2.f(this.C1, themedColor2, getThemedColor(j6c.t8)), false);
        }
    }

    @Override
    public final List H() {
        return Arrays.asList(new ts4(on6.M0(2131751607, null)), new ts4(on6.M0(2131752035, null), new bm3(this, (byte) 28)), new ts4(on6.M0(2131751608, null), new bm3(this, (byte) 29)));
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof yk3) {
                ((yk3) view).b0(false, true);
            } else if (view instanceof cb9) {
                ((cb9) view).w(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof yk3) {
            ((yk3) view).b0(true, true);
        } else if (view instanceof cb9) {
            ((cb9) view).w(true, true);
        }
        return true;
    }

    public final void H3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.A();
        this.N2.clear();
        af0 af0Var = this.j1;
        if (af0Var != null) {
            af0Var.c(true, 0.0f);
        }
        po3 po3Var = this.D0;
        if (po3Var != null) {
            po3Var.c(j6c.E8, j6c.C8, j6c.D8, j6c.F8, j6c.X5);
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
            ap3[] ap3VarArr = this.i0;
            if (i2 >= ap3VarArr.length) {
                break;
            }
            ap3 ap3Var = ap3VarArr[i2];
            if (ap3Var != null) {
                ap3Var.a.O0(true);
            }
            i2++;
        }
        if (this.O) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, cm.M(i + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new pm3(this, max, (byte) 1));
        this.A3.addListener(new co3(this, max, (byte) 0));
        this.A3.setInterpolator(i83.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                ko7 ko7Var = (ko7) arrayList.get(i3);
                bn4.H0(ko7Var, ko7Var.g, ko7Var.b, ko7Var.c, ko7Var.n, ko7Var.m, ko7Var.h, ko7Var.i, ko7Var.j, false, false, true, true, false, this, null);
                i3++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.e1) {
            getMessagesController().y4(this.b3, 0L, null);
            z2 = 0;
            this.e1 = false;
        } else {
            z2 = 0;
        }
        y5(true);
        if (this.i0 != null) {
            int i4 = z2;
            while (true) {
                ap3[] ap3VarArr2 = this.i0;
                if (i4 >= ap3VarArr2.length) {
                    break;
                }
                ap3VarArr2[i4].d.L = z2;
                i4++;
            }
        }
        int i5 = ep7.z5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        P5(196608 | i6, true);
    }

    public final boolean H4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.H4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void H5() {
        cwa cwaVar;
        int i;
        jn3 jn3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (jn3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            I5();
            if (arrayList.isEmpty()) {
                if (this.W0 == 3 && this.k2 == null) {
                    i = 2131750529;
                } else {
                    i = 2131745267;
                }
                String M0 = on6.M0(i, null);
                boolean z = this.Z3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.Q(M0, true, 350L, i83.h);
                }
                if (this.G1.getTag() != null) {
                    this.G1.Q0(false, false, false);
                    this.G1.V();
                    this.G1.setTag(null);
                    this.fragmentView.requestLayout();
                }
            } else {
                if (this.G1.getTag() == null) {
                    if (!G3() && this.J2 == null) {
                        this.G1.setFieldText("");
                    }
                    this.G1.setTag(1);
                    if (!this.f4 && (cwaVar = this.L2) != null) {
                        this.f4 = true;
                        String M02 = on6.M0(2131745027, null);
                        cwaVar.j();
                        cwaVar.J = M02;
                        ((t3b) cwaVar.a[0].f).l(M02, false);
                        cla claVar = new cla(cwaVar, (byte) 11);
                        cwaVar.K = claVar;
                        cm.g3(claVar, 1000L);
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
                    long M1 = getMessagesController().M1(longValue);
                    if (M1 <= 0 && longValue > 0) {
                        M1 = gl3.j(getMessagesController().P2(longValue));
                    }
                    j += M1;
                }
                this.H1.i(i2, j, true);
                this.G1.K2();
                boolean z2 = this.Z3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(on6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.Q(on6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, i83.h);
                }
            }
            this.Z3 = arrayList.isEmpty();
        } else if (this.W0 == 10) {
            I3(arrayList.isEmpty());
        }
    }

    public final void I2(hp4 hp4Var) {
        io3 io3Var;
        if (this.v3 && (io3Var = this.G0) != null) {
            ArrayList arrayList = io3Var.G0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (hp4Var.b((hp4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(hp4Var);
            oo3 oo3Var = this.b0;
            ArrayList arrayList2 = oo3Var.K;
            arrayList2.add(hp4Var);
            oo3Var.N = arrayList2.size() - 1;
            oo3Var.f();
            this.b0.r.getText().clear();
            C5(true, null, null, false, true);
        }
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (!z || !this.g2) {
            this.d4 = z;
            E5(true);
            if (z) {
                pr5 pr5Var = this.t0;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                pr5 pr5Var2 = this.u0;
                if (pr5Var2 != null) {
                    pr5Var2.f(true);
                }
            }
        }
    }

    public final boolean I4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (user != null && !muc.B(user) && !muc.z(user)) {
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

    public final void I5() {
        cwa cwaVar = this.L2;
        if (cwaVar != null) {
            int i = this.currentAccount;
            cwaVar.h(i);
            cwaVar.d = ztc.h(k5.a(i).a).e();
            ArrayList arrayList = cwaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            v14 v14Var = cwaVar.a[0];
            if (cwaVar.b == 1) {
                ((t3b) v14Var.e).l(cwaVar.c(v14Var), false);
            }
        }
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && e38.y0(parentActivity)) {
                if (z) {
                    showDialog(new e38(parentActivity, !uhf.a(), new mm3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ee eeVar = ek.v(parentActivity, new am3(this, (byte) 1)).a;
                    this.Y1 = eeVar;
                    showDialog(eeVar);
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
            } else if ((i <= 28 || g31.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
        jz0 i4 = wz8.i(getParentActivity(), false, 1, null);
        if (getMessagesStorage().P != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131232229;
        } else {
            i = 0;
        }
        if (hwa.m1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = on6.M0(2131748364, null);
        } else {
            str = null;
        }
        if (hwa.m1) {
            i3 = 2131746852;
        } else {
            i3 = 2131749009;
        }
        CharSequence[] charSequenceArr = {str, on6.M0(i3, null)};
        i40 i40Var = new i40(this, (byte) 1);
        i4.O = charSequenceArr;
        i4.P = iArr;
        i4.N = i40Var;
        showDialog(i4);
    }

    public final void J5(boolean z) {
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
                ug7 ug7Var = (ug7) obj;
                if (ug7Var.F0() != null && ug7Var.F0().size >= 157286400) {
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
            ug7 ug7Var2 = (ug7) obj2;
            if (ug7Var2.F0() != null && ug7Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void K2(CharSequence charSequence) {
        int i;
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                cwa cwaVar = new cwa(getParentActivity(), getResourceProvider());
                this.L2 = cwaVar;
                cwaVar.setLayoutClickListener(new gm3(this, (byte) 11));
                this.L2.setOnModeChangeListener(new hm3(this, (byte) 11));
                jn3 jn3Var = this.G1;
                cwa cwaVar2 = this.L2;
                if (cwaVar2 == null) {
                    jn3Var.getClass();
                } else {
                    jn3Var.y2 = cwaVar2;
                    jn3Var.addView(cwaVar2, 0, zdf.e(-1, 48, 51));
                    jn3Var.Y3 = false;
                    jn3Var.T();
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
                    cwa cwaVar3 = this.L2;
                    cwaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        cwaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        cwa cwaVar4 = this.L2;
                        cwaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            cwaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            jn3 jn3Var2 = this.G1;
            if (G3()) {
                i = 2131754447;
            } else {
                i = 2131745060;
            }
            jn3Var2.setOverrideHint(on6.M0(i, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.o2(false, false);
            }
            I5();
        }
    }

    public final void K3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.K3(int):void");
    }

    public final void K4(android.view.View r27, int r28, defpackage.an9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.K4(android.view.View, int, an9):void");
    }

    public final void K5(TLRPC.User user, boolean z) {
        pm pmVar;
        f6c f6cVar;
        qn3 qn3Var = this.I0;
        pm pmVar2 = null;
        if (qn3Var != null && (pmVar = qn3Var.e0) != null && qn3Var.u0 != null) {
            Long i = muc.i(user);
            if (i != null) {
                pmVar.j(i.longValue(), z);
                pmVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    ep7.s1(qn3Var.f);
                    if (ep7.F2(user)) {
                        if (qn3Var.R0 == null) {
                            qn3Var.R0 = qn3Var.getContext().getResources().getDrawable(2131232321).mutate();
                            qn3Var.R0 = new qm(cm.M(18.0f), cm.M(18.0f), qn3Var.R0);
                        }
                        Drawable drawable = qn3Var.R0;
                        int i2 = j6c.ii;
                        bp3 bp3Var = qn3Var.i0;
                        if (bp3Var != null) {
                            f6cVar = bp3Var.getResourceProvider();
                        } else {
                            f6cVar = null;
                        }
                        m7c.x(qn3Var, drawable, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
                        pmVar.g(qn3Var.R0, z);
                        pmVar.m(false, z);
                    }
                }
                pmVar.g(null, z);
                pmVar.m(false, z);
            }
            pmVar.k(Integer.valueOf(qn3Var.f(j6c.ii)));
            qn3Var.d0.invalidate();
        }
        if (this.I3 != null && this.actionBar != null) {
            Long i3 = muc.i(user);
            this.G3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.I3.j(i3.longValue(), z);
                this.I3.m(z2, z);
                if (z2) {
                    this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new gm3(this, (byte) 1));
                iia.r(this.currentAccount);
            } else {
                if (user != null) {
                    ep7.s1(this.currentAccount);
                    if (ep7.F2(user)) {
                        if (this.P3 == null) {
                            this.P3 = getParentActivity().getResources().getDrawable(2131232321).mutate();
                            this.P3 = new qm(cm.M(18.0f), cm.M(18.0f), this.P3);
                        }
                        Drawable drawable2 = this.P3;
                        int themedColor = getThemedColor(j6c.ii);
                        this.H4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.I3.g(this.P3, z);
                        this.I3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new gm3(this, (byte) 2));
                        iia.r(this.currentAccount);
                    }
                }
                this.I3.g(null, z);
                this.I3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            pm pmVar3 = this.I3;
            int i4 = j6c.ii;
            pmVar3.k(Integer.valueOf(getThemedColor(i4)));
            zn znVar = this.J3;
            if (znVar != null) {
                znVar.setColor(getThemedColor(i4));
            }
            vn3 vn3Var = this.Q0;
            if (vn3Var != null && (vn3Var.getContentView() instanceof iia)) {
                t3b titleTextView = this.actionBar.getTitleTextView();
                iia iiaVar = (iia) this.Q0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    pm pmVar4 = this.I3;
                    if (rightDrawable == pmVar4) {
                        pmVar2 = pmVar4;
                    }
                }
                iiaVar.x(pmVar2, titleTextView);
            }
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            oo3 oo3Var = this.b0;
            fo0 fo0Var = this.b;
            oo3Var.setBlurredBackgroundVisibility(fo0Var.e);
            float a = l7f.a(fo0Var.e);
            xf0 xf0Var = this.g3;
            if (xf0Var != null) {
                xf0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                xf0 xf0Var2 = this.g3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                xf0Var2.setVisibility(i3);
            }
            if (this.z0 != null) {
                float U1 = cm.U1(0.9f, 1.0f, a);
                this.z0.setScaleX(U1);
                this.z0.setScaleY(U1);
                this.z0.setAlpha(a);
                f71 f71Var = this.z0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                f71Var.setVisibility(i2);
                this.A0.setAlpha(a);
                s12 s12Var = this.A0;
                if (i5 > 0) {
                    i4 = 0;
                }
                s12Var.setVisibility(i4);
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
                    sb.append(on6.M0(2131745505, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = gl3.k(i2, longValue);
                    } else {
                        r = gl3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return on6.a0(null, null, 2131745037, sb.toString());
        }
        return on6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, an9 an9Var) {
        wda wdaVar;
        long j;
        wda wdaVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof aq3) && an9Var.d(i) != 21) {
            if (!this.actionBar.B() && !cm.R1() && !this.q2 && (view instanceof yk3)) {
                yk3 yk3Var = (yk3) view;
                if (!getMessagesController().v2(yk3Var.getDialogId()) && !this.K3.c() && yk3Var.Y(f)) {
                    return k5(yk3Var);
                }
            }
            tn3 tn3Var = this.K3;
            if (tn3Var == null || !tn3Var.c()) {
                io3 io3Var = this.G0;
                boolean z = true;
                if (io3Var != null && an9Var == (wdaVar2 = io3Var.h0)) {
                    Object I = wdaVar2.I(i);
                    io3 io3Var2 = this.G0;
                    if (!io3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = on6.M0(2131752013, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                eeVar.X = on6.a0("ClearSearchSingleChatAlertText", null, 2131752012, lw4.i(this.currentAccount, chat, false));
                            } else {
                                eeVar.X = on6.a0("ClearSearchSingleChatAlertText", null, 2131752012, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                eeVar.X = on6.a0("ClearSearchSingleChatAlertText", null, 2131752012, on6.M0(2131745505, null));
                            } else {
                                eeVar.X = on6.a0("ClearSearchSingleUserAlertText", null, 2131752010, gz2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            eeVar.X = on6.a0("ClearSearchSingleUserAlertText", null, 2131752010, gz2.m(0, X1.first_name, X1.last_name));
                            E = gl3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(on6.M0(2131752014, null), new o22(this, E, (byte) 1));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        showDialog(eeVar);
                        TextView textView = (TextView) eeVar.d(-1);
                        if (textView != null) {
                            m7c.X(textView, j6c.k7, getResourceProvider());
                        }
                        return true;
                    }
                    io3Var = io3Var2;
                }
                if (io3Var != null && an9Var == (wdaVar = io3Var.h0)) {
                    if (this.q2) {
                        K4(view, i, an9Var);
                        return false;
                    }
                    if ((view instanceof cb9) && !wdaVar.N(i)) {
                        j = ((cb9) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        p5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((mp3) an9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && Q5(dialog.id)) {
                                if (this.W0 == 1 && l3() && this.r2 && getMessagesController().v2(dialog.id)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -dialog.id);
                                    bundle.putBoolean("for_select", true);
                                    bundle.putBoolean("forward_to", true);
                                    if (this.W0 != 1) {
                                        z = false;
                                    }
                                    bundle.putBoolean("bot_share_to", z);
                                    bundle.putBoolean("quote", this.S0);
                                    bundle.putBoolean("reply_to", this.R0);
                                    lic licVar = new lic(bundle);
                                    licVar.P0 = this;
                                    presentFragment(licVar);
                                    return false;
                                }
                                H2(dialog.id, view);
                                H5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            J4(view);
                            return false;
                        } else if (!this.actionBar.B() || !P3(dialog)) {
                            p5(dialog.id, view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void L5() {
        pr5 pr5Var;
        boolean l5 = getMessagesController().l5();
        if (this.U3 != l5) {
            D5();
            if (!this.U3 && l5 && (pr5Var = this.t0) != null) {
                pr5Var.x();
            }
            this.U3 = l5;
        }
        sx4 sx4Var = this.x0;
        if (sx4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            sx4Var.setImageResource(2131231203);
            this.x0.setContentDescription(on6.M0(2131751313, null));
            return;
        }
        sx4Var.setImageResource(2131231112);
        this.x0.setContentDescription(on6.M0(2131747945, null));
    }

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + cm.M(9.0f) + cm.M(7.0f) + cm.M(2.0f));
        }
        int i = (this.d3 > 0L ? 1 : (this.d3 == 0L ? 0 : -1));
        int i2 = this.p4;
        if (i != 0) {
            return cm.M(72.0f) + i2;
        }
        return i2 + this.r4;
    }

    public final boolean M3() {
        if (this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().l2()) {
            return true;
        }
        return false;
    }

    public final void M4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (ztc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new a43((byte) 12));
        y56 K = y56.K(this, view);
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
                int i3 = j6c.c6;
                Drawable V = j6c.V(getThemedColor(i3), 0, 0);
                i7c M = m7c.M(i3);
                f6c resourceProvider = getResourceProvider();
                linearLayout.setBackground(V);
                m7c.j(linearLayout, V, null, M, resourceProvider);
                TLRPC.User f = ztc.h(intValue).f();
                ld0 ld0Var = new ld0((f6c) null);
                ld0Var.q(f);
                no3 no3Var = new no3(this, getParentActivity(), z);
                linearLayout.addView(no3Var, zdf.t(34, 34, 16, 12, 0, 0, 0));
                xf0 xf0Var = new xf0(getParentActivity());
                if (z) {
                    xf0Var.setScaleX(0.833f);
                    xf0Var.setScaleY(0.833f);
                }
                xf0Var.setRoundRadius(cm.M(16.0f));
                xf0Var.getImageReceiver().d = intValue;
                xf0Var.g(f, ld0Var);
                no3Var.addView(xf0Var, zdf.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                m7c.X(textView, j6c.d5, getResourceProvider());
                textView.setText(muc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, zdf.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ve(this, intValue, K, (byte) 7));
                K.r(linearLayout, zdf.o(230, 48));
            }
        }
        ShapeDrawable Y = j6c.Y(cm.M(24.0f), getThemedColor(j6c.X5));
        Y.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
        K.G.set(-cm.M(4.0f), -cm.M(4.0f), -cm.M(4.0f), -cm.M(4.0f));
        K.Z(Y);
        K.d0(0.0f, -cm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        float i3 = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        qn3 qn3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i3;
        qn3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.O && !this.Q) {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-cm.M(81.0f))) - cm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                qn3 qn3Var2 = this.I0;
                qn3Var2.setClipTop((int) (cm.m - qn3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.R) / cm.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (!this.O && this.Q) {
                this.I0.setTranslationY((-cm.M(81.0f)) - cm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            } else {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - cm.M(8.0f));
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
            aVar.getTitlesContainer().setPivotY(cm.m);
            this.actionBar.getTitlesContainer().setPivotX(cm.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-cm.M(30.0f));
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

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (M0 != null && !dg2.l(M0)) {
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
            ((bi9) ((ld0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.k4 == null) {
            fz5 fz5Var = new fz5(0, true, true);
            this.k4 = fz5Var;
            fz5Var.L = true;
            fz5Var.a = this;
            fz5Var.b = new mo3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(ztc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ztc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        d42 d42Var = this.k4.c;
        if (d42Var != null) {
            d42Var.N();
        }
        fz5 fz5Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        fz5Var2.n(z, new bm3(this, (byte) 5), new dm3(this, (byte) 0), 0);
    }

    public final void N5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        vnb C3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.I0 != null && this.M == null) {
            tn3 tn3Var = this.K3;
            if ((tn3Var == null || !tn3Var.c()) && !this.v3 && (aVar = this.actionBar) != null && !aVar.B() && !this.q2) {
                qtb qtbVar = qtb.K2;
                int i2 = 0;
                if ((qtbVar != null && qtbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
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
                    qn3 qn3Var = this.I0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    qn3Var.p(z, z5);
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
                        ofFloat.addUpdateListener(new wf0(this, (byte) 3));
                        this.N.addListener(new bk2(this, (byte) 11));
                        this.N.setDuration(200L);
                        this.N.setInterpolator(i83.f);
                        this.N.start();
                    } else {
                        qn3 qn3Var2 = this.I0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        qn3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new ho3(this, f5, z3, f3));
                        this.M.addListener(new zn3(this, z3, (byte) 2));
                        this.M.setDuration(200L);
                        this.M.setInterpolator(i83.f);
                        this.M.start();
                        return;
                    }
                    this.O = z3;
                    qn3 qn3Var3 = this.I0;
                    if ((z3 || this.P) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    qn3Var3.setVisibility(i3);
                    if (!z3) {
                        e5(0.0f);
                    } else {
                        this.D3 = -cm.M(81.0f);
                        e5(-x3());
                    }
                    while (true) {
                        ap3[] ap3VarArr = this.i0;
                        if (i2 >= ap3VarArr.length) {
                            break;
                        }
                        ap3 ap3Var = ap3VarArr[i2];
                        if (ap3Var != null) {
                            ap3Var.a.requestLayout();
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

    public final void O2() {
        int themedColor;
        az8 az8Var;
        fn3 fn3Var;
        wda wdaVar;
        a7c a7cVar;
        io3 io3Var = this.G0;
        if (io3Var != null && (wdaVar = io3Var.h0) != null && (a7cVar = wdaVar.o0) != null) {
            int childCount = a7cVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a7cVar.getChildAt(i);
                if (childAt instanceof jr5) {
                    jr5 jr5Var = (jr5) childAt;
                    ld0 ld0Var = jr5Var.c;
                    boolean D = gl3.D(jr5Var.f);
                    int i2 = jr5Var.h;
                    if (D) {
                        TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(jr5Var.f));
                        jr5Var.e = X1;
                        ld0Var.q(X1);
                    } else {
                        ld0Var.p(ep7.s1(i2).M0(Long.valueOf(-jr5Var.f)));
                        jr5Var.e = null;
                    }
                    jr5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                ap3[] ap3VarArr = this.i0;
                if (i3 >= ap3VarArr.length) {
                    break;
                }
                ap3 ap3Var = ap3VarArr[i3];
                if (ap3Var != null && (fn3Var = ap3Var.n) != null) {
                    fn3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.K(getThemedColor(j6c.A8), true);
            this.actionBar.M(getThemedColor(j6c.y8), false, true);
            this.actionBar.M(getThemedColor(j6c.z8), true, true);
            this.actionBar.N(getThemedColor(j6c.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(j6c.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            pm pmVar = this.I3;
            if (pmVar != null) {
                pmVar.k(Integer.valueOf(themedColor2));
            }
            zn znVar = this.J3;
            if (znVar != null) {
                znVar.setColor(themedColor2);
            }
        }
        aq3 aq3Var = this.R1;
        if (aq3Var != null) {
            j6c.F1(aq3Var.getBackground(), j6c.v0(null, j6c.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(j6c.p8));
        }
        jn3 jn3Var = this.G1;
        if (jn3Var != null) {
            jn3Var.updateColors();
        }
        po3 po3Var = this.D0;
        if (po3Var != null) {
            hn0 hn0Var = po3Var.J0;
            if (hn0Var != null) {
                hn0Var.updateColors();
            }
            iq0 iq0Var = po3Var.D0;
            if (iq0Var != null) {
                iq0Var.e();
            }
            po3Var.invalidate();
        }
        jp4 jp4Var = this.f0;
        if (jp4Var != null) {
            jp4Var.updateColors();
        }
        io3 io3Var2 = this.G0;
        if (io3Var2 != null && (az8Var = io3Var2.v0) != null) {
            az8Var.c();
        }
        o3d o3dVar = this.e0;
        if (o3dVar != null) {
            o3dVar.updateColors();
        }
        vca vcaVar = this.d0;
        if (vcaVar != null) {
            vcaVar.updateColors();
        }
        if (this.O0 != null) {
            int o = lq2.o(getThemedColor(j6c.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.O0;
            if (z) {
                if (((ColorDrawable) wbVar.getForeground()).getColor() != o) {
                    ((ColorDrawable) this.O0.getForeground()).setColor(o);
                }
            } else {
                wbVar.setForeground(new ColorDrawable(o));
            }
        }
        sx4 sx4Var = this.x0;
        if (sx4Var != null) {
            sx4Var.updateColors();
        }
        sx4 sx4Var2 = this.y0;
        if (sx4Var2 != null) {
            sx4Var2.updateColors();
        }
        int i4 = j6c.X5;
        this.x4.a(getThemedColor(i4));
        ep3 ep3Var = this.O1;
        if (ep3Var != null) {
            ep3Var.updateColors();
        }
        dp3 dp3Var = this.P1;
        if (dp3Var != null) {
            dp3Var.setColor(j6c.v0(null, i4, false));
        }
        hn3 hn3Var = this.M1;
        if (hn3Var != null) {
            hn3Var.updateColors();
        }
        hn3 hn3Var2 = this.K1;
        if (hn3Var2 != null) {
            hn3Var2.updateColors();
        }
        G5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        qn3 qn3Var = this.I0;
        if (qn3Var != null) {
            qn3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(j6c.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        oo3 oo3Var = this.b0;
        if (oo3Var != null) {
            oo3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!muc.w(X1)) {
            return false;
        }
        ArrayList l = ep7.s1(this.currentAccount).m4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !ep7.s1(this.currentAccount).m4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void O4() {
        if (!this.U3) {
            pr5 pr5Var = this.u0;
            if (pr5Var != null) {
                if (pr5Var.c0) {
                    return;
                }
                cm.E2(pr5Var);
            }
            SpannableStringBuilder Q2 = cm.Q2(on6.N0("StoriesPremiumHint2").replace('\n', ' '), j6c.pj, 0, new lm3(this, (byte) 16), null);
            pr5 pr5Var2 = new pr5(getParentActivity(), 2);
            pr5Var2.s(8.0f);
            pr5Var2.d = 8000L;
            pr5Var2.j(true);
            pr5Var2.r(true);
            pr5Var2.h = cm.q.x - cm.M(148.0f);
            pr5Var2.v(Q2);
            pr5Var2.p(1.0f, -40.0f);
            pr5Var2.i(getThemedColor(j6c.oj));
            this.u0 = pr5Var2;
            pr5Var2.setTranslationY((-this.p4) - this.r4);
            ((ViewGroup) this.fragmentView).addView(this.u0, zdf.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.u0.x();
            return;
        }
        pr5 pr5Var3 = this.t0;
        if (pr5Var3 != null) {
            pr5Var3.f(true);
        }
        zy n = ep7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new ig6(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        qtb D = qtb.D(getParentActivity(), this.currentAccount);
        D.y = new kn3(this);
        D.R(null);
    }

    public final void O5(int i, boolean z) {
        boolean z2;
        if (this.D0 != null && this.W0 == 0 && !this.q2) {
            this.X3 = i;
            ko7 E3 = E3();
            this.X3 = -1;
            boolean z3 = false;
            if (E3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(E3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            po3 po3Var = this.D0;
            if (z && po3Var.getVisibility() == 0) {
                z3 = true;
            }
            po3Var.m(z2, z3);
        }
    }

    public final void P2() {
        cm.g3(new bm3(this, (byte) 7), 300L);
    }

    public final boolean P3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.i0[0].s;
            ko7 ko7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.B() || this.actionBar.C(null))) {
                ko7[] ko7VarArr = getMessagesController().Q;
                if (this.i0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                ko7Var = ko7VarArr[c];
            }
            if (ko7Var != null) {
                if (ko7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean P4(ap3 ap3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (ap3Var != null && dialog != null) {
            if (!getMessagesController().u4.containsKey(Long.valueOf(dialog.id))) {
                if (S3(ap3Var)) {
                    return true;
                }
                ko7 z3 = z3(ap3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = ep7.z5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (gl3.B(j) && (a1 = ep7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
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

    public final void P5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.P5(int, boolean):void");
    }

    public final boolean Q2(ap3 ap3Var) {
        if (!this.K3.c()) {
            int i = (int) (-this.R);
            int x3 = x3();
            int y3 = y3();
            if (i != 0 && i != x3 && i != y3 && ap3Var.a.canScrollVertically(-1)) {
                if (y3 < i && i < x3) {
                    int M = cm.M(48.0f);
                    int i2 = i - y3;
                    int i3 = M / 2;
                    lq lqVar = ap3Var.b;
                    if (i2 < i3) {
                        lqVar.z(-i2);
                        return true;
                    }
                    lqVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.z3 != 1.0f) {
                    f = Utilities.i((-this.R) / cm.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.I0.F0 ? 1 : (f == this.I0.F0 ? 0 : -1));
                lq lqVar2 = ap3Var.b;
                if (i4 < 0) {
                    lqVar2.z(-i);
                    return true;
                }
                lqVar2.z(y3 - i);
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
            ep7 messagesController = getMessagesController();
            ko7[] ko7VarArr = getMessagesController().Q;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.u2(ko7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(ap3 ap3Var) {
        if (ap3Var == null) {
            return false;
        }
        if (S3(ap3Var)) {
            return true;
        }
        ko7 z3 = z3(ap3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = ep7.z5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q5(long j) {
        TLRPC.Chat M0;
        jn3 jn3Var;
        if ((this.X0 <= 1 && ((jn3Var = this.G1) == null || jn3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !gl3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || dg2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        ek.r0(this, on6.M0(2131744908, null), on6.M0(2131744900, null), null);
        return false;
    }

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 != 15 && i2 != 16 && this.m2 == null && this.x2) {
            if (gl3.y(j)) {
                long j2 = -j;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                if (dg2.T(M0) && !M0.megagroup) {
                    if (!this.v2) {
                        TLRPC.Chat M02 = ep7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((dg2.n(M02) || M02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = on6.M0(2131745194, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M03;
                    int i3 = this.Y0;
                    if (i3 == 3) {
                        eeVar.X = on6.M0(2131743611, null);
                    } else if (i3 == 2) {
                        eeVar.X = on6.M0(2131746193, null);
                    } else {
                        eeVar.X = on6.M0(2131752408, null);
                    }
                    alertDialog$Builder.g(on6.M0(2131747437, null), null);
                    showDialog(eeVar);
                    return false;
                }
                return true;
            } else if (gl3.B(j)) {
                if (this.Y0 != 0 || this.Z0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = on6.M0(2131745194, null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.V = M04;
                    int i4 = this.Y0;
                    if (i4 == 3) {
                        eeVar2.X = on6.M0(2131743610, null);
                    } else if (i4 != 0) {
                        eeVar2.X = on6.M0(2131746782, null);
                    } else {
                        eeVar2.X = on6.M0(2131748789, null);
                    }
                    alertDialog$Builder2.g(on6.M0(2131747437, null), null);
                    showDialog(eeVar2);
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

    public final void R4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat != null) {
            if (dg2.r0(chat)) {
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
        if (cm.R1()) {
            getNotificationCenter().k(v18.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        as2 as2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        ep3 ep3Var = this.O1;
        if (ep3Var != null && (as2Var = this.V1) != null && (chatFull = this.f3) != null) {
            if (this.d3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            ep3Var.j(as2Var, z2, z);
            this.V1.setTitle(on6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean S3(ap3 ap3Var) {
        if (ap3Var != null && Q3(ap3Var.s)) {
            return true;
        }
        return false;
    }

    public final void S4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void T2(defpackage.ap3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.T2(ap3):void");
    }

    public final void T3() {
        d41 d41Var = new d41(getParentActivity(), this.resourceProvider);
        d41Var.h(2131624009, new String[0]);
        d41Var.b.setText(on6.M0(2131742230, null));
        w41.g(this, d41Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, ko7 ko7Var, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        boolean L3;
        int i4 = 0;
        if (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int K0 = this.i0[0].c.K0();
        if (ko7Var != null) {
            int i5 = ko7Var.j.get(j, Integer.MIN_VALUE);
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
                    if (((TLRPC.Dialog) this.W1.get(i7)).id == j) {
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
        if (ko7Var != null) {
            LongSparseIntArray longSparseIntArray = ko7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(ko7Var);
            }
            L3 = true;
        } else {
            L3 = getMessagesController().L3(j, z, null, -1L);
        }
        if (L3) {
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
                    } else if (((TLRPC.Dialog) v3.get(i8)).id == j) {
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
                    arrayList.add(i6, (TLRPC.Dialog) arrayList.remove(i3));
                    this.i0[0].y.D();
                    this.i0[0].b(true);
                    ap3 ap3Var = this.i0[0];
                    cn3 cn3Var = ap3Var.c;
                    if (ap3Var.s == 0 && F3() && this.i0[0].w == 2) {
                        i4 = 1;
                    }
                    cn3Var.g1(i4, (int) this.R);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    cm.g3(new bm3(this, (byte) 26), 200L);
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
        zqc G = this.G0.u0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e m0 = nt0.m0(i2, j);
            if (m0 == null) {
                m0 = ProfileActivity.i3(j);
            }
            presentFragment(m0);
        } else if (obj instanceof ug7) {
            ug7 ug7Var = (ug7) obj;
            Bundle bundle = new Bundle();
            int i3 = (ug7.B0(ug7Var.k) > 0L ? 1 : (ug7.B0(ug7Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = ug7Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", ug7.B0(message));
            } else {
                bundle.putLong("chat_id", -ug7.B0(message));
            }
            bundle.putInt("message_id", ug7Var.f1());
            zw1 zw1Var = new zw1(bundle);
            J3(zw1Var, ug7Var);
            presentFragment(zw1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(j6c.X5));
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
                ap3[] ap3VarArr = this.i0;
                if (i < ap3VarArr.length) {
                    ap3 ap3Var = ap3VarArr[i];
                    if (ap3Var != null) {
                        xo3 xo3Var = ap3Var.a;
                        xo3Var.setPadding(0, xo3Var.k3, 0, M2);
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
        TLRPC.User user;
        rda rdaVar = this.G0.u0;
        if (i >= rdaVar.d0 && i < rdaVar.e0) {
            zqc G = rdaVar.G(i);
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
            String M0 = on6.M0(2131754165, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.a0(null, null, 2131754164, "\"" + muc.r(user) + "\"");
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.j(on6.M0(2131745927, null), new oa2(this, (TLRPC.User) obj, (byte) 25));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        ap3[] ap3VarArr = this.i0;
        if (ap3VarArr != null && !this.X1) {
            for (ap3 ap3Var : ap3VarArr) {
                if (ap3Var.getVisibility() == 0) {
                    if (z) {
                        an3 an3Var = ap3Var.y;
                        an3Var.D();
                        an3Var.A = true;
                    }
                    ap3Var.b(z);
                    T2(ap3Var);
                }
            }
        }
        po3 po3Var = this.D0;
        if (po3Var != null && po3Var.getVisibility() == 0) {
            this.D0.d();
        }
    }

    public final void W2() {
        dd2 dd2Var = this.D1;
        if (dd2Var != null) {
            dd2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + cm.M(9.0f) + cm.M(7.0f));
        }
    }

    public final void W3(ap3 ap3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof og5) {
            return;
        }
        boolean z = view instanceof yk3;
        if (z) {
            yk3 yk3Var = (yk3) view;
            if (yk3Var.q2) {
                q5(yk3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, ap3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof b3c)) {
            ap3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = xv2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            co5 co5Var = new co5(m);
            co5Var.a0 = new dn3(this);
            presentFragment(co5Var);
            return;
        }
        if ((view instanceof aq3) && ((i2 = ap3Var.s) == 7 || i2 == 8)) {
            kp3 kp3Var = (kp3) ap3Var.d.Q.get(0);
            if (kp3Var != null && kp3Var.a == 17) {
                tL_chatlists_chatlistUpdates = kp3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                ko7 ko7Var = getMessagesController().Q[ap3Var.s - 7];
                if (ko7Var != null) {
                    int i5 = ko7Var.a;
                    ?? k01Var = new k01(this, false);
                    k01Var.S1 = -1;
                    k01Var.W1 = "";
                    k01Var.X1 = new ArrayList();
                    k01Var.Z1 = "";
                    k01Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    k01Var.c2 = arrayList;
                    k01Var.t2 = -1;
                    k01Var.w2 = -5;
                    k01Var.S1 = i5;
                    k01Var.U1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    k01Var.a2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((ko7) arrayList2.get(i4)).a == i5) {
                                k01Var.W1 = ((ko7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    k01Var.V0();
                    showDialog(k01Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.B() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((yk3) view).b2;
            cm.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, ap3Var.d);
    }

    public final void W4(ap3 ap3Var) {
        int i;
        js4 js4Var;
        if (ap3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ap3Var.d.w;
        if (ap3Var.s == 0 && F3() && ap3Var.a.getChildCount() == 0 && ap3Var.w == 2) {
            ((ug6) ap3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        ap3Var.d.getClass();
        ap3Var.d.Q();
        int b = ap3Var.d.b();
        if (b == 1 && i2 == 1 && ap3Var.d.d(0) == 5) {
            ap3Var.b(true);
        } else {
            ap3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                ap3Var.H.b(i2);
            }
        }
        try {
            xo3 xo3Var = ap3Var.a;
            if (this.b3 == 0 && this.d3 == 0) {
                js4Var = ap3Var.x;
            } else {
                js4Var = null;
            }
            xo3Var.setEmptyView(js4Var);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        T2(ap3Var);
    }

    public final void X2() {
        int i;
        ap3 ap3Var;
        boolean z = true;
        float w3 = w3(true);
        po3 po3Var = this.D0;
        if (po3Var != null) {
            if (po3Var.getAlpha() == w3) {
                z = false;
            }
            float U1 = cm.U1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(U1);
            this.D0.setScaleY(U1);
            po3 po3Var2 = this.D0;
            if (w3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            po3Var2.setVisibility(i);
            if (z && (ap3Var = this.i0[0]) != null) {
                ap3Var.a.requestLayout();
            }
        }
        x5();
    }

    public final void X3() {
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).v()) {
            finishPreviewFragment();
        } else if (this.W0 == 10) {
            if (this.H2 != null) {
                ArrayList arrayList = this.N2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(rr7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.H2.t(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
                }
            }
        } else if (ep7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(xv2.m("destroyAfterSelect", true)));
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
            animatorSet.setInterpolator(i83.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Y2() {
        int i;
        int i2;
        float f = this.n.e;
        float U1 = cm.U1(0.2f, 1.0f, f);
        ln3 ln3Var = this.H1;
        int i3 = 8;
        if (ln3Var != null) {
            ln3Var.setScaleX(U1);
            this.H1.setScaleY(U1);
            this.H1.setAlpha(f);
            ln3 ln3Var2 = this.H1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ln3Var2.setVisibility(i2);
        }
        dd2 dd2Var = this.D1;
        if (dd2Var != null) {
            dd2Var.setAlpha(f);
            dd2 dd2Var2 = this.D1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            dd2Var2.setVisibility(i);
            this.D1.getFadeView().setAlpha(f);
            View fadeView = this.D1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Y3() {
        ep7.s1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    public final void Y4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.Y4(int):void");
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        sx4.d(this.actionBar.getBackButton(), Math.max(this.z3, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e)));
    }

    public final void Z3(ee[] eeVarArr) {
        ws2.e(eeVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        int i;
        int i2;
        tn3 tn3Var = this.K3;
        if (tn3Var != null && tn3Var.c()) {
            return;
        }
        if (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.O && !z2 && !this.I0.g()) {
            i2 = -cm.M(81.0f);
        } else {
            i2 = 0;
        }
        ap3[] ap3VarArr = this.i0;
        if (z) {
            f87 f87Var = ap3VarArr[0].r;
            f87Var.b = 1;
            f87Var.d(i, i2, false, false);
            X4();
            return;
        }
        ap3VarArr[0].c.g1(i, i2);
        X4();
    }

    public final void a3() {
        float f;
        if (this.m0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        sx4.d(this.k0, cyb.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(ee eeVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            eeVar.dismiss();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            ju juVar = new ju(this, j, (byte) 14);
            Pattern pattern = ek.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = ztc.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    m7c.X(textView, j6c.d5, null);
                    textView.setTextSize(1, 16.0f);
                    if (on6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    ld0 ld0Var = new ld0((f6c) null);
                    ld0Var.s(cm.M(12.0f));
                    xf0 xf0Var = new xf0(parentActivity);
                    xf0Var.setRoundRadius(cm.M(20.0f));
                    if (on6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(xf0Var, zdf.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    nk4.w(textView2, j6c.y8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (on6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(on6.M0(2131748930, null));
                    boolean z = on6.a0;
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
                    frameLayout.addView(textView2, zdf.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (on6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, zdf.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (muc.B(user)) {
                            ld0Var.p = 0.8f;
                            ld0Var.f(12);
                            xf0Var.m(null, null, ld0Var, user);
                        } else if (user.id == e2) {
                            ld0Var.p = 0.8f;
                            ld0Var.f(1);
                            xf0Var.m(null, null, ld0Var, user);
                        } else {
                            ld0Var.p = 1.0f;
                            ld0Var.q(user);
                            xf0Var.g(user, ld0Var);
                        }
                    } else {
                        ld0Var.p(chat);
                        xf0Var.g(chat, ld0Var);
                    }
                    textView.setText(cm.V2(str));
                    alertDialog$Builder.j(on6.M0(2131748950, null), new l0(juVar, (byte) 10));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        ek.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(v18.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void a5(String str, boolean z) {
        t5(true, false, true, false);
        ida idaVar = this.c0;
        if (idaVar != null) {
            idaVar.b(true);
        }
        oo3 oo3Var = this.b0;
        if (oo3Var != null) {
            oo3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.Rk));
        hashSet.add(Integer.valueOf(j6c.Qk));
        hashSet.add(Integer.valueOf(j6c.Vk));
        hashSet.add(Integer.valueOf(j6c.Uk));
        hashSet.add(Integer.valueOf(j6c.Tk));
        hashSet.add(Integer.valueOf(j6c.Sk));
        hashSet.add(Integer.valueOf(j6c.Li));
        hashSet.add(Integer.valueOf(j6c.a8));
        hashSet.add(Integer.valueOf(j6c.He));
        hashSet.add(Integer.valueOf(j6c.Bj));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.Ge));
        hashSet.add(Integer.valueOf(j6c.Fe));
        hashSet.add(Integer.valueOf(j6c.Ee));
        hashSet.add(Integer.valueOf(j6c.De));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.N8));
        hashSet.add(Integer.valueOf(j6c.Z8));
        hashSet.add(Integer.valueOf(j6c.Q8));
        hashSet.add(Integer.valueOf(j6c.P8));
        hashSet.add(Integer.valueOf(j6c.O8));
        hashSet.add(Integer.valueOf(j6c.M9));
        hashSet.add(Integer.valueOf(j6c.L9));
        hashSet.add(Integer.valueOf(j6c.a9));
        hashSet.add(Integer.valueOf(j6c.g9));
        hashSet.add(Integer.valueOf(j6c.Rl));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.Y8));
        hashSet.add(Integer.valueOf(j6c.X8));
        hashSet.add(Integer.valueOf(j6c.W8));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.G7));
        hashSet.add(Integer.valueOf(j6c.H7));
        hashSet.add(Integer.valueOf(j6c.b9));
        hashSet.add(Integer.valueOf(j6c.h9));
        hashSet.add(Integer.valueOf(j6c.f9));
        hashSet.add(Integer.valueOf(j6c.S8));
        hashSet.add(Integer.valueOf(j6c.i9));
        hashSet.add(Integer.valueOf(j6c.d9));
        hashSet.add(Integer.valueOf(j6c.e9));
        hashSet.add(Integer.valueOf(j6c.F7));
        hashSet.add(Integer.valueOf(j6c.V7));
        hashSet.add(Integer.valueOf(j6c.U7));
        hashSet.add(Integer.valueOf(j6c.T7));
        hashSet.add(Integer.valueOf(j6c.S7));
        hashSet.add(Integer.valueOf(j6c.R7));
        hashSet.add(Integer.valueOf(j6c.Q7));
        hashSet.add(Integer.valueOf(j6c.P7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.E7));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.j6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.e7));
        hashSet.add(Integer.valueOf(j6c.ik));
        hashSet.add(Integer.valueOf(j6c.T5));
        hashSet.add(Integer.valueOf(j6c.v9));
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.u9));
        hashSet.add(Integer.valueOf(j6c.s9));
        hashSet.add(Integer.valueOf(j6c.r9));
        hashSet.add(Integer.valueOf(j6c.q9));
        hashSet.add(Integer.valueOf(j6c.p9));
        hashSet.add(Integer.valueOf(j6c.o9));
        hashSet.add(Integer.valueOf(j6c.n9));
        hashSet.add(Integer.valueOf(j6c.m9));
        hashSet.add(Integer.valueOf(j6c.l9));
        hashSet.add(Integer.valueOf(j6c.k9));
        hashSet.add(Integer.valueOf(j6c.j9));
        hashSet.add(Integer.valueOf(j6c.c9));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.V8));
        hashSet.add(Integer.valueOf(j6c.U8));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.O9));
        hashSet.add(Integer.valueOf(j6c.N9));
        hashSet.add(Integer.valueOf(j6c.qi));
        hashSet.add(Integer.valueOf(j6c.C5));
        hashSet.add(Integer.valueOf(j6c.y8));
        hashSet.add(Integer.valueOf(j6c.A8));
    }

    public final void b3() {
        float f;
        if (hwa.r.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        sx4.d(this.j0, cyb.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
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
        ap3[] ap3VarArr;
        this.g0 = f;
        for (ap3 ap3Var : this.i0) {
            xo3 xo3Var = ap3Var.a;
            for (int i = 0; i < xo3Var.getChildCount(); i++) {
                View childAt = xo3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= ap3Var.d.f + 1) {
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
        sx4.d(this.n0, cyb.C(f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        qn3 qn3Var = this.I0;
        if (qn3Var != null) {
            qn3Var.invalidate();
        }
    }

    public final void c4() {
        if (this.i0 == null) {
            return;
        }
        if (!this.X1 && !this.isPaused) {
            this.V3 = false;
            getMessagesController().i5(null);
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
            ap3 ap3Var = this.i0[0];
            ap3Var.d.K = z;
            if (!z && z2) {
                boolean g0 = ap3Var.a.g0();
                ap3[] ap3VarArr = this.i0;
                if (g0) {
                    ap3VarArr[0].a.post(new bm3(this, (byte) 0));
                } else {
                    ap3VarArr[0].d.f();
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        po3 po3Var;
        if (!this.K3.c()) {
            if (this.W0 == 3 && (po3Var = this.D0) != null && po3Var.getVisibility() == 0 && this.D0.O > 0) {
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
            io3 io3Var = this.G0;
            if (io3Var != null) {
                io3Var.S();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final a createActionBar(Context context) {
        o30 o30Var = new o30(this, context, this.resourceProvider, (byte) 1);
        o30Var.setAllowOverlayTitle(true);
        o30Var.K0 = true;
        if (o30Var.J0 == null) {
            b6 b6Var = new b6(o30Var.getContext(), (byte) 0);
            o30Var.J0 = b6Var;
            o30Var.addView(b6Var);
        }
        m7c.l(o30Var, 3, j6c.n8, getResourceProvider());
        m7c.a(o30Var, j6c.t8, getResourceProvider(), true);
        m7c.l(o30Var, 1, j6c.p8, getResourceProvider());
        m7c.b(o30Var, j6c.s8, getResourceProvider(), true);
        if (o30Var.D1 == null) {
            c6 c6Var = new c6(o30Var, o30Var.getContext(), o30Var.N0, o30Var.S0);
            o30Var.D1 = c6Var;
            c6Var.setClipChildren(false);
            o30Var.addView(o30Var.D1);
        }
        o30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(cm.M(4.0f));
        o30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-cm.M(3.0f));
        if (!this.inPreviewMode && (!cm.R1() || this.b3 == 0 || N3())) {
            return o30Var;
        }
        o30Var.setOccupyStatusBar(false);
        return o30Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        tn3 tn3Var;
        wb wbVar;
        po3 po3Var;
        boolean z2;
        boolean z3;
        if (!this.v3 && (((tn3Var = this.K3) == null || !tn3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((po3Var = this.D0) == null || !po3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                po3 po3Var2 = this.D0;
                if (po3Var2 != null && po3Var2.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                po3 po3Var3 = this.D0;
                if (po3Var3 != null && po3Var3.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                hwa.m(this.currentAccount);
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

    public final void d3() {
        sx4.d(this.p0, cyb.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, y56 y56Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            y56Var.v();
            if (getParentActivity() == null) {
                return;
            }
            vo3 vo3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence2 = this.K2;
            jn3 jn3Var = this.G1;
            if (jn3Var != null) {
                charSequence = jn3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            bp3 bp3Var = new bp3(this.arguments);
            bp3Var.H2 = vo3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    bp3Var.I2 = null;
                } else {
                    bp3Var.I2 = arrayList;
                    bp3Var.J2 = null;
                    bp3Var.R2 = false;
                    if (bp3Var.G1 != null) {
                        bp3Var.K2(charSequence);
                    } else {
                        bp3Var.e4 = charSequence;
                    }
                }
            } else if (str != null) {
                bp3Var.g5(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    bp3Var.K2 = null;
                } else {
                    bp3Var.K2 = charSequence2;
                    bp3Var.J2 = null;
                    bp3Var.I2 = null;
                    if (bp3Var.G1 != null) {
                        bp3Var.K2(charSequence);
                    } else {
                        bp3Var.e4 = charSequence;
                    }
                }
            }
            launchActivity.u0(bp3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        ap3 ap3Var;
        if (hwa.o() > 1 && fk6.e(32768)) {
            ap3[] ap3VarArr = this.i0;
            if (z) {
                if (ap3VarArr != null && (ap3Var = ap3VarArr[0]) != null) {
                    ap3Var.setLayerType(2, null);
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
            if (ap3VarArr != null) {
                int i = 0;
                while (true) {
                    ap3[] ap3VarArr2 = this.i0;
                    if (i >= ap3VarArr2.length) {
                        break;
                    }
                    ap3 ap3Var2 = ap3VarArr2[i];
                    if (ap3Var2 != null) {
                        ap3Var2.setLayerType(0, null);
                        ap3Var2.setClipChildren(true);
                        ap3Var2.setClipToPadding(true);
                        ap3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            qn3 qn3Var = this.I0;
            if (qn3Var != null) {
                qn3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof ty0) && super.dismissDialogOnPause(dialog)) {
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
        kn4 kn4Var = this.N3;
        if (kn4Var != null) {
            ((iv6) kn4Var.a).I.a(z, true);
        }
    }

    public final void e4() {
        ep7.s1(this.currentAccount).j0(null);
    }

    public final void e5(float f) {
        ap3[] ap3VarArr = this.i0;
        int i = 0;
        if (ap3VarArr != null) {
            int paddingTop = ap3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                ap3[] ap3VarArr2 = this.i0;
                if (i2 >= ap3VarArr2.length) {
                    break;
                }
                ap3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.R) {
            this.R = f;
            w41 w41Var = this.t3;
            if (w41Var != null) {
                w41Var.l();
            }
            if (this.J3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
                zn znVar = this.J3;
                float f2 = (int) f;
                float f3 = znVar.f;
                znVar.h = f2;
                znVar.setTranslationY(f3 + f2);
                this.J3.setAlpha(dff.a(currentActionBarHeight, 0.0f, 1.0f));
                zn znVar2 = this.J3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                znVar2.setVisibility(i);
            }
            h3();
            this.fragmentView.invalidate();
        }
    }

    public final void f3() {
        Z2();
        sx4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final void f4() {
        if (this.k4.g()) {
            ep7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
            z5();
        }
    }

    public final void f5(float f) {
        this.C1 = f;
        G5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (hwa.o() != 0) {
            fk6.e(32768);
        }
        x5();
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        y56 y56Var = this.P0;
        if (y56Var != null) {
            y56Var.v();
        }
    }

    public final void g3() {
        int i;
        if (A3() > 0.5f) {
            i = 2131745310;
        } else {
            i = 2131745417;
        }
        String M0 = on6.M0(i, null);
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
            ep7 messagesController = getMessagesController();
            messagesController.o0 = false;
            messagesController.getNotificationCenter().k(v18.r, Boolean.TRUE);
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
    public final vv5 getBackButtonState() {
        if (!N3() && !this.K3.f) {
            return vv5.b;
        }
        return vv5.a;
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
        ofFloat2.addUpdateListener(new em3(this, (byte) 1));
        this.j4.setInterpolator(i83.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        float f;
        int i;
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - dff.a(((-this.R) - y3()) / cm.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.z3, this.h.e);
        float f2 = this.b.e;
        if (this.W0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - A3()) * a);
        this.b0.setAlpha(max2);
        oo3 oo3Var = this.b0;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        oo3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void h4(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        H3(false);
        if (i == 103 && dg2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || dg2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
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
                    if (((TLRPC.Dialog) this.W1.get(i4)).id == j) {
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
            D3.j(i3, j, new Runnable() {
                @Override
                public final void run() {
                    bp3.this.R4(i, j, chat2, z, z2);
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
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
        if (hwa.o() <= 0) {
            boolean z = g31.a;
        } else if (this.g4 != f) {
            boolean z2 = true;
            if (hwa.o() > 1 && fk6.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-cm.M(40.0f));
                qn3 qn3Var = this.I0;
                if (qn3Var != null) {
                    qn3Var.setTranslationX(f2);
                }
                oo3 oo3Var = this.b0;
                if (oo3Var != null) {
                    oo3Var.setTranslationX(f2);
                }
                tn3 tn3Var = this.K3;
                if (tn3Var != null && tn3Var.getFragmentView() != null && !this.H) {
                    this.K3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.g4;
            float f4 = (-cm.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            qn3 qn3Var2 = this.I0;
            if (qn3Var2 != null) {
                qn3Var2.setScaleX(f5);
                this.I0.setScaleY(f5);
                this.I0.setTranslationX(f4);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            oo3 oo3Var2 = this.b0;
            if (oo3Var2 != null) {
                oo3Var2.setTranslationX(f4);
                this.b0.setScaleX(f5);
                this.b0.setScaleY(f5);
            }
            tn3 tn3Var2 = this.K3;
            if (tn3Var2 != null && tn3Var2.getFragmentView() != null) {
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
            float U1 = cm.U1(0.98f, 1.0f, f2);
            this.d0.setScaleX(U1);
            this.d0.setScaleY(U1);
            this.d0.setAlpha(f2);
            vca vcaVar = this.d0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            vcaVar.setVisibility(i2);
        }
        o3d o3dVar = this.e0;
        fo0 fo0Var = this.s;
        if (o3dVar != null) {
            float f3 = 1.0f - fo0Var.e;
            o3dVar.setAlpha(f3);
            o3d o3dVar2 = this.e0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            o3dVar2.setVisibility(i);
        }
        jp4 jp4Var = this.f0;
        if (jp4Var != null) {
            float f4 = fo0Var.e;
            jp4Var.setAlpha(f4);
            jp4 jp4Var2 = this.f0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            jp4Var2.setVisibility(i3);
        }
    }

    public final void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", ztc.h(this.currentAccount).e());
        presentFragment(new zw1(bundle));
    }

    public final void i5(ap3 ap3Var, float f) {
        int i;
        if (this.X != f) {
            this.X = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            ap3Var.a.setViewsOffset(f);
            xo3 xo3Var = ap3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            xo3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > cm.M(90.0f) && !this.Y) {
                qn3 qn3Var = this.I0;
                ValueAnimator valueAnimator = qn3Var.L0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    qn3Var.i(qn3Var.t0, true);
                    this.Y = true;
                    getOrCreateStoryViewer().u(new lm3(this, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        tn3 tn3Var;
        if (!this.o2 && (tn3Var = this.K3) != null && tn3Var.getFragment() != null) {
            return this.K3.getFragment().isLightStatusBar();
        }
        if (lq2.h(getThemedColor(j6c.X5)) > 0.699999988079071d) {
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
            int i3 = cm.n;
            int M = cm.M(this.a);
            int i4 = this.t4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.e0 != null) {
                i = cm.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            ep3 ep3Var = this.O1;
            if (ep3Var != null) {
                i2 = (int) ep3Var.c(cm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            io3 io3Var = this.G0;
            SparseArray sparseArray = io3Var.h;
            io3Var.Z0 = i7;
            io3Var.a1 = i3;
            mca mcaVar = io3Var.e0;
            if (z) {
                mcaVar.x1(0, i7, 0, i3);
            } else {
                mcaVar.setPadding(0, i7, 0, i3);
            }
            io3Var.S0.j(io3Var.Z0, io3Var.a1, z);
            qda qdaVar = io3Var.f0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qdaVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = io3Var.Z0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != io3Var.a1) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = io3Var.a1;
                qdaVar.requestLayout();
            }
            dea.Q(io3Var.l0, io3Var.o0, io3Var.Z0, io3Var.a1, z);
            dea.Q(io3Var.q0, io3Var.t0, io3Var.Z0, io3Var.a1, z);
            dea.Q(io3Var.x0, io3Var.A0, io3Var.Z0, io3Var.a1, z);
            az8 az8Var = io3Var.v0;
            int i10 = io3Var.Z0;
            int i11 = io3Var.a1;
            az8Var.setClipToPadding(false);
            qsc qscVar = az8Var.c;
            az8Var.N = z;
            az8Var.setPadding(0, i10, 0, i11);
            if (z) {
                qscVar.x1(0, i10, 0, i11);
            } else {
                qscVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) qscVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            az8Var.N = false;
            rca rcaVar = io3Var.M0;
            if (rcaVar != null) {
                rcaVar.b(io3Var.Z0, io3Var.a1, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof po4) {
                    ((po4) view).j(io3Var.Z0, io3Var.a1, z);
                }
            }
            for (int i13 = 0; i13 < io3Var.getChildCount(); i13++) {
                if (io3Var.getChildAt(i13) instanceof po4) {
                    ((po4) io3Var.getChildAt(i13)).j(io3Var.Z0, io3Var.a1, z);
                }
            }
        }
    }

    public final void j4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        l47 d0 = l47.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new zj7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void j5() {
        getContactsController().B();
        ys ysVar = new ys(getParentActivity(), this.currentAccount, getResourceProvider(), new gj3(this, r1, (byte) 2), new pi3(r1, (byte) 3));
        jz0 i = wz8.i(getParentActivity(), false, 1, getResourceProvider());
        i.Q = ysVar;
        i.V0 = (byte) 49;
        i.show();
        jz0[] jz0VarArr = {i};
        i.G(j6c.b5);
    }

    @Override
    public final ca5 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float U1 = cm.U1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(U1);
            this.O1.setScaleY(U1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ep7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new ep0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean k5(defpackage.yk3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.k5(yk3):boolean");
    }

    public boolean l3() {
        if (this.W0 == 10) {
            return true;
        }
        return false;
    }

    public final void l4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            qid.a(getParentActivity(), new sd(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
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
        this.Y3.addListener(new zn3(this, z, (byte) 1));
        this.Y3.start();
    }

    public final void m3() {
        if (cm.R1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                io3 io3Var = this.G0;
                if (io3Var != null) {
                    io3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
                return;
            }
            return;
        }
        this.a2 = true;
    }

    public final void m4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ty0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void m5() {
        if (!this.E0 && getMessagesController().Q0 && getMessagesController().s3 && this.D0 != null && getMessagesController().T0().isEmpty() && !this.isPaused && getUserConfig().T && !this.inPreviewMode) {
            SharedPreferences e1 = ep7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                cm.g3(new bm3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void n3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.r0) {
            aVar.r(true);
            this.v3 = false;
            B5(true, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.n5():void");
    }

    public final void o3(String str) {
        if (this.actionBar.d(str)) {
            return;
        }
        s6 t = this.actionBar.t(str);
        boolean z = this.a0;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new af0(true));
            m7c.s(this.l1, j6c.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = j6c.t8;
            m7c.R(imageView2, j6c.c0(getThemedColor(i), 1, -1), null, m7c.M(i), getResourceProvider());
            this.l1.setOnClickListener(new gm3(this, (byte) 5));
            t.addView(this.l1, zdf.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.m1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(cm.o());
        this.m1.setTextColor(getThemedColor(j6c.s8));
        NumberTextView numberTextView2 = this.m1;
        if (!this.a0) {
            i2 = 72;
        }
        t.addView(numberTextView2, zdf.m(1.0f, 0, -1, i2, 0, 0));
        this.m1.setOnTouchListener(new a72((byte) 3));
        this.p1 = t.f(100, 2131232307, cm.M(48.0f));
        this.q1 = t.f(104, 2131232270, cm.M(48.0f));
        this.r1 = t.f(107, 2131232065, cm.M(48.0f));
        this.o1 = t.g(102, 2131232122, cm.M(48.0f), on6.M0(2131751557, null));
        t7 g = t.g(0, 2131231252, cm.M(48.0f), on6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), zdf.o(5, -1));
        this.v1 = g.e(105, 2131232065, on6.M0(2131754157, null));
        this.s1 = g.e(108, 2131232307, on6.M0(2131751412, null));
        this.t1 = g.e(109, 2131232060, on6.M0(2131750771, null));
        this.u1 = g.e(110, 2131232343, on6.M0(2131750669, null));
        this.x1 = g.e(101, 2131232229, on6.M0(2131748363, null));
        this.w1 = g.e(103, 2131232106, on6.M0(2131752048, null));
        this.y1 = g.e(106, 2131232081, on6.M0(2131753678, null));
        this.q1.setOnLongClickListener(new km3(this, (byte) 1));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        y5(false);
    }

    public final void o4() {
        presentFragment(new PrivacySettingsActivity());
        cm.i3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = on6.M0(2131749004, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = cm.V2(on6.M0(2131749005, null));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder.j(on6.M0(2131749235, null), new hm3(this, (byte) 5));
                    showDialog(eeVar, new dm3(this, (byte) 1));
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
                io3 io3Var = this.G0;
                if (io3Var != null) {
                    io3Var.S();
                    return false;
                }
            }
        } else {
            y56 y56Var = this.P0;
            if (y56Var != null) {
                if (z) {
                    y56Var.v();
                    this.P0 = null;
                    return false;
                }
            } else {
                po3 po3Var = this.D0;
                if (po3Var != null && po3Var.n) {
                    if (z) {
                        po3Var.setIsEditing(false);
                        l5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.B()) {
                        if (z) {
                            io3 io3Var2 = this.G0;
                            if (io3Var2 != null && io3Var2.getVisibility() == 0) {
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
                        po3 po3Var2 = this.D0;
                        if (po3Var2 != null && po3Var2.getVisibility() == 0 && !this.m3) {
                            po3 po3Var3 = this.D0;
                            if (!po3Var3.T && !this.r3) {
                                ArrayList arrayList = po3Var3.h;
                                if (!arrayList.isEmpty() && po3Var3.P != ((sn4) arrayList.get(0)).a) {
                                    if (z) {
                                        po3 po3Var4 = this.D0;
                                        ArrayList arrayList2 = po3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            po3Var4.i((sn4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        jn3 jn3Var = this.G1;
                        if (jn3Var != null && jn3Var.W0()) {
                            if (z) {
                                this.G1.P0(true);
                            }
                        } else {
                            qn3 qn3Var = this.I0;
                            if (qn3Var.S == 0 && qn3Var.W.K0() != 0) {
                                qn3Var.h.E0(0);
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
        po3 po3Var;
        if (this.a2) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                io3 io3Var = this.G0;
                if (io3Var != null) {
                    io3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (po3Var = this.D0) != null && po3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.i0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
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
        pr5 pr5Var;
        super.onBecomeFullyVisible();
        if (N3()) {
            SharedPreferences e1 = ep7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                ep7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && (pr5Var = this.t0) != null && this.U3) {
            this.w0 = true;
            this.v0 = false;
            pr5Var.x();
        }
        cm.g3(new lm3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        y56 y56Var = this.P0;
        if (y56Var != null) {
            y56Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ee eeVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (eeVar = this.Y1) != null && dialog == eeVar && getParentActivity() != null) {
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
                this.e3 = getMessagesController().M0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().N0(this.d3);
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
            this.Z1 = ep7.f1().getBoolean("askAboutContacts", true);
            hwa.t();
        }
        v18 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new zpa(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.f(v18.n4);
            if (!this.q2) {
                this.O3.f(v18.N4);
                this.O3.f(v18.F4);
                this.O3.c(v18.S2);
                this.O3.c(v18.f2);
            }
            zpa zpaVar = this.O3;
            zpaVar.c(v18.r);
            zpaVar.c(v18.P2);
            zpaVar.c(v18.Q2);
            zpaVar.c(v18.R2);
            zpaVar.c(2);
            zpaVar.c(v18.a0);
            zpaVar.c(v18.N);
            zpaVar.c(v18.J2);
            zpaVar.c(v18.j0);
            zpaVar.c(v18.h0);
            zpaVar.c(v18.I);
            zpaVar.c(v18.J);
            zpaVar.c(v18.L);
            zpaVar.c(v18.R0);
            zpaVar.c(v18.u0);
            zpaVar.c(v18.v5);
            zpaVar.c(v18.U0);
            zpaVar.c(v18.V1);
            zpaVar.c(v18.g5);
            zpaVar.c(v18.L2);
            zpaVar.c(v18.f0);
            zpaVar.c(v18.u1);
            zpaVar.c(v18.d5);
            zpaVar.c(v18.e5);
            zpaVar.c(v18.M);
            zpaVar.c(v18.r5);
            zpaVar.c(v18.k5);
            this.O3.f(v18.p0);
        }
        zpa zpaVar2 = this.O3;
        zpaVar2.c(v18.v);
        zpaVar2.c(v18.X4);
        zpaVar2.c(v18.f5);
        zpaVar2.c(v18.V);
        zpaVar2.c(v18.Q4);
        zpaVar2.c(v18.y5);
        zpaVar2.c(v18.A5);
        zpaVar2.c(v18.c3);
        zpaVar2.c(v18.g3);
        zpaVar2.c(v18.l5);
        zpaVar2.c(v18.B3);
        zpaVar2.c(v18.D3);
        zpaVar2.c(v18.X5);
        zpaVar2.c(v18.Y5);
        zpaVar2.c(v18.T3);
        zpaVar2.c(v18.U3);
        if (this.W0 == 0) {
            this.O3.c(v18.E5);
            this.O3.c(v18.R1);
        }
        F4(getAccountInstance());
        vnb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new anb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            ed3 ed3Var = this.a4;
            if (ed3Var.getParent() != null) {
                ((ViewGroup) ed3Var.getParent()).removeView(ed3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            vnb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            caa F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().e3(0, this.d3, true);
        }
        kl0 a = kl0.a(this.currentAccount);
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
                boolean z2 = g31.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new uf(a, (byte) 3));
            }
        }
        if (this.a0) {
            i = cm.M(72.0f);
        } else {
            i = 0;
        }
        this.r4 = i;
        if (this.a0) {
            i2 = cm.M(64.0f);
        }
        this.s4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        cm.r(this.W3);
        cm.r(this.T3);
        this.S3.P();
        super.onFragmentDestroy();
        zpa zpaVar = this.O3;
        if (zpaVar != null) {
            zpaVar.a();
            this.O3 = null;
        }
        jn3 jn3Var = this.G1;
        if (jn3Var != null) {
            jn3Var.i1();
        }
        cwa cwaVar = this.L2;
        if (cwaVar != null) {
            cwaVar.j();
        }
        gj3 gj3Var = this.M2;
        if (gj3Var != null) {
            cm.r(gj3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = x75.k1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            jn3 jn3Var = this.G1;
            int i = 0;
            if (jn3Var != null && jn3Var.W0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    ap3[] ap3VarArr = this.i0;
                    if (i >= ap3VarArr.length) {
                        break;
                    }
                    ap3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(0.0f);
                    w41 w41Var = this.t3;
                    if (w41Var != null) {
                        w41Var.l();
                    }
                }
                io3 io3Var = this.G0;
                if (io3Var != null) {
                    io3Var.setTranslationY(this.M0);
                    return;
                }
                return;
            }
            while (true) {
                ap3[] ap3VarArr2 = this.i0;
                if (i >= ap3VarArr2.length) {
                    break;
                }
                ap3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(f);
                w41 w41Var2 = this.t3;
                if (w41Var2 != null) {
                    w41Var2.l();
                }
            }
            io3 io3Var2 = this.G0;
            if (io3Var2 != null) {
                io3Var2.setTranslationY(this.N0 + this.M0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        cm.r(this.T3);
        this.S3.P();
        w41 w41Var = this.W;
        if (w41Var != null) {
            w41Var.b();
            this.W = null;
        }
        tn3 tn3Var = this.K3;
        if (tn3Var != null) {
            tn3Var.r = true;
            ao3 ao3Var = tn3Var.a;
            if (ao3Var != null) {
                ao3Var.onPause();
            }
        }
        y56 y56Var = this.P0;
        if (y56Var != null) {
            y56Var.v();
        }
        jn3 jn3Var = this.G1;
        if (jn3Var != null) {
            jn3Var.k1();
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
            ap3[] ap3VarArr = this.i0;
            if (i < ap3VarArr.length) {
                ap3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        vc0 vc0Var;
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
                                t38.n(this.currentAccount).Y();
                                break;
                            } else {
                                e38.x0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                py5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                cm.f3(new lm3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = ep7.f1().edit();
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
            if (Build.VERSION.SDK_INT >= 30 && (vc0Var = FilesMigrationService.e) != null) {
                vc0Var.x0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        bp3 bp3Var;
        ap3 ap3Var;
        gn3 gn3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        wda wdaVar;
        wb wbVar;
        super.onResume();
        E4();
        qn3 qn3Var = this.I0;
        char c = 0;
        if (qn3Var != null) {
            ArrayList arrayList = qn3Var.y;
            vnb vnbVar = qn3Var.s;
            vnbVar.k(vnbVar.g);
            vnbVar.k(vnbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = vnbVar.x(((wl3) arrayList.get(i)).c);
                if (x != null) {
                    vnbVar.Z(x);
                }
            }
        }
        tn3 tn3Var = this.K3;
        if (tn3Var != null) {
            tn3Var.r = false;
            ao3 ao3Var = tn3Var.a;
            if (ao3Var != null) {
                ao3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).v() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                ap3[] ap3VarArr = this.i0;
                if (i2 >= ap3VarArr.length) {
                    break;
                }
                ap3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().i5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    ap3[] ap3VarArr2 = this.i0;
                    if (i3 >= ap3VarArr2.length) {
                        break;
                    }
                    ap3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        O5(-1, false);
        jn3 jn3Var = this.G1;
        if (jn3Var != null) {
            jn3Var.l1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().D(4);
        }
        io3 io3Var = this.G0;
        if (io3Var != null && (wdaVar = io3Var.h0) != null) {
            wdaVar.f();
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
                if ((i4 <= 28 || g31.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                bp3Var = this;
                ry2 ry2Var = new ry2(bp3Var, z4, z2, z3, parentActivity);
                if (bp3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                cm.g3(ry2Var, j);
            } else {
                bp3Var = this;
            }
        } else {
            bp3Var = this;
            if (!bp3Var.q2 && bp3Var.b3 == 0 && bp3Var.d3 == 0 && rpf.b() && !rpf.a()) {
                if (bp3Var.getParentActivity() != null) {
                    if (!ep7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bp3Var.getParentActivity());
                        int i5 = j6c.F5;
                        alertDialog$Builder.l(2131624135, 72, bp3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, bp3Var.getResourceProvider());
                        String M0 = on6.M0(2131746904, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.X = M0;
                        alertDialog$Builder.j(on6.M0(2131746906, null), new hm3(bp3Var, (byte) 8));
                        alertDialog$Builder.g(on6.M0(2131751731, null), new ie3((byte) 22));
                        bp3Var.showDialog(eeVar);
                    }
                } else {
                    return;
                }
            } else if (bp3Var.b3 == 0 && bp3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (bp3Var.getParentActivity() != null) {
                    if (!ep7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bp3Var.getParentActivity());
                        int i6 = j6c.F5;
                        alertDialog$Builder2.l(2131624135, 72, bp3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, bp3Var.getResourceProvider());
                        String M02 = on6.M0(2131746920, null);
                        ee eeVar2 = alertDialog$Builder2.a;
                        eeVar2.X = M02;
                        alertDialog$Builder2.j(on6.M0(2131746906, null), new hm3(bp3Var, (byte) 9));
                        alertDialog$Builder2.g(on6.M0(2131751731, null), new ie3((byte) 23));
                        bp3Var.showDialog(eeVar2);
                    }
                } else {
                    return;
                }
            }
        }
        bp3Var.m5();
        if (bp3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                ap3[] ap3VarArr3 = bp3Var.i0;
                if (i7 >= ap3VarArr3.length) {
                    break;
                }
                ap3 ap3Var2 = ap3VarArr3[i7];
                if (ap3Var2.s == 0 && ap3Var2.w == 2 && ap3Var2.c.K0() == 0 && bp3Var.F3()) {
                    bp3Var.i0[i7].c.g1(1, (int) bp3Var.R);
                }
                ap3[] ap3VarArr4 = bp3Var.i0;
                if (i7 == 0) {
                    ap3VarArr4[i7].d.getClass();
                } else {
                    ap3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        bp3Var.o5();
        bp3Var.setBulletinDelegate(new iz(bp3Var, (byte) 9));
        if (bp3Var.v3) {
            cm.Y2(bp3Var.getParentActivity(), bp3Var.classGuid);
        }
        bp3Var.P5(0, false);
        bp3Var.F5(false, true);
        bp3Var.N5(false);
        bp3Var.U2();
        bp3Var.e3();
        if (bp3Var.D0 != null && (ap3Var = bp3Var.i0[0]) != null && (gn3Var = ap3Var.d) != null) {
            int i8 = gn3Var.h;
            if (i8 == 7 || i8 == 8) {
                ko7[] ko7VarArr = bp3Var.getMessagesController().Q;
                if (i8 != 7) {
                    c = 1;
                }
                ko7 ko7Var = ko7VarArr[c];
                if (ko7Var != null) {
                    bp3Var.D0.k(ko7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (hwa.o() <= 0) {
            boolean z2 = g31.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(j6c.X5));
            O2();
            A5();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        bp3 bp3Var;
        tn3 tn3Var = this.K3;
        if (tn3Var != null && tn3Var.c()) {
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
        if (!z && (bp3Var = this.c3) != null) {
            bp3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        tn3 tn3Var = this.K3;
        if (tn3Var != null && tn3Var.c()) {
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
        io3 io3Var = this.G0;
        if ((io3Var != null && io3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.s2 != null) {
            i = 2;
        } else if (!this.q2) {
            i = 1;
        } else {
            i = 0;
        }
        io3 io3Var2 = new io3(this, getParentActivity(), this, i, this.W0, this.b3, this.d3, new uu6(this));
        this.G0 = io3Var2;
        this.glassEngine.c(io3Var2);
        ((uo3) this.fragmentView).addView(this.G0, this.F0);
        io3 io3Var3 = this.G0;
        io3Var3.h0.Y = new ko3(this);
        io3Var3.o0.setOnItemClickListener(new hm3(this, (byte) 0));
        this.G0.t0.setOnItemClickListener(new hm3(this, (byte) 1));
        this.G0.A0.setOnItemClickListener(new im3(this, (byte) 0));
        this.G0.t0.setOnItemLongClickListener(new hm3(this, (byte) 2));
        this.G0.e0.setOnItemClickListener(new hm3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new dn3(this));
        this.G0.setFilteredSearchViewDelegate(new hm3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void p5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.p5(long, android.view.View):void");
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
                ap3[] ap3VarArr = this.i0;
                if (i >= ap3VarArr.length) {
                    break;
                }
                ap3VarArr[i].d.getClass();
                i++;
            }
        }
        pr5 pr5Var = this.t0;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
        pr5 pr5Var2 = this.u0;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
        }
        w41.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new do3(this, parentActivity);
                FrameLayout.LayoutParams d = zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.B0 + 1;
                this.B0 = i2;
                ((uo3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void q4() {
        PasskeysActivity.m0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        String str;
        w41 K;
        int i = -this.Q3;
        this.Q3 = i;
        cm.D3(i, view, null);
        uy0.APP_ERROR.a();
        if (j >= 0) {
            str = muc.r(ep7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().N3()) {
            K = d51.b0(this).Q(2131624227, 36, cm.V2(on6.a0(null, null, 2131743282, str)));
        } else {
            K = d51.b0(this).K(2131624227, cm.V2(on6.a0(null, null, 2131743282, str)), on6.M0(2131743281, null), new lm3(this, (byte) 3));
        }
        K.j();
    }

    public final void r3(final long j, final long j2, boolean z, final lic licVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (R2(j)) {
            int i = this.W0;
            if (i != 11 && i != 12 && i != 13) {
                if (z && ((this.k2 != null && this.l2 != null) || this.m2 != null)) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        if (gl3.B(j)) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (X1 != null) {
                                M0 = on6.M0(2131745194, null);
                                b0 = on6.b0(this.k2, muc.r(X1));
                                M02 = on6.M0(2131745238, null);
                            } else {
                                return;
                            }
                        } else if (gl3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = on6.M0(2131745194, null);
                                b0 = on6.b0(this.l2, on6.M0(2131745505, null));
                                M02 = on6.M0(2131745238, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.k2 != null) {
                                    M0 = on6.M0(2131745194, null);
                                    b0 = on6.b0(this.k2, muc.r(X12));
                                    M02 = on6.M0(2131745238, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                            if (M03 != null) {
                                String str = M03.title;
                                if (j2 != 0 && (f = getMessagesController().m4.f(M03.id, j2)) != null) {
                                    str = ((Object) str) + " " + f.title;
                                }
                                if (this.m2 != null) {
                                    M0 = on6.M0(2131754359, null);
                                    b0 = on6.b0(this.m2, str);
                                    M02 = on6.M0(2131754479, null);
                                } else {
                                    M0 = on6.M0(2131745194, null);
                                    b0 = on6.b0(this.l2, str);
                                    M02 = on6.M0(2131745238, null);
                                }
                            } else {
                                return;
                            }
                        }
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = cm.V2(b0);
                        alertDialog$Builder.j(M02, new wd() {
                            @Override
                            public final void p(ee eeVar2, int i2) {
                                bp3.this.r3(j, j2, false, licVar);
                            }
                        });
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        if (showDialog(eeVar) == null) {
                            eeVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable ei2Var = new ei2(this, j, new g50(this, j, j2, licVar, (byte) 2), (byte) 22);
                    if (j < 0) {
                        v5(getMessagesController().M0(Long.valueOf(-j)), ei2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.L));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = on6.a0(null, null, 2131754059, muc.k(X13, true), muc.k(X14, true));
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.V = a0;
                    eeVar2.X = TextUtils.concat(cm.V2(on6.a0(null, null, 2131754060, muc.k(X13, true), muc.k(X14, true))));
                    alertDialog$Builder2.j(on6.a0("Send", null, 2131745238, new Object[0]), new lz2(ei2Var, (byte) 21));
                    alertDialog$Builder2.g(on6.a0("Cancel", null, 2131752564, new Object[0]), new ffa((byte) 8));
                    showDialog(eeVar2);
                    return;
                } else if (this.H2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(rr7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, licVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (gl3.D(j)) {
                TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                if (!X15.mutual_contact) {
                    UndoView D3 = D3();
                    if (D3 != null) {
                        D3.j(45, j, null);
                        return;
                    }
                    return;
                }
                user = X15;
                chat = null;
            } else {
                TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                if (dg2.N(M04) && dg2.w(1, M04)) {
                    chat = M04;
                    user = null;
                } else {
                    UndoView D32 = D3();
                    if (D32 != null) {
                        D32.j(46, j, null);
                        return;
                    }
                    return;
                }
            }
            ee eeVar3 = new ee(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new ym3(this, eeVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                eeVar3.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void r4() {
        ep7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        z5();
    }

    public final void r5(boolean z) {
        if (this.i0 != null && this.R3 != z) {
            this.R3 = z;
            int i = 0;
            while (true) {
                ap3[] ap3VarArr = this.i0;
                if (i < ap3VarArr.length) {
                    if (z) {
                        ap3VarArr[i].a.setScrollbarFadingEnabled(false);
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
        aw5 aw5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (aw5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) aw5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void s4() {
        ep7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        z5();
    }

    public final void s5(boolean z, boolean z2) {
        t5(z, false, z2, false);
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        qn3 qn3Var = this.I0;
        if (qn3Var != null) {
            if (this.K0 && !z) {
                qn3Var.setVisibility(0);
            } else {
                qn3Var.setVisibility(8);
            }
        }
        E5(true);
        z5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final void t3(long j, boolean z) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                ap3[] ap3VarArr = this.i0;
                if (i < ap3VarArr.length) {
                    int childCount = ap3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.i0[i].a.getChildAt(i2);
                            if (childAt instanceof yk3) {
                                yk3 yk3Var = (yk3) childAt;
                                if (yk3Var.getDialogId() == j) {
                                    yk3Var.b0(z, true);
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

    public final void t4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        ep7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        z5();
    }

    public final void t5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.t5(boolean, boolean, boolean, boolean):void");
    }

    public final void u4() {
        ep7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        z5();
    }

    public final void u5() {
        int i;
        int i2;
        Long l;
        if (this.Q0 == null && !hwa.w) {
            if (!this.O || this.I0.g()) {
                zha[] zhaVarArr = new zha[1];
                TLRPC.User f = ztc.h(ztc.w0).f();
                t3b titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.I3.f();
                    Drawable drawable = this.I3.f[0];
                    Rect rect = cm.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - cm.M(16.0f);
                    i = cm.M(4.0f) + (rect.centerX() - cm.M(16.0f));
                    zn znVar = this.J3;
                    if (znVar != null) {
                        znVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                un3 un3Var = new un3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), zhaVarArr);
                if (f != null && gl3.g(f.emoji_status) > 0) {
                    un3Var.setExpireDateHint(gl3.g(f.emoji_status));
                }
                Long l2 = this.G3;
                if (l2 != null) {
                    un3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.I3.f[0];
                    if (drawable2 instanceof rm) {
                        l = Long.valueOf(((rm) drawable2).h());
                    } else {
                        l = null;
                    }
                    un3Var.setSelected(l);
                }
                un3Var.setSaveState(1);
                un3Var.x(this.I3, titleTextView);
                vn3 vn3Var = new vn3(this, un3Var);
                this.Q0 = vn3Var;
                zhaVarArr[0] = vn3Var;
                vn3Var.showAsDropDown(this.actionBar, cm.M(16.0f), i2, 48);
                zhaVarArr[0].a();
            }
        }
    }

    public final java.util.ArrayList v3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.v3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void v4(il0 il0Var) {
        ArrayList arrayList = il0Var.c;
        if (arrayList.size() == 1) {
            u75 u75Var = new u75(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            u75Var.V0(true);
            showDialog(u75Var);
            return;
        }
        y65.b1(false, il0Var);
    }

    public final void v5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.v5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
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
        kl0 a = kl0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        il0 il0Var = a.c;
        if (il0Var != null && !set.contains(il0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = ep7.s1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            v18.f(i).k(v18.l5, new Object[0]);
        }
        ep7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        z5();
        w41 G = d51.b0(this).G(2131624048, 4, on6.M0(2131753317, null));
        G.j = 5000;
        G.j();
    }

    public final void w5(boolean z) {
        ap3[] ap3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            ap3VarArr = this.i0;
            if (i2 >= ap3VarArr.length) {
                break;
            }
            ap3VarArr[i2].a.I0();
            i2++;
        }
        if (z && ap3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = ap3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().T0().size()) {
            ko7 ko7Var = (ko7) getMessagesController().T0().get(this.i0[c].h);
            boolean d = ko7Var.d();
            ap3[] ap3VarArr2 = this.i0;
            if (d) {
                ap3 ap3Var = ap3VarArr2[c];
                ap3Var.s = this.W0;
                xo3 xo3Var = ap3Var.a;
                int i4 = xo3.G3;
                xo3Var.K1();
            } else {
                if (ap3VarArr2[c ^ 1].s == 7) {
                    ap3VarArr2[c].s = 8;
                } else {
                    ap3VarArr2[c].s = 7;
                }
                ap3VarArr2[c].a.setScrollEnabled(true);
                ep7 messagesController = getMessagesController();
                if (this.i0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                ko7[] ko7VarArr = messagesController.Q;
                ko7 ko7Var2 = ko7VarArr[c2];
                if (ko7Var2 != ko7Var) {
                    ko7VarArr[c2] = ko7Var;
                    int i5 = c2 ^ 1;
                    if (ko7VarArr[i5] == ko7Var) {
                        ko7VarArr[i5] = null;
                    }
                    if (ko7VarArr[c2] == null) {
                        if (ko7Var2 != null) {
                            ko7Var2.k.clear();
                            ko7Var2.l.clear();
                        }
                    } else {
                        messagesController.i5(null);
                    }
                }
            }
            ap3[] ap3VarArr3 = this.i0;
            if (ap3VarArr3.length > 1) {
                ap3VarArr3[1].I = ko7Var.p;
            }
            ap3 ap3Var2 = ap3VarArr3[c];
            gn3 gn3Var = ap3Var2.d;
            gn3Var.h = ap3Var2.s;
            gn3Var.f();
            ap3 ap3Var3 = this.i0[c];
            cn3 cn3Var = ap3Var3.c;
            if (ap3Var3.s == 0 && F3() && this.i0[c].w == 2) {
                i = 1;
            }
            cn3Var.g1(i, (int) this.R);
            T2(this.i0[c]);
        }
    }

    @Override
    public final void x() {
        Z4(true, true);
    }

    public final int x3() {
        if (this.O) {
            return cm.M(48.0f) + cm.M(81.0f);
        }
        return cm.M(48.0f);
    }

    public final void x4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w41 I = d51.b0(this).I(2131624048, on6.M0(2131746464, null), on6.M0(2131746463, null));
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
                String M0 = on6.M0(2131746460, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131746461, null);
                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                showDialog(eeVar);
                return;
            }
            return;
        }
        xv2.v(null, 2131743401, d51.b0(this), 2131624012, 36);
    }

    public final void x5() {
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
        vca vcaVar = this.d0;
        if (vcaVar != null && vcaVar.getVisibility() != 8) {
            f = this.d0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.O) {
            f2 = cm.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.O;
        float f11 = this.R;
        float f12 = this.C1;
        if (z) {
            f3 = (f * f12) + nk4.z(1.0f, f12, f2, f11);
            f4 = this.C3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.C3;
        }
        float f13 = f3 + f4 + this.X;
        oo3 oo3Var = this.b0;
        if (oo3Var != null && oo3Var.getVisibility() == 0) {
            f5 = this.b0.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = cm.M(4.0f) * f5;
        po3 po3Var = this.D0;
        if (po3Var != null) {
            po3Var.setTranslationY(f13 - M);
            f7 = this.D0.getAlpha();
            f8 = (this.D0.getUnreadOnlyBannerHeight() + cm.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        ep3 ep3Var = this.O1;
        if (ep3Var != null) {
            float f14 = f6 - M;
            int i2 = -cm.M(3.0f);
            if (this.e0 == null) {
                i = cm.M(44.0f);
            } else {
                i = 0;
            }
            ep3Var.setTranslationY(cm.U1(f14, i2 - i, this.b.e));
            f9 = this.O1.getMetadata().c.a;
            f10 = this.O1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        dp3 dp3Var = this.P1;
        if (dp3Var != null) {
            dp3Var.setTranslationY(f13 - M);
            float X1 = cm.X1(Math.min(f9, f7), cm.M(7.0f), cm.M(50.0f));
            dp3 dp3Var2 = this.P1;
            float min = Math.min(cm.M(40.0f), (f10 + f8) - X1);
            Matrix matrix = dp3Var2.b;
            if (dp3Var2.e != X1 || dp3Var2.f != min) {
                dp3Var2.e = X1;
                dp3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, X1);
                LinearGradient linearGradient = dp3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                dp3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f7, f9));
        }
    }

    public final int y3() {
        if (this.O) {
            return cm.M(81.0f);
        }
        return 0;
    }

    public final void y4(TL_account.TL_birthday tL_birthday) {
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
        getConnectionsManager().sendRequest(updatebirthday, new ep0(this, Y1, tL_birthday2, (byte) 21), 1024);
        ep7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        z5();
    }

    public final void y5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.y5(boolean):void");
    }

    @Override
    public final void z0(float f, int i) {
        t7 t7Var;
        if (i == 3 && (t7Var = this.p0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (hwa.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = l47.d0(this.currentAccount).H;
                    String w0 = PremiumPreviewFragment.w0(2);
                    if (tL_help_premiumPromo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < tL_help_premiumPromo.video_sections.size()) {
                                if (tL_help_premiumPromo.video_sections.get(i2).equals(w0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            kj4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final ko7 z3(ap3 ap3Var) {
        char c;
        if (ap3Var != null) {
            int i = ap3Var.s;
            if (i == 7 || i == 8) {
                ko7[] ko7VarArr = getMessagesController().Q;
                if (ap3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return ko7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void z4() {
        ep7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        z5();
        w41 K = d51.b0(this).K(2131623982, on6.M0(2131753700, null), on6.M0(2131745093, null), new bm3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.z5():void");
    }

    @Override
    public final void J() {
    }
}
