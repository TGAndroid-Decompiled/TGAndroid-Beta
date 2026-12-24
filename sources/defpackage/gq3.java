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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getContactSignUpNotification;
import org.telegram.tlgen.TLMethod_account_getNotifySettings;
import org.telegram.tlgen.TLMethod_account_getReactionsNotifySettings;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_contacts_getBirthdays;
import org.telegram.tlgen.TLMethod_help_getRecentMeUrls;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.tlgen.TLMethod_stories_getAllReadPeerStories;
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
public class gq3 extends e implements f38, au4, hg4, rw6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final mm3 K4 = new mm3((byte) 1);
    public static float L4;
    public p22 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final ko0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final ko0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public yn3 C4;
    public up3 D0;
    public ee2 D1;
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
    public np3 G0;
    public oo3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public s1b H0;
    public qo3 H1;
    public aq3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public vo3 I0;
    public t7 I1;
    public ArrayList I2;
    public pn I3;
    public boolean J;
    public hq3 J0;
    public final TextPaint J1;
    public String J2;
    public ap J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public mo3 K1;
    public CharSequence K2;
    public yo3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public txa L2;
    public final no3 L3;
    public ValueAnimator M;
    public float M0;
    public mo3 M1;
    public dk3 M2;
    public final no3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public oo4 N3;
    public boolean O;
    public wb O0;
    public jq3 O1;
    public boolean O2;
    public qra O3;
    public boolean P;
    public g76 P0;
    public iq3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public ap3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public fr3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public duc S1;
    public int S2;
    public final qra S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final rn3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public et2 V1;
    public int V2;
    public boolean V3;
    public w51 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final rn3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public ef Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public kb8 a1;
    public boolean a2;
    public boolean a3;
    public ie3 a4;
    public final fp0 b;
    public tp3 b0;
    public cm3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final fp0 c;
    public xea c0;
    public cm3 c1;
    public TLObject c2;
    public gq3 c3;
    public ArrayList c4;
    public final fp0 d;
    public kea d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final fp0 e;
    public y5d e0;
    public boolean e1;
    public int e2;
    public TLRPC.Chat e3;
    public CharSequence e4;
    public final fp0 f;
    public pq4 f0;
    public final ArrayList f1;
    public boolean f2;
    public TLRPC.ChatFull f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public yg0 g3;
    public float g4;
    public final fp0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public le0 h3;
    public boolean h4;
    public fq3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public t7 j0;
    public ag0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public t7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public m06 k4;
    public lx3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final fp0 n;
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public w51 n4;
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
    public final fp0 r;
    public ue9 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final fp0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public ws5 t0;
    public c8 t1;
    public String t2;
    public w51 t3;
    public int t4;
    public ws5 u0;
    public c8 u1;
    public final dt7 u2;
    public final rp u3;
    public final qx3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final lb5 v4;
    public final zqd w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final lb5 w4;
    public boolean x;
    public wy4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final hb5 x4;
    public int y;
    public wy4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final ko0 y4;
    public f81 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ko0 z4;

    public gq3(Bundle bundle) {
        super(bundle);
        byte b;
        ko0 ko0Var;
        ko0 ko0Var2;
        ko0 ko0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        m93 m93Var = m93.h;
        this.b = new fp0(1, this, m93Var, 350L, false);
        this.c = new fp0(2, this, m93Var, 350L, false);
        this.d = new fp0(3, this, m93Var, 350L, false);
        this.e = new fp0(4, this, m93Var, 350L, false);
        this.f = new fp0(5, this, m93Var, 350L, false);
        this.h = new fp0(6, this, m93Var, 350L, false);
        this.n = new fp0(7, this, m93Var, 350L, false);
        this.r = new fp0(8, this, m93Var, 350L, false);
        this.s = new fp0(9, this, m93Var, 350L, false);
        this.w = new zqd(new rn3(this, (byte) 7));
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
        this.u3 = new rp((int[]) null);
        this.L3 = new no3(this, (byte) 0);
        this.M3 = new no3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ui4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new qra(new hv3((byte) 27), (HashSet) hashMap.get(Integer.valueOf(i2)), new vf(i2, (byte) 6));
        this.T3 = new rn3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new rn3(this, (byte) 9);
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
        hb5 d = this.glassEngine.d(new mn3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            qx3 qx3Var = new qx3(false);
            this.u4 = qx3Var;
            lb5 lb5Var = new lb5(d);
            this.w4 = lb5Var;
            lb5Var.f = d;
            lb5Var.d = qx3Var;
            lb5Var.e = -2;
            lb5 lb5Var2 = new lb5(null);
            this.v4 = lb5Var2;
            lb5Var2.f = d;
            lb5Var2.d = qx3Var;
            lb5Var2.e = -3;
            ko0Var2 = new ko0(lb5Var, lb5Var, lb5Var);
            this.A4 = ko0Var2;
            ko0Var2.k = true;
            if (ol6.e(262144)) {
                M = cn.M(8.0f);
            } else {
                M = cn.M(48.0f);
            }
            ko0Var2.d = M;
            ko0Var2.e = M;
            ko0Var = new ko0(lb5Var2, lb5Var2, lb5Var2);
            this.y4 = ko0Var;
            ko0Var.k = true;
            int M2 = cn.M(48.0f);
            ko0Var.d = M2;
            ko0Var.e = M2;
            ko0Var3 = new ko0(lb5Var2, lb5Var2, lb5Var2);
            this.z4 = ko0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            ko0Var = new ko0(d, d, d);
            this.y4 = ko0Var;
            ko0Var2 = new ko0(d, d, d);
            this.A4 = ko0Var2;
            ko0Var3 = new ko0(d, d, d);
            this.z4 = ko0Var3;
        }
        ko0 ko0Var4 = new ko0(d, d, d);
        this.B4 = ko0Var4;
        ka5 ka5Var = this.glassEngine;
        ko0Var2.j = ka5Var;
        ko0Var.j = ka5Var;
        ko0Var3.j = ka5Var;
        ko0Var4.j = ka5Var;
    }

    public static void F4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = J4;
        if (!zArr[i]) {
            pq7 v1 = pq7.v1(i);
            if (v1.p2 == 0 && !v1.getUserConfig().W) {
                SharedPreferences sharedPreferences = pq7.v1(v1.currentAccount).c4;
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
                v1.p2 = 4;
                for (int i2 = 0; i2 < 3; i2++) {
                    TLMethod_account_getNotifySettings tLMethod_account_getNotifySettings = new TLMethod_account_getNotifySettings();
                    if (i2 == 0) {
                        tLMethod_account_getNotifySettings.peer = new TLRPC.TL_inputNotifyChats();
                    } else if (i2 == 1) {
                        tLMethod_account_getNotifySettings.peer = new TLRPC.TL_inputNotifyUsers();
                    } else {
                        tLMethod_account_getNotifySettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                    }
                    v1.getConnectionsManager().sendRequest(tLMethod_account_getNotifySettings, new vl7(v1, i2, (byte) 1));
                }
                v1.getConnectionsManager().sendRequest(new TLMethod_account_getReactionsNotifySettings(), new zk7(v1, (byte) 6));
            }
            if (!v1.getUserConfig().X && !v1.q2) {
                v1.q2 = true;
                v1.getConnectionsManager().sendRequest(new TLMethod_account_getContactSignUpNotification(), new zk7(v1, (byte) 12));
            }
            v1.h3(0, 0, 100, true, null);
            if (v1.s.isEmpty() && !TextUtils.isEmpty(v1.z3)) {
                TLMethod_help_getRecentMeUrls tLMethod_help_getRecentMeUrls = new TLMethod_help_getRecentMeUrls();
                tLMethod_help_getRecentMeUrls.referer = v1.z3;
                v1.getConnectionsManager().sendRequest(tLMethod_help_getRecentMeUrls, new zk7(v1, (byte) 5));
            }
            v1.s3(0, hwc.h(i).f(), false);
            j03.r(i).f();
            x57.e0(i).x(false);
            cn.h3(new kg3(k5Var, (byte) 6), 200L);
            Iterator it = v1.E3.iterator();
            while (it.hasNext()) {
                x57.e0(i).f1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public static void J3(yx1 yx1Var, fi7 fi7Var) {
        CharSequence charSequence;
        if (fi7Var != null && fi7Var.A2()) {
            try {
                if (!TextUtils.isEmpty(fi7Var.z)) {
                    charSequence = fi7Var.z;
                } else {
                    charSequence = fi7Var.v;
                }
                CharSequence z1 = cn.z1(charSequence, fi7Var.b2, null);
                if (z1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                    fx4[] fx4VarArr = (fx4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fx4.class);
                    if (fx4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(fx4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(fx4VarArr[0]);
                        for (int i = 1; i < fx4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(fx4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(fx4VarArr[i]);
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
                        yx1Var.Ub(fi7Var.P1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public static cm3 u3(fq3 fq3Var) {
        cq3 cq3Var = fq3Var.a;
        for (int i = 0; i < cq3Var.getChildCount(); i++) {
            View childAt = cq3Var.getChildAt(i);
            if (childAt instanceof cm3) {
                cm3 cm3Var = (cm3) childAt;
                if (cm3Var.T()) {
                    return cm3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        yo3 yo3Var = this.K3;
        if (yo3Var != null && yo3Var.c()) {
            return this.K3.e;
        }
        return 0.0f;
    }

    public final void A4() {
        pq7.v1(this.currentAccount).A4(0L, "PREMIUM_CHRISTMAS");
        y5();
        w51 G = d61.b0(this).G(2131624048, 4, xo6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void A5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.A5(boolean, boolean):void");
    }

    public final float B3() {
        return -cn.Y1(this.b.e, cn.M(4.0f), cn.M(48.0f));
    }

    public final void B4() {
        pq7.v1(this.currentAccount).A4(0L, "PREMIUM_RESTORE");
        y5();
    }

    public final void B5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.B5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final upb C3() {
        return getMessagesController().R1();
    }

    public final void C4() {
        String str;
        pq7 v1 = pq7.v1(this.currentAccount);
        if (this.F3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        v1.A4(0L, str);
        y5();
    }

    public final void C5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        wy4 wy4Var = this.x0;
        if (wy4Var != null) {
            wy4Var.setTranslationY(f);
        }
        wy4 wy4Var2 = this.y0;
        if (wy4Var2 != null) {
            wy4Var2.setTranslationY(f - cn.M(52.0f));
            ws5 ws5Var = this.t0;
            if (ws5Var != null) {
                ws5Var.setTranslationY(f - cn.M(52.0f));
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
            zp3 zp3Var = (zp3) this.fragmentView;
            zp3Var.removeView(undoViewArr[0]);
            zp3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void D4() {
        pq7.v1(this.currentAccount).A4(0L, "USERPIC_SETUP");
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
        wy4 wy4Var = this.x0;
        if (wy4Var != null) {
            wy4Var.e(z2, z);
        }
        wy4 wy4Var2 = this.y0;
        if (wy4Var2 != null) {
            wy4Var2.e(z2, z);
        }
    }

    public final vp7 E3() {
        fq3[] fq3VarArr = this.i0;
        if (fq3VarArr != null && fq3VarArr[0] != null) {
            ArrayList U0 = getMessagesController().U0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < U0.size()) {
                return (vp7) U0.get(i);
            }
        }
        return null;
    }

    public final void E4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.E4():void");
    }

    public final void E5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.r0 != null) {
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().K.size()) {
                        if (getFileLoader().V(((fi7) getDownloadController().K.get(i2)).W0())) {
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
                c8 c8Var = this.s0;
                if (z5) {
                    if (z4) {
                        i = 2131748244;
                    } else {
                        i = 2131748243;
                    }
                } else {
                    i = 2131748242;
                }
                c8Var.setSubtext(xo6.M0(i, null));
                this.r0.b(z5, z4, z);
            }
        }
    }

    @Override
    public final lb5 F() {
        return this.w4;
    }

    public final boolean F3() {
        if (!this.q2 && this.W0 == 0 && this.d3 == 0 && this.b3 == 0) {
            pq7 messagesController = getMessagesController();
            messagesController.getClass();
            if (yxa.m1 && messagesController.W.f(2305843009213693953L) != null) {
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
                i = l8c.p8;
            } else {
                i = l8c.I8;
            }
            int themedColor = getThemedColor(i);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i3 = l8c.s8;
            aVar.L(or2.f(this.C1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(or2.f(this.C1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.b3 == 0 && this.d3 == 0) {
                i2 = l8c.n8;
            } else {
                i2 = l8c.H8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(or2.f(this.C1, themedColor2, getThemedColor(l8c.t8)), false);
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
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], dialog)) {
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
        if (getMessagesController().y2(j2) || getMessagesController().F2(j2)) {
            pq7 messagesController = getMessagesController();
            et7 messagesStorage = messagesController.getMessagesStorage();
            tn7 tn7Var = new tn7(messagesController, j2);
            pv3 pv3Var = messagesStorage.a;
            ij2 ij2Var = new ij2(messagesStorage, j2, tn7Var, (byte) 5);
            j2 = j2;
            pv3Var.b(ij2Var);
        }
        getMessagesController().A3(j2, 0L);
        pq7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.v3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        txa txaVar;
        int i;
        oo3 oo3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (oo3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            H5();
            if (arrayList.isEmpty()) {
                if (this.W0 == 3 && this.k2 == null) {
                    i = 2131750493;
                } else {
                    i = 2131745222;
                }
                String M0 = xo6.M0(i, null);
                boolean z = this.Z3;
                boolean isEmpty = arrayList.isEmpty();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.R(M0, true, 350L, m93.h);
                }
                if (this.G1.getTag() != null) {
                    this.G1.R0(false, false, false);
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
                    if (!this.f4 && (txaVar = this.L2) != null) {
                        this.f4 = true;
                        String M02 = xo6.M0(2131744982, null);
                        txaVar.j();
                        txaVar.J = M02;
                        ((p5b) txaVar.a[0].f).l(M02, false);
                        fka fkaVar = new fka(txaVar, (byte) 15);
                        txaVar.K = fkaVar;
                        cn.h3(fkaVar, 1000L);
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
                    long P1 = getMessagesController().P1(longValue);
                    if (P1 <= 0 && longValue > 0) {
                        P1 = km3.j(getMessagesController().S2(longValue));
                    }
                    j += P1;
                }
                this.H1.i(i2, j, true);
                this.G1.Q2();
                boolean z2 = this.Z3;
                boolean isEmpty2 = arrayList.isEmpty();
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(xo6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.R(xo6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, m93.h);
                }
            }
            this.Z3 = arrayList.isEmpty();
        } else if (this.W0 == 10) {
            I3(arrayList.isEmpty());
        }
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().y2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof cm3) {
                ((cm3) view).a0(false, true);
            } else if (view instanceof tc9) {
                ((tc9) view).u(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof cm3) {
            ((cm3) view).a0(true, true);
        } else if (view instanceof tc9) {
            ((tc9) view).u(true, true);
        }
        return true;
    }

    public final void H3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        ag0 ag0Var = this.j1;
        if (ag0Var != null) {
            ag0Var.c(true, 0.0f);
        }
        up3 up3Var = this.D0;
        if (up3Var != null) {
            up3Var.c(l8c.E8, l8c.C8, l8c.D8, l8c.F8, l8c.X5);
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
            fq3[] fq3VarArr = this.i0;
            if (i2 >= fq3VarArr.length) {
                break;
            }
            fq3 fq3Var = fq3VarArr[i2];
            if (fq3Var != null) {
                fq3Var.a.P0(true);
            }
            i2++;
        }
        if (this.O) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, cn.M(i + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new un3(this, max, (byte) 1));
        this.A3.addListener(new hp3(this, max, (byte) 0));
        this.A3.setInterpolator(m93.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                vp7 vp7Var = (vp7) arrayList.get(i3);
                go4.H0(vp7Var, vp7Var.g, vp7Var.b, vp7Var.c, vp7Var.n, vp7Var.m, vp7Var.h, vp7Var.i, vp7Var.j, false, false, true, true, false, this, null);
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
                fq3[] fq3VarArr2 = this.i0;
                if (i4 >= fq3VarArr2.length) {
                    break;
                }
                fq3VarArr2[i4].d.L = z2;
                i4++;
            }
        }
        int i5 = pq7.A5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        O5(196608 | i6, true);
    }

    public final boolean H4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.H4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void H5() {
        txa txaVar = this.L2;
        if (txaVar != null) {
            int i = this.currentAccount;
            txaVar.h(i);
            txaVar.d = hwc.h(k5.a(i).a).e();
            ArrayList arrayList = txaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            d34 d34Var = txaVar.a[0];
            if (txaVar.b == 1) {
                ((p5b) d34Var.e).l(txaVar.c(d34Var), false);
            }
        }
    }

    @Override
    public final List I() {
        return Arrays.asList(new zt4(xo6.M0(2131751571, null)), new zt4(xo6.M0(2131751999, null), new gn3(this, (byte) 28)), new zt4(xo6.M0(2131751572, null), new gn3(this, (byte) 29)));
    }

    public final void I2(nq4 nq4Var) {
        np3 np3Var;
        if (this.v3 && (np3Var = this.G0) != null) {
            ArrayList arrayList = np3Var.G0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (nq4Var.b((nq4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(nq4Var);
            tp3 tp3Var = this.b0;
            ArrayList arrayList2 = tp3Var.K;
            arrayList2.add(nq4Var);
            tp3Var.N = arrayList2.size() - 1;
            tp3Var.f();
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
                ws5 ws5Var = this.t0;
                if (ws5Var != null) {
                    ws5Var.f(true);
                }
                ws5 ws5Var2 = this.u0;
                if (ws5Var2 != null) {
                    ws5Var2.f(true);
                }
            }
        }
    }

    public final boolean I4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (user != null && !uwc.B(user) && !uwc.z(user)) {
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
                fi7 fi7Var = (fi7) obj;
                if (fi7Var.I0() != null && fi7Var.I0().size >= 157286400) {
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
            fi7 fi7Var2 = (fi7) obj2;
            if (fi7Var2.I0() != null && fi7Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().R3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && s48.A0(parentActivity)) {
                if (z) {
                    showDialog(new s48(parentActivity, !hkf.a(), new sn3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ef efVar = el.v(parentActivity, new fn3(this, (byte) 1)).a;
                    this.Y1 = efVar;
                    showDialog(efVar);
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
            } else if ((i <= 28 || g41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
        i01 j = j19.j(getParentActivity(), false, 1, null);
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
        if (yxa.m1) {
            i2 = 2131231004;
        } else {
            i2 = 2131231008;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = xo6.M0(2131748318, null);
        } else {
            str = null;
        }
        if (yxa.m1) {
            i3 = 2131746807;
        } else {
            i3 = 2131748963;
        }
        CharSequence[] charSequenceArr = {str, xo6.M0(i3, null)};
        j50 j50Var = new j50(this, (byte) 1);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = j50Var;
        showDialog(j);
    }

    public final void J5(TLRPC.User user, boolean z) {
        pn pnVar;
        h8c h8cVar;
        vo3 vo3Var = this.I0;
        pn pnVar2 = null;
        if (vo3Var != null && (pnVar = vo3Var.e0) != null && vo3Var.u0 != null) {
            Long i = uwc.i(user);
            if (i != null) {
                pnVar.j(i.longValue(), z);
                pnVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    pq7.v1(vo3Var.f);
                    if (pq7.I2(user)) {
                        if (vo3Var.R0 == null) {
                            vo3Var.R0 = vo3Var.getContext().getResources().getDrawable(2131232322).mutate();
                            vo3Var.R0 = new qn(cn.M(18.0f), cn.M(18.0f), vo3Var.R0);
                        }
                        Drawable drawable = vo3Var.R0;
                        int i2 = l8c.ii;
                        gq3 gq3Var = vo3Var.i0;
                        if (gq3Var != null) {
                            h8cVar = gq3Var.getResourceProvider();
                        } else {
                            h8cVar = null;
                        }
                        n9c.x(vo3Var, drawable, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
                        pnVar.g(vo3Var.R0, z);
                        pnVar.m(false, z);
                    }
                }
                pnVar.g(null, z);
                pnVar.m(false, z);
            }
            pnVar.k(Integer.valueOf(vo3Var.f(l8c.ii)));
            vo3Var.d0.invalidate();
        }
        if (this.I3 != null && this.actionBar != null) {
            Long i3 = uwc.i(user);
            this.G3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.I3.j(i3.longValue(), z);
                this.I3.m(z2, z);
                if (z2) {
                    this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new ln3(this, (byte) 1));
                xja.r(this.currentAccount);
            } else {
                if (user != null) {
                    pq7.v1(this.currentAccount);
                    if (pq7.I2(user)) {
                        if (this.P3 == null) {
                            this.P3 = getParentActivity().getResources().getDrawable(2131232322).mutate();
                            this.P3 = new qn(cn.M(18.0f), cn.M(18.0f), this.P3);
                        }
                        Drawable drawable2 = this.P3;
                        int themedColor = getThemedColor(l8c.ii);
                        this.H4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.I3.g(this.P3, z);
                        this.I3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new ln3(this, (byte) 2));
                        xja.r(this.currentAccount);
                    }
                }
                this.I3.g(null, z);
                this.I3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            pn pnVar3 = this.I3;
            int i4 = l8c.ii;
            pnVar3.k(Integer.valueOf(getThemedColor(i4)));
            ap apVar = this.J3;
            if (apVar != null) {
                apVar.setColor(getThemedColor(i4));
            }
            ap3 ap3Var = this.Q0;
            if (ap3Var != null && (ap3Var.getContentView() instanceof xja)) {
                p5b titleTextView = this.actionBar.getTitleTextView();
                xja xjaVar = (xja) this.Q0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    pn pnVar4 = this.I3;
                    if (rightDrawable == pnVar4) {
                        pnVar2 = pnVar4;
                    }
                }
                xjaVar.x(pnVar2, titleTextView);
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
                txa txaVar = new txa(getParentActivity(), getResourceProvider());
                this.L2 = txaVar;
                txaVar.setLayoutClickListener(new ln3(this, (byte) 11));
                this.L2.setOnModeChangeListener(new mn3(this, (byte) 11));
                oo3 oo3Var = this.G1;
                txa txaVar2 = this.L2;
                if (txaVar2 == null) {
                    oo3Var.getClass();
                } else {
                    oo3Var.y2 = txaVar2;
                    oo3Var.addView(txaVar2, 0, mgf.e(-1, 48, 51));
                    oo3Var.Y3 = false;
                    oo3Var.U();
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
                    txa txaVar3 = this.L2;
                    txaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        txaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        txa txaVar4 = this.L2;
                        txaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            txaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            oo3 oo3Var2 = this.G1;
            if (G3()) {
                i = 2131754447;
            } else {
                i = 2131745015;
            }
            oo3Var2.setOverrideHint(xo6.M0(i, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.s2(false, false);
            }
            H5();
        }
    }

    public final void K3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.K3(int):void");
    }

    public final void K4(android.view.View r27, int r28, defpackage.to9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.K4(android.view.View, int, to9):void");
    }

    public final void K5() {
        boolean p5 = getMessagesController().p5();
        if (this.U3 != p5) {
            C5();
            if (!this.U3 && p5 && this.t0 != null && (j03.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = p5;
        }
        wy4 wy4Var = this.x0;
        if (wy4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            wy4Var.setImageResource(2131231204);
            this.x0.setContentDescription(xo6.M0(2131751277, null));
            return;
        }
        wy4Var.setImageResource(2131231113);
        this.x0.setContentDescription(xo6.M0(2131747901, null));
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
                    sb.append(xo6.M0(2131745460, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = km3.k(i2, longValue);
                    } else {
                        r = km3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return xo6.a0(null, null, 2131744992, sb.toString());
        }
        return xo6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, to9 to9Var) {
        lfa lfaVar;
        long j;
        lfa lfaVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof fr3) && to9Var.d(i) != 21) {
            if (!this.actionBar.D() && !cn.S1() && !this.q2 && (view instanceof cm3)) {
                cm3 cm3Var = (cm3) view;
                if (!getMessagesController().y2(cm3Var.getDialogId()) && !this.K3.c() && cm3Var.W(f)) {
                    return k5(cm3Var);
                }
            }
            yo3 yo3Var = this.K3;
            if (yo3Var == null || !yo3Var.c()) {
                np3 np3Var = this.G0;
                boolean z = true;
                if (np3Var != null && to9Var == (lfaVar2 = np3Var.h0)) {
                    Object I = lfaVar2.I(i);
                    np3 np3Var2 = this.G0;
                    if (!np3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = xo6.M0(2131751977, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                efVar.X = xo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, px4.i(this.currentAccount, chat, false));
                            } else {
                                efVar.X = xo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                efVar.X = xo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, xo6.M0(2131745460, null));
                            } else {
                                efVar.X = xo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, j03.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            efVar.X = xo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, j03.m(0, a2.first_name, a2.last_name));
                            E = km3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(xo6.M0(2131751978, null), new l32(this, E, (byte) 1));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        showDialog(efVar);
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            n9c.X(textView, l8c.k7, getResourceProvider());
                        }
                        return true;
                    }
                    np3Var = np3Var2;
                }
                if (np3Var != null && to9Var == (lfaVar = np3Var.h0)) {
                    if (this.q2) {
                        K4(view, i, to9Var);
                        return false;
                    }
                    if ((view instanceof tc9) && !lfaVar.N(i)) {
                        j = ((tc9) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        p5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((rq3) to9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && P5(dialog.id)) {
                                if (this.W0 == 1 && l3() && this.r2 && getMessagesController().y2(dialog.id)) {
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
                                    qkc qkcVar = new qkc(bundle);
                                    qkcVar.P0 = this;
                                    presentFragment(qkcVar);
                                    return false;
                                }
                                H2(dialog.id, view);
                                G5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            J4(view);
                            return false;
                        } else if (!this.actionBar.D() || !P3(dialog)) {
                            p5(dialog.id, view);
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
        vo3 vo3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i3;
        vo3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.O && !this.Q) {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-cn.M(81.0f))) - cn.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                vo3 vo3Var2 = this.I0;
                vo3Var2.setClipTop((int) (cn.m - vo3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.R) / cn.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (!this.O && this.Q) {
                this.I0.setTranslationY((-cn.M(81.0f)) - cn.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            } else {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - cn.M(8.0f));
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
            aVar.getTitlesContainer().setPivotY(cn.m);
            this.actionBar.getTitlesContainer().setPivotX(cn.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-cn.M(30.0f));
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
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + cn.M(9.0f) + cn.M(7.0f) + cn.M(2.0f));
        }
        int i = (this.d3 > 0L ? 1 : (this.d3 == 0L ? 0 : -1));
        int i2 = this.p4;
        if (i != 0) {
            return cn.M(72.0f) + i2;
        }
        return i2 + this.r4;
    }

    public final boolean M3() {
        if (this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().o2()) {
            return true;
        }
        return false;
    }

    public final void M4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (hwc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new d53((byte) 12));
        g76 K = g76.K(this, view);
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
                int i3 = l8c.c6;
                Drawable W = l8c.W(getThemedColor(i3), 0, 0);
                j9c M = n9c.M(i3);
                h8c resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                n9c.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = hwc.h(intValue).f();
                le0 le0Var = new le0((h8c) null);
                le0Var.q(f);
                sp3 sp3Var = new sp3(this, getParentActivity(), z);
                linearLayout.addView(sp3Var, mgf.t(34, 34, 16, 12, 0, 0, 0));
                yg0 yg0Var = new yg0(getParentActivity());
                if (z) {
                    yg0Var.setScaleX(0.833f);
                    yg0Var.setScaleY(0.833f);
                }
                yg0Var.setRoundRadius(cn.M(16.0f));
                yg0Var.getImageReceiver().d = intValue;
                yg0Var.g(f, le0Var);
                sp3Var.addView(yg0Var, mgf.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                n9c.X(textView, l8c.d5, getResourceProvider());
                textView.setText(uwc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, mgf.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new wf(this, intValue, K, (byte) 7));
                K.r(linearLayout, mgf.o(230, 48));
            }
        }
        ShapeDrawable Z = l8c.Z(cn.M(24.0f), getThemedColor(l8c.X5));
        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
        K.G.set(-cn.M(4.0f), -cn.M(4.0f), -cn.M(4.0f), -cn.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -cn.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        boolean z3;
        upb C3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.I0 != null && this.M == null) {
            yo3 yo3Var = this.K3;
            if ((yo3Var == null || !yo3Var.c()) && !this.v3 && (aVar = this.actionBar) != null && !aVar.D() && !this.q2) {
                svb svbVar = svb.K2;
                int i2 = 0;
                if ((svbVar != null && svbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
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
                    vo3 vo3Var = this.I0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    vo3Var.p(z, z5);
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
                        ofFloat.addUpdateListener(new xg0(this, (byte) 3));
                        this.N.addListener(new zi2(this, (byte) 13));
                        this.N.setDuration(200L);
                        this.N.setInterpolator(m93.f);
                        this.N.start();
                    } else {
                        vo3 vo3Var2 = this.I0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        vo3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new mp3(this, f5, z3, f3));
                        this.M.addListener(new ep3(this, z3, (byte) 2));
                        this.M.setDuration(200L);
                        this.M.setInterpolator(m93.f);
                        this.M.start();
                        return;
                    }
                    this.O = z3;
                    vo3 vo3Var3 = this.I0;
                    if ((z3 || this.P) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    vo3Var3.setVisibility(i3);
                    if (!z3) {
                        e5(0.0f);
                    } else {
                        this.D3 = -cn.M(81.0f);
                        e5(-x3());
                    }
                    while (true) {
                        fq3[] fq3VarArr = this.i0;
                        if (i2 >= fq3VarArr.length) {
                            break;
                        }
                        fq3 fq3Var = fq3VarArr[i2];
                        if (fq3Var != null) {
                            fq3Var.a.requestLayout();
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
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (N0 != null && !hh2.l(N0)) {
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
            ((vj9) ((le0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.k4 == null) {
            m06 m06Var = new m06(0, true, true);
            this.k4 = m06Var;
            m06Var.L = true;
            m06Var.a = this;
            m06Var.b = new rp3(this);
            getMediaDataController().A();
            getMessagesController().p3();
            getMessagesController().s3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(hwc.h(this.currentAccount).e()));
        if (a2 == null) {
            a2 = hwc.h(this.currentAccount).f();
        }
        if (a2 == null) {
            return;
        }
        a52 a52Var = this.k4.c;
        if (a52Var != null) {
            a52Var.N();
        }
        m06 m06Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        m06Var2.n(z, new gn3(this, (byte) 5), new in3(this, (byte) 0), 0);
    }

    public final void N5(int i, boolean z) {
        boolean z2;
        if (this.D0 != null && this.W0 == 0 && !this.q2) {
            this.X3 = i;
            vp7 E3 = E3();
            this.X3 = -1;
            boolean z3 = false;
            if (E3 != null && getMessagesController().U0().size() > 1 && getMessagesController().x2(E3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            up3 up3Var = this.D0;
            if (z && up3Var.getVisibility() == 0) {
                z3 = true;
            }
            up3Var.m(z2, z3);
        }
    }

    public final void O2() {
        int themedColor;
        n09 n09Var;
        ko3 ko3Var;
        lfa lfaVar;
        b9c b9cVar;
        np3 np3Var = this.G0;
        if (np3Var != null && (lfaVar = np3Var.h0) != null && (b9cVar = lfaVar.o0) != null) {
            int childCount = b9cVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = b9cVar.getChildAt(i);
                if (childAt instanceof qs5) {
                    qs5 qs5Var = (qs5) childAt;
                    le0 le0Var = qs5Var.c;
                    boolean D = km3.D(qs5Var.f);
                    int i2 = qs5Var.h;
                    if (D) {
                        TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(qs5Var.f));
                        qs5Var.e = a2;
                        le0Var.q(a2);
                    } else {
                        le0Var.p(pq7.v1(i2).N0(Long.valueOf(-qs5Var.f)));
                        qs5Var.e = null;
                    }
                    qs5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                fq3[] fq3VarArr = this.i0;
                if (i3 >= fq3VarArr.length) {
                    break;
                }
                fq3 fq3Var = fq3VarArr[i3];
                if (fq3Var != null && (ko3Var = fq3Var.n) != null) {
                    ko3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(l8c.A8), true);
            this.actionBar.N(getThemedColor(l8c.y8), false, true);
            this.actionBar.N(getThemedColor(l8c.z8), true, true);
            this.actionBar.O(getThemedColor(l8c.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(l8c.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            pn pnVar = this.I3;
            if (pnVar != null) {
                pnVar.k(Integer.valueOf(themedColor2));
            }
            ap apVar = this.J3;
            if (apVar != null) {
                apVar.setColor(themedColor2);
            }
        }
        fr3 fr3Var = this.R1;
        if (fr3Var != null) {
            l8c.G1(fr3Var.getBackground(), l8c.v0(null, l8c.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(l8c.p8));
        }
        oo3 oo3Var = this.G1;
        if (oo3Var != null) {
            oo3Var.updateColors();
        }
        up3 up3Var = this.D0;
        if (up3Var != null) {
            io0 io0Var = up3Var.J0;
            if (io0Var != null) {
                io0Var.updateColors();
            }
            ir0 ir0Var = up3Var.D0;
            if (ir0Var != null) {
                ir0Var.e();
            }
            up3Var.invalidate();
        }
        pq4 pq4Var = this.f0;
        if (pq4Var != null) {
            pq4Var.updateColors();
        }
        np3 np3Var2 = this.G0;
        if (np3Var2 != null && (n09Var = np3Var2.v0) != null) {
            n09Var.c();
        }
        y5d y5dVar = this.e0;
        if (y5dVar != null) {
            y5dVar.updateColors();
        }
        kea keaVar = this.d0;
        if (keaVar != null) {
            keaVar.updateColors();
        }
        if (this.O0 != null) {
            int p = or2.p(getThemedColor(l8c.X5), 100);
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
        wy4 wy4Var = this.x0;
        if (wy4Var != null) {
            wy4Var.updateColors();
        }
        wy4 wy4Var2 = this.y0;
        if (wy4Var2 != null) {
            wy4Var2.updateColors();
        }
        int i4 = l8c.X5;
        this.x4.a(getThemedColor(i4));
        jq3 jq3Var = this.O1;
        if (jq3Var != null) {
            jq3Var.updateColors();
        }
        iq3 iq3Var = this.P1;
        if (iq3Var != null) {
            iq3Var.setColor(l8c.v0(null, i4, false));
        }
        mo3 mo3Var = this.M1;
        if (mo3Var != null) {
            mo3Var.updateColors();
        }
        mo3 mo3Var2 = this.K1;
        if (mo3Var2 != null) {
            mo3Var2.updateColors();
        }
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        vo3 vo3Var = this.I0;
        if (vo3Var != null) {
            vo3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(l8c.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        tp3 tp3Var = this.b0;
        if (tp3Var != null) {
            tp3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
        if (!uwc.w(a2)) {
            return false;
        }
        ArrayList m = pq7.v1(this.currentAccount).m4.m(-a2.id);
        if ((m != null && !m.isEmpty()) || !pq7.v1(this.currentAccount).m4.f(-a2.id)) {
            return false;
        }
        return true;
    }

    public final void O4() {
        if (!this.U3) {
            ws5 ws5Var = this.u0;
            if (ws5Var != null) {
                if (ws5Var.c0) {
                    return;
                }
                cn.F2(ws5Var);
            }
            SpannableStringBuilder R2 = cn.R2(xo6.N0("StoriesPremiumHint2").replace('\n', ' '), l8c.pj, 0, new rn3(this, (byte) 16), null);
            ws5 ws5Var2 = new ws5(getParentActivity(), 2);
            ws5Var2.s(8.0f);
            ws5Var2.d = 8000L;
            ws5Var2.j(true);
            ws5Var2.r(true);
            ws5Var2.h = cn.q.x - cn.M(148.0f);
            ws5Var2.v(R2);
            ws5Var2.p(1.0f, -40.0f);
            ws5Var2.i(getThemedColor(l8c.oj));
            this.u0 = ws5Var2;
            ws5Var2.setTranslationY((-this.p4) - this.r4);
            ((ViewGroup) this.fragmentView).addView(this.u0, mgf.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.u0.y();
            return;
        }
        ws5 ws5Var3 = this.t0;
        if (ws5Var3 != null) {
            ws5Var3.f(true);
        }
        zz n = pq7.v1(this.currentAccount).R1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new rh6(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        svb D = svb.D(getParentActivity(), this.currentAccount);
        D.y = new po3(this);
        D.R(null);
    }

    public final void O5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.O5(int, boolean):void");
    }

    public final void P2() {
        cn.h3(new gn3(this, (byte) 7), 300L);
    }

    public final boolean P3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.i0[0].s;
            vp7 vp7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                vp7[] vp7VarArr = getMessagesController().Q;
                if (this.i0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                vp7Var = vp7VarArr[c];
            }
            if (vp7Var != null) {
                if (vp7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean P4(fq3 fq3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat b1;
        if (fq3Var != null && dialog != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(dialog.id))) {
                if (S3(fq3Var)) {
                    return true;
                }
                vp7 z3 = z3(fq3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = pq7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (km3.B(j) && (b1 = pq7.v1(i3).b1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = b1.user_id;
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
        TLRPC.Chat N0;
        oo3 oo3Var;
        if ((this.X0 <= 1 && ((oo3Var = this.G1) == null || oo3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !km3.y(j) || (N0 = getMessagesController().N0(Long.valueOf(-j))) == null || hh2.N(N0) || !N0.slowmode_enabled) {
            return true;
        }
        el.r0(this, xo6.M0(2131744834, null), xo6.M0(2131744826, null), null);
        return false;
    }

    public final boolean Q2(fq3 fq3Var) {
        if (!this.K3.c()) {
            int i = (int) (-this.R);
            int x3 = x3();
            int y3 = y3();
            if (i != 0 && i != x3 && i != y3 && fq3Var.a.canScrollVertically(-1)) {
                if (y3 < i && i < x3) {
                    int M = cn.M(48.0f);
                    int i2 = i - y3;
                    int i3 = M / 2;
                    lr lrVar = fq3Var.b;
                    if (i2 < i3) {
                        lrVar.z(-i2);
                        return true;
                    }
                    lrVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.z3 != 1.0f) {
                    f = Utilities.i((-this.R) / cn.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.I0.F0 ? 1 : (f == this.I0.F0 ? 0 : -1));
                lr lrVar2 = fq3Var.b;
                if (i4 < 0) {
                    lrVar2.z(-i);
                    return true;
                }
                lrVar2.z(y3 - i);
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
            pq7 messagesController = getMessagesController();
            vp7[] vp7VarArr = getMessagesController().Q;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.x2(vp7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(fq3 fq3Var) {
        if (fq3Var == null) {
            return false;
        }
        if (S3(fq3Var)) {
            return true;
        }
        vp7 z3 = z3(fq3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = pq7.A5;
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
            if (km3.y(j)) {
                long j2 = -j;
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j2));
                if (hh2.T(N0) && !N0.megagroup) {
                    if (!this.v2) {
                        TLRPC.Chat N02 = pq7.v1(this.currentAccount).N0(Long.valueOf(j2));
                        if ((hh2.n(N02) || N02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xo6.M0(2131745149, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    int i3 = this.Y0;
                    if (i3 == 3) {
                        efVar.X = xo6.M0(2131743535, null);
                    } else if (i3 == 2) {
                        efVar.X = xo6.M0(2131746148, null);
                    } else {
                        efVar.X = xo6.M0(2131752376, null);
                    }
                    alertDialog$Builder.g(xo6.M0(2131747393, null), null);
                    showDialog(efVar);
                    return false;
                }
                return true;
            } else if (km3.B(j)) {
                if (this.Y0 != 0 || this.Z0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = xo6.M0(2131745149, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    int i4 = this.Y0;
                    if (i4 == 3) {
                        efVar2.X = xo6.M0(2131743534, null);
                    } else if (i4 != 0) {
                        efVar2.X = xo6.M0(2131746737, null);
                    } else {
                        efVar2.X = xo6.M0(2131748743, null);
                    }
                    alertDialog$Builder2.g(xo6.M0(2131747393, null), null);
                    showDialog(efVar2);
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
            if (hh2.r0(chat)) {
                getMessagesController().V(0, j, z2);
            } else {
                getMessagesController().e0(-j, getMessagesController().a2(Long.valueOf(getUserConfig().e())), null, z2, false);
            }
        } else {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        }
        if (cn.S1()) {
            getNotificationCenter().k(j38.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        et2 et2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        jq3 jq3Var = this.O1;
        if (jq3Var != null && (et2Var = this.V1) != null && (chatFull = this.f3) != null) {
            if (this.d3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            jq3Var.j(et2Var, z2, z);
            this.V1.setTitle(xo6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean S3(fq3 fq3Var) {
        if (fq3Var != null && Q3(fq3Var.s)) {
            return true;
        }
        return false;
    }

    public final void S4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void T2(defpackage.fq3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.T2(fq3):void");
    }

    public final void T3() {
        d51 d51Var = new d51(getParentActivity(), this.resourceProvider);
        d51Var.h(2131624009, new String[0]);
        d51Var.b.setText(xo6.M0(2131742154, null));
        w51.g(this, d51Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, vp7 vp7Var, int i, boolean z2) {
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
        if (vp7Var != null) {
            int i5 = vp7Var.j.get(j, Integer.MIN_VALUE);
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
        if (vp7Var != null) {
            LongSparseIntArray longSparseIntArray = vp7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().K3(vp7Var);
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
                    fq3 fq3Var = this.i0[0];
                    ho3 ho3Var = fq3Var.c;
                    if (fq3Var.s == 0 && F3() && this.i0[0].w == 2) {
                        i4 = 1;
                    }
                    ho3Var.g1(i4, (int) this.R);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    cn.h3(new gn3(this, (byte) 26), 200L);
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
        htc G = this.G0.u0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e m0 = nu0.m0(i2, j);
            if (m0 == null) {
                m0 = ProfileActivity.m3(j);
            }
            presentFragment(m0);
        } else if (obj instanceof fi7) {
            fi7 fi7Var = (fi7) obj;
            Bundle bundle = new Bundle();
            int i3 = (fi7.E0(fi7Var.k) > 0L ? 1 : (fi7.E0(fi7Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = fi7Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", fi7.E0(message));
            } else {
                bundle.putLong("chat_id", -fi7.E0(message));
            }
            bundle.putInt("message_id", fi7Var.i1());
            yx1 yx1Var = new yx1(bundle);
            J3(yx1Var, fi7Var);
            presentFragment(yx1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(l8c.X5));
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
                fq3[] fq3VarArr = this.i0;
                if (i < fq3VarArr.length) {
                    fq3 fq3Var = fq3VarArr[i];
                    if (fq3Var != null) {
                        cq3 cq3Var = fq3Var.a;
                        cq3Var.setPadding(0, cq3Var.j3, 0, M2);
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
        gfa gfaVar = this.G0.u0;
        if (i >= gfaVar.d0 && i < gfaVar.e0) {
            htc G = gfaVar.G(i);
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
            String M0 = xo6.M0(2131754133, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.a0(null, null, 2131754132, "\"" + uwc.r(user) + "\"");
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            alertDialog$Builder.j(xo6.M0(2131745882, null), new lb2(this, (TLRPC.User) obj, (byte) 25));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        fq3[] fq3VarArr = this.i0;
        if (fq3VarArr != null && !this.X1) {
            for (fq3 fq3Var : fq3VarArr) {
                if (fq3Var.getVisibility() == 0) {
                    if (z) {
                        fo3 fo3Var = fq3Var.y;
                        fo3Var.D();
                        fo3Var.A = true;
                    }
                    fq3Var.b(z);
                    T2(fq3Var);
                }
            }
        }
        up3 up3Var = this.D0;
        if (up3Var != null && up3Var.getVisibility() == 0) {
            this.D0.d();
        }
    }

    public final void W2() {
        ee2 ee2Var = this.D1;
        if (ee2Var != null) {
            ee2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + cn.M(9.0f) + cn.M(7.0f));
        }
    }

    public final void W3(fq3 fq3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof vh5) {
            return;
        }
        boolean z = view instanceof cm3;
        if (z) {
            cm3 cm3Var = (cm3) view;
            if (cm3Var.q2) {
                q5(cm3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, fq3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof c5c)) {
            fq3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = ax2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            jp5 jp5Var = new jp5(m);
            jp5Var.a0 = new io3(this);
            presentFragment(jp5Var);
            return;
        }
        if ((view instanceof fr3) && ((i2 = fq3Var.s) == 7 || i2 == 8)) {
            pq3 pq3Var = (pq3) fq3Var.d.Q.get(0);
            if (pq3Var != null && pq3Var.a == 17) {
                tL_chatlists_chatlistUpdates = pq3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                vp7 vp7Var = getMessagesController().Q[fq3Var.s - 7];
                if (vp7Var != null) {
                    int i5 = vp7Var.a;
                    ?? k11Var = new k11(this, false);
                    k11Var.S1 = -1;
                    k11Var.W1 = "";
                    k11Var.X1 = new ArrayList();
                    k11Var.Z1 = "";
                    k11Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    k11Var.c2 = arrayList;
                    k11Var.t2 = -1;
                    k11Var.w2 = -5;
                    k11Var.S1 = i5;
                    k11Var.U1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    k11Var.a2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((vp7) arrayList2.get(i4)).a == i5) {
                                k11Var.W1 = ((vp7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    k11Var.W0();
                    showDialog(k11Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((cm3) view).b2;
            cn.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, fq3Var.d);
    }

    public final void W4(fq3 fq3Var) {
        int i;
        pt4 pt4Var;
        if (fq3Var.getVisibility() != 0) {
            return;
        }
        int i2 = fq3Var.d.w;
        if (fq3Var.s == 0 && F3() && fq3Var.a.getChildCount() == 0 && fq3Var.w == 2) {
            ((di6) fq3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        fq3Var.d.getClass();
        fq3Var.d.Q();
        int b = fq3Var.d.b();
        if (b == 1 && i2 == 1 && fq3Var.d.d(0) == 5) {
            fq3Var.b(true);
        } else {
            fq3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                fq3Var.H.b(i2);
            }
        }
        try {
            cq3 cq3Var = fq3Var.a;
            if (this.b3 == 0 && this.d3 == 0) {
                pt4Var = fq3Var.x;
            } else {
                pt4Var = null;
            }
            cq3Var.setEmptyView(pt4Var);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        T2(fq3Var);
    }

    public final void X2() {
        int i;
        fq3 fq3Var;
        boolean z = true;
        float w3 = w3(true);
        up3 up3Var = this.D0;
        if (up3Var != null) {
            if (up3Var.getAlpha() == w3) {
                z = false;
            }
            float V1 = cn.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            up3 up3Var2 = this.D0;
            if (w3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            up3Var2.setVisibility(i);
            if (z && (fq3Var = this.i0[0]) != null) {
                fq3Var.a.requestLayout();
            }
        }
        w5();
    }

    public final void X3() {
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).w()) {
            finishPreviewFragment();
        } else if (this.W0 == 10) {
            if (this.H2 != null) {
                ArrayList arrayList = this.N2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(dt7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.H2.t(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
                }
            }
        } else if (pq7.v1(this.currentAccount).A2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(ax2.m("destroyAfterSelect", true)));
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
            animatorSet.setInterpolator(m93.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Y2() {
        int i;
        int i2;
        float f = this.n.e;
        float V1 = cn.V1(0.2f, 1.0f, f);
        qo3 qo3Var = this.H1;
        int i3 = 8;
        if (qo3Var != null) {
            qo3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            qo3 qo3Var2 = this.H1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            qo3Var2.setVisibility(i2);
        }
        ee2 ee2Var = this.D1;
        if (ee2Var != null) {
            ee2Var.setAlpha(f);
            ee2 ee2Var2 = this.D1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            ee2Var2.setVisibility(i);
            this.D1.getFadeView().setAlpha(f);
            View fadeView = this.D1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Y3() {
        pq7.v1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    public final void Y4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.Y4(int):void");
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        wy4.d(this.actionBar.getBackButton(), Math.max(this.z3, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e)));
    }

    public final void Z3(ef[] efVarArr) {
        zt2.e(efVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        int i;
        int i2;
        yo3 yo3Var = this.K3;
        if (yo3Var != null && yo3Var.c()) {
            return;
        }
        if (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.O && !z2 && !this.I0.g()) {
            i2 = -cn.M(81.0f);
        } else {
            i2 = 0;
        }
        fq3[] fq3VarArr = this.i0;
        if (z) {
            r97 r97Var = fq3VarArr[0].r;
            r97Var.b = 1;
            r97Var.d(i, i2, false, false);
            X4();
            return;
        }
        fq3VarArr[0].c.g1(i, i2);
        X4();
    }

    public final void a3() {
        float f;
        if (this.m0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wy4.d(this.k0, xyb.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(ef efVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            efVar.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            jv jvVar = new jv(this, j, (byte) 14);
            Pattern pattern = el.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = hwc.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    n9c.X(textView, l8c.d5, null);
                    textView.setTextSize(1, 16.0f);
                    if (xo6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    le0 le0Var = new le0((h8c) null);
                    le0Var.s(cn.M(12.0f));
                    yg0 yg0Var = new yg0(parentActivity);
                    yg0Var.setRoundRadius(cn.M(20.0f));
                    if (xo6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(yg0Var, mgf.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    rl4.w(textView2, l8c.y8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (xo6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(xo6.M0(2131748884, null));
                    boolean z = xo6.a0;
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
                    frameLayout.addView(textView2, mgf.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (xo6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, mgf.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (uwc.B(user)) {
                            le0Var.p = 0.8f;
                            le0Var.f(12);
                            yg0Var.m(null, null, le0Var, user);
                        } else if (user.id == e2) {
                            le0Var.p = 0.8f;
                            le0Var.f(1);
                            yg0Var.m(null, null, le0Var, user);
                        } else {
                            le0Var.p = 1.0f;
                            le0Var.q(user);
                            yg0Var.g(user, le0Var);
                        }
                    } else {
                        le0Var.p(chat);
                        yg0Var.g(chat, le0Var);
                    }
                    textView.setText(cn.W2(str));
                    alertDialog$Builder.j(xo6.M0(2131748904, null), new l0(jvVar, (byte) 12));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        el.c0(this.currentAccount, tL_error, this, tLMethod_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(j38.x1, Long.valueOf(j), tLMethod_messages_checkHistoryImportPeer, tL_error);
    }

    public final void a5(String str, boolean z) {
        s5(true, false, true, false);
        xea xeaVar = this.c0;
        if (xeaVar != null) {
            xeaVar.b(true);
        }
        tp3 tp3Var = this.b0;
        if (tp3Var != null) {
            tp3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.Rk));
        hashSet.add(Integer.valueOf(l8c.Qk));
        hashSet.add(Integer.valueOf(l8c.Vk));
        hashSet.add(Integer.valueOf(l8c.Uk));
        hashSet.add(Integer.valueOf(l8c.Tk));
        hashSet.add(Integer.valueOf(l8c.Sk));
        hashSet.add(Integer.valueOf(l8c.Li));
        hashSet.add(Integer.valueOf(l8c.a8));
        hashSet.add(Integer.valueOf(l8c.He));
        hashSet.add(Integer.valueOf(l8c.Bj));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.Ge));
        hashSet.add(Integer.valueOf(l8c.Fe));
        hashSet.add(Integer.valueOf(l8c.Ee));
        hashSet.add(Integer.valueOf(l8c.De));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.pj));
        hashSet.add(Integer.valueOf(l8c.N8));
        hashSet.add(Integer.valueOf(l8c.Z8));
        hashSet.add(Integer.valueOf(l8c.Q8));
        hashSet.add(Integer.valueOf(l8c.P8));
        hashSet.add(Integer.valueOf(l8c.O8));
        hashSet.add(Integer.valueOf(l8c.M9));
        hashSet.add(Integer.valueOf(l8c.L9));
        hashSet.add(Integer.valueOf(l8c.a9));
        hashSet.add(Integer.valueOf(l8c.g9));
        hashSet.add(Integer.valueOf(l8c.Rl));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.Y8));
        hashSet.add(Integer.valueOf(l8c.X8));
        hashSet.add(Integer.valueOf(l8c.W8));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.G7));
        hashSet.add(Integer.valueOf(l8c.H7));
        hashSet.add(Integer.valueOf(l8c.b9));
        hashSet.add(Integer.valueOf(l8c.h9));
        hashSet.add(Integer.valueOf(l8c.f9));
        hashSet.add(Integer.valueOf(l8c.S8));
        hashSet.add(Integer.valueOf(l8c.i9));
        hashSet.add(Integer.valueOf(l8c.d9));
        hashSet.add(Integer.valueOf(l8c.e9));
        hashSet.add(Integer.valueOf(l8c.F7));
        hashSet.add(Integer.valueOf(l8c.V7));
        hashSet.add(Integer.valueOf(l8c.U7));
        hashSet.add(Integer.valueOf(l8c.T7));
        hashSet.add(Integer.valueOf(l8c.S7));
        hashSet.add(Integer.valueOf(l8c.R7));
        hashSet.add(Integer.valueOf(l8c.Q7));
        hashSet.add(Integer.valueOf(l8c.P7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.E7));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.j6));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.ik));
        hashSet.add(Integer.valueOf(l8c.T5));
        hashSet.add(Integer.valueOf(l8c.v9));
        hashSet.add(Integer.valueOf(l8c.t9));
        hashSet.add(Integer.valueOf(l8c.u9));
        hashSet.add(Integer.valueOf(l8c.s9));
        hashSet.add(Integer.valueOf(l8c.r9));
        hashSet.add(Integer.valueOf(l8c.q9));
        hashSet.add(Integer.valueOf(l8c.p9));
        hashSet.add(Integer.valueOf(l8c.o9));
        hashSet.add(Integer.valueOf(l8c.n9));
        hashSet.add(Integer.valueOf(l8c.m9));
        hashSet.add(Integer.valueOf(l8c.l9));
        hashSet.add(Integer.valueOf(l8c.k9));
        hashSet.add(Integer.valueOf(l8c.j9));
        hashSet.add(Integer.valueOf(l8c.c9));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.V8));
        hashSet.add(Integer.valueOf(l8c.U8));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.O9));
        hashSet.add(Integer.valueOf(l8c.N9));
        hashSet.add(Integer.valueOf(l8c.qi));
        hashSet.add(Integer.valueOf(l8c.C5));
        hashSet.add(Integer.valueOf(l8c.y8));
        hashSet.add(Integer.valueOf(l8c.A8));
    }

    public final void b3() {
        float f;
        if (yxa.q.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        wy4.d(this.j0, xyb.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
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
        fq3[] fq3VarArr;
        this.g0 = f;
        for (fq3 fq3Var : this.i0) {
            cq3 cq3Var = fq3Var.a;
            for (int i = 0; i < cq3Var.getChildCount(); i++) {
                View childAt = cq3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= fq3Var.d.f + 1) {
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
        wy4.d(this.n0, xyb.C(f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        vo3 vo3Var = this.I0;
        if (vo3Var != null) {
            vo3Var.invalidate();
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
            fq3 fq3Var = this.i0[0];
            fq3Var.d.K = z;
            if (!z && z2) {
                boolean g0 = fq3Var.a.g0();
                fq3[] fq3VarArr = this.i0;
                if (g0) {
                    fq3VarArr[0].a.post(new gn3(this, (byte) 0));
                } else {
                    fq3VarArr[0].d.f();
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        up3 up3Var;
        if (!this.K3.c()) {
            if (this.W0 == 3 && (up3Var = this.D0) != null && up3Var.getVisibility() == 0 && this.D0.O > 0) {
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
            np3 np3Var = this.G0;
            if (np3Var != null) {
                np3Var.S();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        p40 p40Var = new p40(this, context, this.resourceProvider, (byte) 1);
        p40Var.setAllowOverlayTitle(true);
        p40Var.K0 = true;
        if (p40Var.J0 == null) {
            b6 b6Var = new b6(p40Var.getContext(), (byte) 0);
            p40Var.J0 = b6Var;
            p40Var.addView(b6Var);
        }
        n9c.l(p40Var, 3, l8c.n8, getResourceProvider());
        n9c.a(p40Var, l8c.t8, getResourceProvider(), true);
        n9c.l(p40Var, 1, l8c.p8, getResourceProvider());
        n9c.b(p40Var, l8c.s8, getResourceProvider(), true);
        if (p40Var.D1 == null) {
            c6 c6Var = new c6(p40Var, p40Var.getContext(), p40Var.N0, p40Var.S0);
            p40Var.D1 = c6Var;
            c6Var.setClipChildren(false);
            p40Var.addView(p40Var.D1);
        }
        p40Var.getAdditionalSubTitleOverlayContainer().setTranslationX(cn.M(4.0f));
        p40Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-cn.M(3.0f));
        if (!this.inPreviewMode && (!cn.S1() || this.b3 == 0 || N3())) {
            return p40Var;
        }
        p40Var.setOccupyStatusBar(false);
        return p40Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        yo3 yo3Var;
        wb wbVar;
        up3 up3Var;
        boolean z2;
        boolean z3;
        if (!this.v3 && (((yo3Var = this.K3) == null || !yo3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((up3Var = this.D0) == null || !up3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                up3 up3Var2 = this.D0;
                if (up3Var2 != null && up3Var2.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                up3 up3Var3 = this.D0;
                if (up3Var3 != null && up3Var3.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                yxa.m(this.currentAccount);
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
        wy4.d(this.p0, xyb.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, g76 g76Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            g76Var.v();
            if (getParentActivity() == null) {
                return;
            }
            aq3 aq3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence2 = this.K2;
            oo3 oo3Var = this.G1;
            if (oo3Var != null) {
                charSequence = oo3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.P0(i);
            gq3 gq3Var = new gq3(this.arguments);
            gq3Var.H2 = aq3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    gq3Var.I2 = null;
                } else {
                    gq3Var.I2 = arrayList;
                    gq3Var.J2 = null;
                    gq3Var.R2 = false;
                    if (gq3Var.G1 != null) {
                        gq3Var.K2(charSequence);
                    } else {
                        gq3Var.e4 = charSequence;
                    }
                }
            } else if (str != null) {
                gq3Var.g5(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    gq3Var.K2 = null;
                } else {
                    gq3Var.K2 = charSequence2;
                    gq3Var.J2 = null;
                    gq3Var.I2 = null;
                    if (gq3Var.G1 != null) {
                        gq3Var.K2(charSequence);
                    } else {
                        gq3Var.e4 = charSequence;
                    }
                }
            }
            launchActivity.v0(gq3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        fq3 fq3Var;
        if (yxa.o() > 1 && ol6.e(32768)) {
            fq3[] fq3VarArr = this.i0;
            if (z) {
                if (fq3VarArr != null && (fq3Var = fq3VarArr[0]) != null) {
                    fq3Var.setLayerType(2, null);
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
            if (fq3VarArr != null) {
                int i = 0;
                while (true) {
                    fq3[] fq3VarArr2 = this.i0;
                    if (i >= fq3VarArr2.length) {
                        break;
                    }
                    fq3 fq3Var2 = fq3VarArr2[i];
                    if (fq3Var2 != null) {
                        fq3Var2.setLayerType(0, null);
                        fq3Var2.setClipChildren(true);
                        fq3Var2.setClipToPadding(true);
                        fq3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            vo3 vo3Var = this.I0;
            if (vo3Var != null) {
                vo3Var.setLayerType(0, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof sz0) && super.dismissDialogOnPause(dialog)) {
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
        oo4 oo4Var = this.N3;
        if (oo4Var != null) {
            ((sw6) oo4Var.b).I.a(z, true);
        }
    }

    public final void e4() {
        pq7.v1(this.currentAccount).j0(null);
    }

    public final void e5(float f) {
        fq3[] fq3VarArr = this.i0;
        int i = 0;
        if (fq3VarArr != null) {
            int paddingTop = fq3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                fq3[] fq3VarArr2 = this.i0;
                if (i2 >= fq3VarArr2.length) {
                    break;
                }
                fq3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.R) {
            this.R = f;
            w51 w51Var = this.t3;
            if (w51Var != null) {
                w51Var.l();
            }
            if (this.J3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                ap apVar = this.J3;
                float f2 = (int) f;
                float f3 = apVar.f;
                apVar.h = f2;
                apVar.setTranslationY(f3 + f2);
                this.J3.setAlpha(qhf.a(currentActionBarHeight, 0.0f, 1.0f));
                ap apVar2 = this.J3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                apVar2.setVisibility(i);
            }
            h3();
            this.fragmentView.invalidate();
        }
    }

    public final void f3() {
        Z2();
        wy4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final void f4() {
        if (this.k4.g()) {
            pq7.v1(this.currentAccount).A4(0L, "USERPIC_SETUP");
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
        if (yxa.o() != 0) {
            ol6.e(32768);
        }
        w5();
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        g76 g76Var = this.P0;
        if (g76Var != null) {
            g76Var.v();
        }
    }

    public final void g3() {
        int i;
        if (A3() > 0.5f) {
            i = 2131745265;
        } else {
            i = 2131745372;
        }
        String M0 = xo6.M0(i, null);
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
            pq7 messagesController = getMessagesController();
            messagesController.o0 = false;
            messagesController.getNotificationCenter().k(j38.r, Boolean.TRUE);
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
    public final cx5 getBackButtonState() {
        if (!N3() && !this.K3.f) {
            return cx5.b;
        }
        return cx5.a;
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
        ofFloat2.addUpdateListener(new jn3(this, (byte) 1));
        this.j4.setInterpolator(m93.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        float f;
        int i;
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - qhf.a(((-this.R) - y3()) / cn.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.z3, this.h.e);
        float f2 = this.b.e;
        if (this.W0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - A3()) * a);
        this.b0.setAlpha(max2);
        tp3 tp3Var = this.b0;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        tp3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void h4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        H3(false);
        if (i == 103 && hh2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || hh2.t0(chat2)) {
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
            D3.j(i3, j, new tn3(this, i, j, chat2, z, z2));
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
        if (yxa.o() <= 0) {
            boolean z = g41.a;
        } else if (this.g4 != f) {
            boolean z2 = true;
            if (yxa.o() > 1 && ol6.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-cn.M(40.0f));
                vo3 vo3Var = this.I0;
                if (vo3Var != null) {
                    vo3Var.setTranslationX(f2);
                }
                tp3 tp3Var = this.b0;
                if (tp3Var != null) {
                    tp3Var.setTranslationX(f2);
                }
                yo3 yo3Var = this.K3;
                if (yo3Var != null && yo3Var.getFragmentView() != null && !this.H) {
                    this.K3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.g4;
            float f4 = (-cn.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            vo3 vo3Var2 = this.I0;
            if (vo3Var2 != null) {
                vo3Var2.setScaleX(f5);
                this.I0.setScaleY(f5);
                this.I0.setTranslationX(f4);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            tp3 tp3Var2 = this.b0;
            if (tp3Var2 != null) {
                tp3Var2.setTranslationX(f4);
                this.b0.setScaleX(f5);
                this.b0.setScaleY(f5);
            }
            yo3 yo3Var2 = this.K3;
            if (yo3Var2 != null && yo3Var2.getFragmentView() != null) {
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
            float V1 = cn.V1(0.98f, 1.0f, f2);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f2);
            kea keaVar = this.d0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            keaVar.setVisibility(i2);
        }
        y5d y5dVar = this.e0;
        fp0 fp0Var = this.s;
        if (y5dVar != null) {
            float f3 = 1.0f - fp0Var.e;
            y5dVar.setAlpha(f3);
            y5d y5dVar2 = this.e0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            y5dVar2.setVisibility(i);
        }
        pq4 pq4Var = this.f0;
        if (pq4Var != null) {
            float f4 = fp0Var.e;
            pq4Var.setAlpha(f4);
            pq4 pq4Var2 = this.f0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            pq4Var2.setVisibility(i3);
        }
    }

    public final void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", hwc.h(this.currentAccount).e());
        presentFragment(new yx1(bundle));
    }

    public final void i5(fq3 fq3Var, float f) {
        int i;
        if (this.X != f) {
            this.X = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            fq3Var.a.setViewsOffset(f);
            cq3 cq3Var = fq3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            cq3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > cn.M(90.0f) && !this.Y) {
                vo3 vo3Var = this.I0;
                ValueAnimator valueAnimator = vo3Var.L0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    vo3Var.i(vo3Var.t0, true);
                    this.Y = true;
                    getOrCreateStoryViewer().u(new rn3(this, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        yo3 yo3Var;
        if (!this.o2 && (yo3Var = this.K3) != null && yo3Var.getFragment() != null) {
            return this.K3.getFragment().isLightStatusBar();
        }
        if (or2.h(getThemedColor(l8c.X5)) > 0.699999988079071d) {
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
            int i3 = cn.n;
            int M = cn.M(this.a);
            int i4 = this.t4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.e0 != null) {
                i = cn.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            jq3 jq3Var = this.O1;
            if (jq3Var != null) {
                i2 = (int) jq3Var.c(cn.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            np3 np3Var = this.G0;
            SparseArray sparseArray = np3Var.h;
            np3Var.Z0 = i7;
            np3Var.a1 = i3;
            bea beaVar = np3Var.e0;
            if (z) {
                beaVar.y1(0, i7, 0, i3);
            } else {
                beaVar.setPadding(0, i7, 0, i3);
            }
            np3Var.S0.j(np3Var.Z0, np3Var.a1, z);
            ffa ffaVar = np3Var.f0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ffaVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = np3Var.Z0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != np3Var.a1) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = np3Var.a1;
                ffaVar.requestLayout();
            }
            sfa.Q(np3Var.l0, np3Var.o0, np3Var.Z0, np3Var.a1, z);
            sfa.Q(np3Var.q0, np3Var.t0, np3Var.Z0, np3Var.a1, z);
            sfa.Q(np3Var.x0, np3Var.A0, np3Var.Z0, np3Var.a1, z);
            n09 n09Var = np3Var.v0;
            int i10 = np3Var.Z0;
            int i11 = np3Var.a1;
            n09Var.setClipToPadding(false);
            yuc yucVar = n09Var.c;
            n09Var.N = z;
            n09Var.setPadding(0, i10, 0, i11);
            if (z) {
                yucVar.y1(0, i10, 0, i11);
            } else {
                yucVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) yucVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            n09Var.N = false;
            gea geaVar = np3Var.M0;
            if (geaVar != null) {
                geaVar.b(np3Var.Z0, np3Var.a1, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof xp4) {
                    ((xp4) view).j(np3Var.Z0, np3Var.a1, z);
                }
            }
            for (int i13 = 0; i13 < np3Var.getChildCount(); i13++) {
                if (np3Var.getChildAt(i13) instanceof xp4) {
                    ((xp4) np3Var.getChildAt(i13)).j(np3Var.Z0, np3Var.a1, z);
                }
            }
        }
    }

    public final void j4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        x57 e0 = x57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new ll7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    public final void j5() {
        getContactsController().B();
        zt ztVar = new zt(getParentActivity(), this.currentAccount, getResourceProvider(), new dk3(this, r1, (byte) 3), new kg3(r1, (byte) 5));
        i01 j = j19.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = ztVar;
        j.V0 = (byte) 49;
        j.show();
        i01[] i01VarArr = {j};
        j.H(l8c.b5);
    }

    @Override
    public final lb5 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = cn.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = pq7.v1(this.currentAccount).r1(tL_attachMenuBot.bot_id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new eq0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean k5(defpackage.cm3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.k5(cm3):boolean");
    }

    public boolean l3() {
        if (this.W0 == 10) {
            return true;
        }
        return false;
    }

    public final void l4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.H0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            fld.a(getParentActivity(), new se(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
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
        this.Y3.addListener(new ep3(this, z, (byte) 1));
        this.Y3.start();
    }

    public final void m3() {
        if (cn.S1()) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.s(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                np3 np3Var = this.G0;
                if (np3Var != null) {
                    np3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
                return;
            }
            return;
        }
        this.a2 = true;
    }

    public final void m4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        sz0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void m5() {
        if (!this.E0 && getMessagesController().Q0 && getMessagesController().s3 && this.D0 != null && getMessagesController().U0().isEmpty() && !this.isPaused && getUserConfig().T && !this.inPreviewMode) {
            SharedPreferences f1 = pq7.f1();
            if (!f1.getBoolean("filterhint", false)) {
                f1.edit().putBoolean("filterhint", true).apply();
                cn.h3(new gn3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void n3() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.r0) {
            aVar.s(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.n5():void");
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        s6 u = this.actionBar.u(str);
        boolean z = this.a0;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new ag0(true));
            n9c.s(this.l1, l8c.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = l8c.t8;
            n9c.R(imageView2, l8c.d0(getThemedColor(i), 1, -1), null, n9c.M(i), getResourceProvider());
            this.l1.setOnClickListener(new ln3(this, (byte) 5));
            u.addView(this.l1, mgf.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.m1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(cn.o());
        this.m1.setTextColor(getThemedColor(l8c.s8));
        NumberTextView numberTextView2 = this.m1;
        if (!this.a0) {
            i2 = 72;
        }
        u.addView(numberTextView2, mgf.m(1.0f, 0, -1, i2, 0, 0));
        this.m1.setOnTouchListener(new x72((byte) 3));
        this.p1 = u.f(100, 2131232308, cn.M(48.0f));
        this.q1 = u.f(104, 2131232271, cn.M(48.0f));
        this.r1 = u.f(107, 2131232066, cn.M(48.0f));
        this.o1 = u.g(102, 2131232123, cn.M(48.0f), xo6.M0(2131751521, null));
        t7 g = u.g(0, 2131231253, cn.M(48.0f), xo6.M0(2131754834, null));
        u.addView(new View(getParentActivity()), mgf.o(5, -1));
        this.v1 = g.e(105, 2131232066, xo6.M0(2131754125, null));
        this.s1 = g.e(108, 2131232308, xo6.M0(2131751376, null));
        this.t1 = g.e(109, 2131232061, xo6.M0(2131750735, null));
        this.u1 = g.e(110, 2131232344, xo6.M0(2131750633, null));
        this.x1 = g.e(101, 2131232230, xo6.M0(2131748317, null));
        this.w1 = g.e(103, 2131232107, xo6.M0(2131752012, null));
        this.y1 = g.e(106, 2131232082, xo6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new qn3(this, (byte) 1));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        x5(false);
    }

    public final void o4() {
        presentFragment(new PrivacySettingsActivity());
        cn.j3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xo6.M0(2131748958, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = cn.W2(xo6.M0(2131748959, null));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(xo6.M0(2131749189, null), new mn3(this, (byte) 5));
                    showDialog(efVar, new in3(this, (byte) 1));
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
                np3 np3Var = this.G0;
                if (np3Var != null) {
                    np3Var.S();
                    return false;
                }
            }
        } else {
            g76 g76Var = this.P0;
            if (g76Var != null) {
                if (z) {
                    g76Var.v();
                    this.P0 = null;
                    return false;
                }
            } else {
                up3 up3Var = this.D0;
                if (up3Var != null && up3Var.n) {
                    if (z) {
                        up3Var.setIsEditing(false);
                        l5(false);
                        return false;
                    }
                } else {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar != null && aVar.D()) {
                        if (z) {
                            np3 np3Var2 = this.G0;
                            if (np3Var2 != null && np3Var2.getVisibility() == 0) {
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
                        up3 up3Var2 = this.D0;
                        if (up3Var2 != null && up3Var2.getVisibility() == 0 && !this.m3) {
                            up3 up3Var3 = this.D0;
                            if (!up3Var3.T && !this.r3) {
                                ArrayList arrayList = up3Var3.h;
                                if (!arrayList.isEmpty() && up3Var3.P != ((xo4) arrayList.get(0)).a) {
                                    if (z) {
                                        up3 up3Var4 = this.D0;
                                        ArrayList arrayList2 = up3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            up3Var4.i((xo4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        oo3 oo3Var = this.G1;
                        if (oo3Var != null && oo3Var.Z0()) {
                            if (z) {
                                this.G1.Q0(true);
                            }
                        } else {
                            vo3 vo3Var = this.I0;
                            if (vo3Var.S == 0 && vo3Var.W.K0() != 0) {
                                vo3Var.h.E0(0);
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
        up3 up3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.s(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                np3 np3Var = this.G0;
                if (np3Var != null) {
                    np3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (up3Var = this.D0) != null && up3Var.getVisibility() == 0 && this.r.f) {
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
            SharedPreferences f1 = pq7.f1();
            boolean z = f1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                pq7.f1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                f1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (j03.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        cn.h3(new rn3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g76 g76Var = this.P0;
        if (g76Var != null) {
            g76Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ef efVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (efVar = this.Y1) != null && dialog == efVar && getParentActivity() != null) {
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
                this.e3 = getMessagesController().N0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().O0(this.d3);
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
            this.Z1 = pq7.g1().getBoolean("askAboutContacts", true);
            yxa.t();
        }
        j38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new qra(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.d(j38.r4);
            if (!this.q2) {
                this.O3.d(j38.R4);
                this.O3.d(j38.J4);
                this.O3.b(j38.S2);
                this.O3.b(j38.f2);
            }
            qra qraVar = this.O3;
            qraVar.b(j38.r);
            qraVar.b(j38.P2);
            qraVar.b(j38.Q2);
            qraVar.b(j38.R2);
            qraVar.b(2);
            qraVar.b(j38.a0);
            qraVar.b(j38.N);
            qraVar.b(j38.J2);
            qraVar.b(j38.j0);
            qraVar.b(j38.h0);
            qraVar.b(j38.I);
            qraVar.b(j38.J);
            qraVar.b(j38.L);
            qraVar.b(j38.R0);
            qraVar.b(j38.u0);
            qraVar.b(j38.z5);
            qraVar.b(j38.U0);
            qraVar.b(j38.V1);
            qraVar.b(j38.k5);
            qraVar.b(j38.L2);
            qraVar.b(j38.f0);
            qraVar.b(j38.u1);
            qraVar.b(j38.h5);
            qraVar.b(j38.i5);
            qraVar.b(j38.M);
            qraVar.b(j38.v5);
            qraVar.b(j38.o5);
            this.O3.d(j38.p0);
        }
        qra qraVar2 = this.O3;
        qraVar2.b(j38.v);
        qraVar2.b(j38.b5);
        qraVar2.b(j38.j5);
        qraVar2.b(j38.V);
        qraVar2.b(j38.U4);
        qraVar2.b(j38.C5);
        qraVar2.b(j38.E5);
        qraVar2.b(j38.c3);
        qraVar2.b(j38.g3);
        qraVar2.b(j38.p5);
        qraVar2.b(j38.E3);
        qraVar2.b(j38.G3);
        qraVar2.b(j38.b6);
        qraVar2.b(j38.c6);
        qraVar2.b(j38.W3);
        qraVar2.b(j38.X3);
        if (this.W0 == 0) {
            this.O3.b(j38.I5);
            this.O3.b(j38.R1);
        }
        F4(getAccountInstance());
        upb R1 = getMessagesController().R1();
        if (!R1.A) {
            R1.V();
            if (!R1.s) {
                ConnectionsManager.getInstance(R1.a).sendRequest(new TLMethod_stories_getAllReadPeerStories(), new xob(R1, (byte) 4));
            }
        }
        getMessagesController().n3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            ie3 ie3Var = this.a4;
            if (ie3Var.getParent() != null) {
                ((ViewGroup) ie3Var.getParent()).removeView(ie3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            upb R12 = getMessagesController().R1();
            if (R12.z) {
                R12.S(true);
            }
        } else {
            getMessagesController().R1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            qba I1 = getMessagesController().I1();
            if (!I1.e) {
                I1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().i3(0, this.d3, true);
        }
        km0 a = km0.a(this.currentAccount);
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
                boolean z2 = g41.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TLMethod_contacts_getBirthdays(), new ug(a, (byte) 3));
            }
        }
        if (this.a0) {
            i = cn.M(72.0f);
        } else {
            i = 0;
        }
        this.r4 = i;
        if (this.a0) {
            i2 = cn.M(64.0f);
        }
        this.s4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        cn.r(this.W3);
        cn.r(this.T3);
        this.S3.P();
        super.onFragmentDestroy();
        qra qraVar = this.O3;
        if (qraVar != null) {
            qraVar.a();
            this.O3 = null;
        }
        oo3 oo3Var = this.G1;
        if (oo3Var != null) {
            oo3Var.m1();
        }
        txa txaVar = this.L2;
        if (txaVar != null) {
            txaVar.j();
        }
        dk3 dk3Var = this.M2;
        if (dk3Var != null) {
            cn.r(dk3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = g95.k1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            oo3 oo3Var = this.G1;
            int i = 0;
            if (oo3Var != null && oo3Var.Z0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    fq3[] fq3VarArr = this.i0;
                    if (i >= fq3VarArr.length) {
                        break;
                    }
                    fq3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(0.0f);
                    w51 w51Var = this.t3;
                    if (w51Var != null) {
                        w51Var.l();
                    }
                }
                np3 np3Var = this.G0;
                if (np3Var != null) {
                    np3Var.setTranslationY(this.M0);
                    return;
                }
                return;
            }
            while (true) {
                fq3[] fq3VarArr2 = this.i0;
                if (i >= fq3VarArr2.length) {
                    break;
                }
                fq3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(f);
                w51 w51Var2 = this.t3;
                if (w51Var2 != null) {
                    w51Var2.l();
                }
            }
            np3 np3Var2 = this.G0;
            if (np3Var2 != null) {
                np3Var2.setTranslationY(this.N0 + this.M0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        cn.r(this.T3);
        this.S3.P();
        w51 w51Var = this.W;
        if (w51Var != null) {
            w51Var.b();
            this.W = null;
        }
        yo3 yo3Var = this.K3;
        if (yo3Var != null) {
            yo3Var.r = true;
            fp3 fp3Var = yo3Var.a;
            if (fp3Var != null) {
                fp3Var.onPause();
            }
        }
        g76 g76Var = this.P0;
        if (g76Var != null) {
            g76Var.v();
        }
        oo3 oo3Var = this.G1;
        if (oo3Var != null) {
            oo3Var.o1();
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
            fq3[] fq3VarArr = this.i0;
            if (i < fq3VarArr.length) {
                fq3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        vd0 vd0Var;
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
                                h58.n(this.currentAccount).Y();
                                break;
                            } else {
                                s48.z0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                wz5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                cn.g3(new rn3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = pq7.g1().edit();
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
            if (Build.VERSION.SDK_INT >= 30 && (vd0Var = FilesMigrationService.e) != null) {
                vd0Var.z0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        gq3 gq3Var;
        fq3 fq3Var;
        lo3 lo3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        lfa lfaVar;
        wb wbVar;
        super.onResume();
        E4();
        vo3 vo3Var = this.I0;
        char c = 0;
        if (vo3Var != null) {
            ArrayList arrayList = vo3Var.y;
            upb upbVar = vo3Var.s;
            upbVar.k(upbVar.g);
            upbVar.k(upbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = upbVar.x(((bn3) arrayList.get(i)).c);
                if (x != null) {
                    upbVar.Z(x);
                }
            }
        }
        yo3 yo3Var = this.K3;
        if (yo3Var != null) {
            yo3Var.r = false;
            fp3 fp3Var = yo3Var.a;
            if (fp3Var != null) {
                fp3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                fq3[] fq3VarArr = this.i0;
                if (i2 >= fq3VarArr.length) {
                    break;
                }
                fq3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().m5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    fq3[] fq3VarArr2 = this.i0;
                    if (i3 >= fq3VarArr2.length) {
                        break;
                    }
                    fq3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        N5(-1, false);
        oo3 oo3Var = this.G1;
        if (oo3Var != null) {
            oo3Var.p1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        np3 np3Var = this.G0;
        if (np3Var != null && (lfaVar = np3Var.h0) != null) {
            lfaVar.f();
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
                if ((i4 <= 28 || g41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                gq3Var = this;
                uz2 uz2Var = new uz2(gq3Var, z4, z2, z3, parentActivity);
                if (gq3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                cn.h3(uz2Var, j);
            } else {
                gq3Var = this;
            }
        } else {
            gq3Var = this;
            if (!gq3Var.q2 && gq3Var.b3 == 0 && gq3Var.d3 == 0 && esf.b() && !esf.a()) {
                if (gq3Var.getParentActivity() != null) {
                    if (!pq7.g1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gq3Var.getParentActivity());
                        int i5 = l8c.F5;
                        alertDialog$Builder.l(2131624136, 72, gq3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, gq3Var.getResourceProvider());
                        String M0 = xo6.M0(2131746860, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = M0;
                        alertDialog$Builder.j(xo6.M0(2131746862, null), new mn3(gq3Var, (byte) 8));
                        alertDialog$Builder.g(xo6.M0(2131751695, null), new mf3((byte) 22));
                        gq3Var.showDialog(efVar);
                    }
                } else {
                    return;
                }
            } else if (gq3Var.b3 == 0 && gq3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (gq3Var.getParentActivity() != null) {
                    if (!pq7.g1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gq3Var.getParentActivity());
                        int i6 = l8c.F5;
                        alertDialog$Builder2.l(2131624136, 72, gq3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, gq3Var.getResourceProvider());
                        String M02 = xo6.M0(2131746876, null);
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.X = M02;
                        alertDialog$Builder2.j(xo6.M0(2131746862, null), new mn3(gq3Var, (byte) 9));
                        alertDialog$Builder2.g(xo6.M0(2131751695, null), new mf3((byte) 23));
                        gq3Var.showDialog(efVar2);
                    }
                } else {
                    return;
                }
            }
        }
        gq3Var.m5();
        if (gq3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                fq3[] fq3VarArr3 = gq3Var.i0;
                if (i7 >= fq3VarArr3.length) {
                    break;
                }
                fq3 fq3Var2 = fq3VarArr3[i7];
                if (fq3Var2.s == 0 && fq3Var2.w == 2 && fq3Var2.c.K0() == 0 && gq3Var.F3()) {
                    gq3Var.i0[i7].c.g1(1, (int) gq3Var.R);
                }
                fq3[] fq3VarArr4 = gq3Var.i0;
                if (i7 == 0) {
                    fq3VarArr4[i7].d.getClass();
                } else {
                    fq3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        gq3Var.o5();
        gq3Var.setBulletinDelegate(new k00(gq3Var, (byte) 10));
        if (gq3Var.v3) {
            cn.Z2(gq3Var.getParentActivity(), gq3Var.classGuid);
        }
        gq3Var.O5(0, false);
        gq3Var.E5(false, true);
        gq3Var.M5(false);
        gq3Var.U2();
        gq3Var.e3();
        if (gq3Var.D0 != null && (fq3Var = gq3Var.i0[0]) != null && (lo3Var = fq3Var.d) != null) {
            int i8 = lo3Var.h;
            if (i8 == 7 || i8 == 8) {
                vp7[] vp7VarArr = gq3Var.getMessagesController().Q;
                if (i8 != 7) {
                    c = 1;
                }
                vp7 vp7Var = vp7VarArr[c];
                if (vp7Var != null) {
                    gq3Var.D0.k(vp7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (yxa.o() <= 0) {
            boolean z2 = g41.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(l8c.X5));
            O2();
            z5();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        gq3 gq3Var;
        yo3 yo3Var = this.K3;
        if (yo3Var != null && yo3Var.c()) {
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
        if (!z && (gq3Var = this.c3) != null) {
            gq3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        yo3 yo3Var = this.K3;
        if (yo3Var != null && yo3Var.c()) {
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
        np3 np3Var = this.G0;
        if ((np3Var != null && np3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.s2 != null) {
            i = 2;
        } else if (!this.q2) {
            i = 1;
        } else {
            i = 0;
        }
        np3 np3Var2 = new np3(this, getParentActivity(), this, i, this.W0, this.b3, this.d3, new ew6(this));
        this.G0 = np3Var2;
        this.glassEngine.c(np3Var2);
        ((zp3) this.fragmentView).addView(this.G0, this.F0);
        np3 np3Var3 = this.G0;
        np3Var3.h0.Y = new pp3(this);
        np3Var3.o0.setOnItemClickListener(new mn3(this, (byte) 0));
        this.G0.t0.setOnItemClickListener(new mn3(this, (byte) 1));
        this.G0.A0.setOnItemClickListener(new nn3(this, (byte) 0));
        this.G0.t0.setOnItemLongClickListener(new mn3(this, (byte) 2));
        this.G0.e0.setOnItemClickListener(new mn3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new io3(this));
        this.G0.setFilteredSearchViewDelegate(new mn3(this, (byte) 4));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.p5(long, android.view.View):void");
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
                fq3[] fq3VarArr = this.i0;
                if (i >= fq3VarArr.length) {
                    break;
                }
                fq3VarArr[i].d.getClass();
                i++;
            }
        }
        ws5 ws5Var = this.t0;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
        ws5 ws5Var2 = this.u0;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
        }
        w51.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new ip3(this, parentActivity);
                FrameLayout.LayoutParams d = mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.B0 + 1;
                this.B0 = i2;
                ((zp3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void q4() {
        PasskeysActivity.m0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        String str;
        w51 K;
        int i = -this.Q3;
        this.Q3 = i;
        cn.E3(i, view, null);
        tz0.APP_ERROR.a();
        if (j >= 0) {
            str = uwc.r(pq7.v1(this.currentAccount).a2(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().R3()) {
            K = d61.b0(this).Q(2131624228, 36, cn.W2(xo6.a0(null, null, 2131743206, str)));
        } else {
            K = d61.b0(this).K(2131624228, cn.W2(xo6.a0(null, null, 2131743206, str)), xo6.M0(2131743205, null), new rn3(this, (byte) 3));
        }
        K.j();
    }

    public final void r3(final long j, final long j2, boolean z, final qkc qkcVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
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
                        if (km3.B(j)) {
                            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(getMessagesController().b1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (a2 != null) {
                                M0 = xo6.M0(2131745149, null);
                                b0 = xo6.b0(this.k2, uwc.r(a2));
                                M02 = xo6.M0(2131745193, null);
                            } else {
                                return;
                            }
                        } else if (km3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = xo6.M0(2131745149, null);
                                b0 = xo6.b0(this.l2, xo6.M0(2131745460, null));
                                M02 = xo6.M0(2131745193, null);
                            } else {
                                TLRPC.User a22 = getMessagesController().a2(Long.valueOf(j));
                                if (a22 != null && this.k2 != null) {
                                    M0 = xo6.M0(2131745149, null);
                                    b0 = xo6.b0(this.k2, uwc.r(a22));
                                    M02 = xo6.M0(2131745193, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                            if (N0 != null) {
                                String str = N0.title;
                                if (j2 != 0 && (g = getMessagesController().m4.g(N0.id, j2)) != null) {
                                    str = ((Object) str) + " " + g.title;
                                }
                                if (this.m2 != null) {
                                    M0 = xo6.M0(2131754359, null);
                                    b0 = xo6.b0(this.m2, str);
                                    M02 = xo6.M0(2131754479, null);
                                } else {
                                    M0 = xo6.M0(2131745149, null);
                                    b0 = xo6.b0(this.l2, str);
                                    M02 = xo6.M0(2131745193, null);
                                }
                            } else {
                                return;
                            }
                        }
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = cn.W2(b0);
                        alertDialog$Builder.j(M02, new we() {
                            @Override
                            public final void y(ef efVar2, int i2) {
                                gq3.this.r3(j, j2, false, qkcVar);
                            }
                        });
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        if (showDialog(efVar) == null) {
                            efVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable ij2Var = new ij2(this, j, new g60(this, j, j2, qkcVar, (byte) 2), (byte) 22);
                    if (j < 0) {
                        u5(getMessagesController().N0(Long.valueOf(-j)), ij2Var, null);
                        return;
                    }
                    TLRPC.User a23 = getMessagesController().a2(Long.valueOf(j));
                    TLRPC.User a24 = getMessagesController().a2(Long.valueOf(this.L));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = xo6.a0(null, null, 2131754027, uwc.k(a23, true), uwc.k(a24, true));
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = a0;
                    efVar2.X = TextUtils.concat(cn.W2(xo6.a0(null, null, 2131754028, uwc.k(a23, true), uwc.k(a24, true))));
                    alertDialog$Builder2.j(xo6.a0("Send", null, 2131745193, new Object[0]), new wq2(ij2Var, (byte) 24));
                    alertDialog$Builder2.g(xo6.a0("Cancel", null, 2131752532, new Object[0]), new vga((byte) 8));
                    showDialog(efVar2);
                    return;
                } else if (this.H2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dt7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, qkcVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (km3.D(j)) {
                TLRPC.User a25 = getMessagesController().a2(Long.valueOf(j));
                if (!a25.mutual_contact) {
                    UndoView D3 = D3();
                    if (D3 != null) {
                        D3.j(45, j, null);
                        return;
                    }
                    return;
                }
                user = a25;
                chat = null;
            } else {
                TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(-j));
                if (hh2.N(N02) && hh2.w(1, N02)) {
                    chat = N02;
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
            ef efVar3 = new ef(3, null, getParentActivity());
            TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer = new TLMethod_messages_checkHistoryImportPeer();
            tLMethod_messages_checkHistoryImportPeer.peer = getMessagesController().m1(j);
            getConnectionsManager().sendRequest(tLMethod_messages_checkHistoryImportPeer, new do3(this, efVar3, user, chat, j, tLMethod_messages_checkHistoryImportPeer));
            try {
                efVar3.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void r4() {
        pq7.v1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
        y5();
    }

    public final void r5(boolean z) {
        if (this.i0 != null && this.R3 != z) {
            this.R3 = z;
            int i = 0;
            while (true) {
                fq3[] fq3VarArr = this.i0;
                if (i < fq3VarArr.length) {
                    if (z) {
                        fq3VarArr[i].a.setScrollbarFadingEnabled(false);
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
        hx5 hx5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (hx5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) hx5Var).o(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void s4() {
        pq7.v1(this.currentAccount).A4(0L, "PREMIUM_GRACE");
        y5();
    }

    public final void s5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.s5(boolean, boolean, boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        vo3 vo3Var = this.I0;
        if (vo3Var != null) {
            if (this.K0 && !z) {
                vo3Var.setVisibility(0);
            } else {
                vo3Var.setVisibility(8);
            }
        }
        D5(true);
        y5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final void t3(long j, boolean z) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                fq3[] fq3VarArr = this.i0;
                if (i < fq3VarArr.length) {
                    int childCount = fq3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.i0[i].a.getChildAt(i2);
                            if (childAt instanceof cm3) {
                                cm3 cm3Var = (cm3) childAt;
                                if (cm3Var.getDialogId() == j) {
                                    cm3Var.a0(z, true);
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
        pq7.v1(this.currentAccount).A4(0L, tL_pendingSuggestion.suggestion);
        y5();
    }

    public final void t5() {
        int i;
        int i2;
        Long l;
        if (this.Q0 == null && !yxa.v) {
            if (!this.O || this.I0.g()) {
                oja[] ojaVarArr = new oja[1];
                TLRPC.User f = hwc.h(hwc.w0).f();
                p5b titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.I3.f();
                    Drawable drawable = this.I3.f[0];
                    Rect rect = cn.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - cn.M(16.0f);
                    i = cn.M(4.0f) + (rect.centerX() - cn.M(16.0f));
                    ap apVar = this.J3;
                    if (apVar != null) {
                        apVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                zo3 zo3Var = new zo3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), ojaVarArr);
                if (f != null && km3.g(f.emoji_status) > 0) {
                    zo3Var.setExpireDateHint(km3.g(f.emoji_status));
                }
                Long l2 = this.G3;
                if (l2 != null) {
                    zo3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.I3.f[0];
                    if (drawable2 instanceof rn) {
                        l = Long.valueOf(((rn) drawable2).h());
                    } else {
                        l = null;
                    }
                    zo3Var.setSelected(l);
                }
                zo3Var.setSaveState(1);
                zo3Var.x(this.I3, titleTextView);
                ap3 ap3Var = new ap3(this, zo3Var);
                this.Q0 = ap3Var;
                ojaVarArr[0] = ap3Var;
                ap3Var.showAsDropDown(this.actionBar, cn.M(16.0f), i2, 48);
                ojaVarArr[0].a();
            }
        }
    }

    public final void u4() {
        pq7.v1(this.currentAccount).A4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        y5();
    }

    public final void u5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.u5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    @Override
    public final void v0(float f, int i) {
        t7 t7Var;
        if (i == 3 && (t7Var = this.p0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (yxa.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = x57.e0(this.currentAccount).H;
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
                            ok4.I(this.currentAccount).a0(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final java.util.ArrayList v3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.v3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void v4(im0 im0Var) {
        ArrayList arrayList = im0Var.c;
        if (arrayList.size() == 1) {
            c95 c95Var = new c95(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            c95Var.W0(true);
            showDialog(c95Var);
            return;
        }
        g85.c1(false, im0Var);
    }

    public final void v5(boolean z) {
        fq3[] fq3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            fq3VarArr = this.i0;
            if (i2 >= fq3VarArr.length) {
                break;
            }
            fq3VarArr[i2].a.I0();
            i2++;
        }
        if (z && fq3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = fq3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().U0().size()) {
            vp7 vp7Var = (vp7) getMessagesController().U0().get(this.i0[c].h);
            boolean d = vp7Var.d();
            fq3[] fq3VarArr2 = this.i0;
            if (d) {
                fq3 fq3Var = fq3VarArr2[c];
                fq3Var.s = this.W0;
                cq3 cq3Var = fq3Var.a;
                int i4 = cq3.F3;
                cq3Var.L1();
            } else {
                if (fq3VarArr2[c ^ 1].s == 7) {
                    fq3VarArr2[c].s = 8;
                } else {
                    fq3VarArr2[c].s = 7;
                }
                fq3VarArr2[c].a.setScrollEnabled(true);
                pq7 messagesController = getMessagesController();
                if (this.i0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                vp7[] vp7VarArr = messagesController.Q;
                vp7 vp7Var2 = vp7VarArr[c2];
                if (vp7Var2 != vp7Var) {
                    vp7VarArr[c2] = vp7Var;
                    int i5 = c2 ^ 1;
                    if (vp7VarArr[i5] == vp7Var) {
                        vp7VarArr[i5] = null;
                    }
                    if (vp7VarArr[c2] == null) {
                        if (vp7Var2 != null) {
                            vp7Var2.k.clear();
                            vp7Var2.l.clear();
                        }
                    } else {
                        messagesController.m5(null);
                    }
                }
            }
            fq3[] fq3VarArr3 = this.i0;
            if (fq3VarArr3.length > 1) {
                fq3VarArr3[1].I = vp7Var.p;
            }
            fq3 fq3Var2 = fq3VarArr3[c];
            lo3 lo3Var = fq3Var2.d;
            lo3Var.h = fq3Var2.s;
            lo3Var.f();
            fq3 fq3Var3 = this.i0[c];
            ho3 ho3Var = fq3Var3.c;
            if (fq3Var3.s == 0 && F3() && this.i0[c].w == 2) {
                i = 1;
            }
            ho3Var.g1(i, (int) this.R);
            T2(this.i0[c]);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            tp3 tp3Var = this.b0;
            fp0 fp0Var = this.b;
            tp3Var.setBlurredBackgroundVisibility(fp0Var.e);
            float a = y9f.a(fp0Var.e);
            yg0 yg0Var = this.g3;
            if (yg0Var != null) {
                yg0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                yg0 yg0Var2 = this.g3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                yg0Var2.setVisibility(i3);
            }
            if (this.z0 != null) {
                float V1 = cn.V1(0.9f, 1.0f, a);
                this.z0.setScaleX(V1);
                this.z0.setScaleY(V1);
                this.z0.setAlpha(a);
                f81 f81Var = this.z0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                f81Var.setVisibility(i2);
                this.A0.setAlpha(a);
                p22 p22Var = this.A0;
                if (i5 > 0) {
                    i4 = 0;
                }
                p22Var.setVisibility(i4);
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
        km0 a = km0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        im0 im0Var = a.c;
        if (im0Var != null && !set.contains(im0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = pq7.v1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            j38.f(i).k(j38.p5, new Object[0]);
        }
        pq7.v1(this.currentAccount).A4(0L, "BIRTHDAY_CONTACTS_TODAY");
        y5();
        w51 G = d61.b0(this).G(2131624048, 4, xo6.M0(2131753285, null));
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
        kea keaVar = this.d0;
        if (keaVar != null && keaVar.getVisibility() != 8) {
            f = this.d0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.O) {
            f2 = cn.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.O;
        float f11 = this.R;
        float f12 = this.C1;
        if (z) {
            f3 = (f * f12) + rl4.z(1.0f, f12, f2, f11);
            f4 = this.C3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.C3;
        }
        float f13 = f3 + f4 + this.X;
        tp3 tp3Var = this.b0;
        if (tp3Var != null && tp3Var.getVisibility() == 0) {
            f5 = this.b0.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = cn.M(4.0f) * f5;
        up3 up3Var = this.D0;
        if (up3Var != null) {
            up3Var.setTranslationY(f13 - M);
            f7 = this.D0.getAlpha();
            f8 = (this.D0.getUnreadOnlyBannerHeight() + cn.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        jq3 jq3Var = this.O1;
        if (jq3Var != null) {
            float f14 = f6 - M;
            int i2 = -cn.M(3.0f);
            if (this.e0 == null) {
                i = cn.M(44.0f);
            } else {
                i = 0;
            }
            jq3Var.setTranslationY(cn.V1(f14, i2 - i, this.b.e));
            f9 = this.O1.getMetadata().c.a;
            f10 = this.O1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        iq3 iq3Var = this.P1;
        if (iq3Var != null) {
            iq3Var.setTranslationY(f13 - M);
            float Y1 = cn.Y1(Math.min(f9, f7), cn.M(7.0f), cn.M(50.0f));
            iq3 iq3Var2 = this.P1;
            float min = Math.min(cn.M(40.0f), (f10 + f8) - Y1);
            Matrix matrix = iq3Var2.b;
            if (iq3Var2.e != Y1 || iq3Var2.f != min) {
                iq3Var2.e = Y1;
                iq3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = iq3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                iq3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f7, f9));
        }
    }

    public final int x3() {
        if (this.O) {
            return cn.M(48.0f) + cn.M(81.0f);
        }
        return cn.M(48.0f);
    }

    public final void x4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w51 I = d61.b0(this).I(2131624048, xo6.M0(2131746419, null), xo6.M0(2131746418, null));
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
                String M0 = xo6.M0(2131746415, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131746416, null);
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                showDialog(efVar);
                return;
            }
            return;
        }
        ax2.v(null, 2131743325, d61.b0(this), 2131624012, 36);
    }

    public final void x5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.x5(boolean):void");
    }

    @Override
    public final void y() {
        Z4(true, true);
    }

    public final int y3() {
        if (this.O) {
            return cn.M(81.0f);
        }
        return 0;
    }

    public final void y4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
        tLMethod_account_updateBirthday.birthday = tL_birthday;
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (b2 != null) {
            tL_birthday2 = b2.birthday;
            b2.flags2 |= 32;
            b2.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().m2();
        getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new eq0(this, b2, tL_birthday2, (byte) 21), 1024);
        pq7.v1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        y5();
    }

    public final void y5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.y5():void");
    }

    public final vp7 z3(fq3 fq3Var) {
        char c;
        if (fq3Var != null) {
            int i = fq3Var.s;
            if (i == 7 || i == 8) {
                vp7[] vp7VarArr = getMessagesController().Q;
                if (fq3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return vp7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void z4() {
        pq7.v1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        y5();
        w51 K = d61.b0(this).K(2131623982, xo6.M0(2131753668, null), xo6.M0(2131745048, null), new gn3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        bea beaVar;
        cq3 cq3Var;
        boolean z;
        int i;
        try {
            oo3 oo3Var = this.G1;
            if (oo3Var != null && oo3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(l8c.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(l8c.s8));
            }
            up3 up3Var = this.D0;
            int i2 = 0;
            if (up3Var != null && (up3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null && aVar.D()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.D0.getSelectorDrawable();
                if (z) {
                    i = l8c.pi;
                } else {
                    i = l8c.E8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.P(getThemedColor(l8c.K8), false);
                    this.actionBar.P(getThemedColor(l8c.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(l8c.X5));
                }
                F5();
            }
            if (this.i0 != null) {
                while (true) {
                    fq3[] fq3VarArr = this.i0;
                    if (i2 >= fq3VarArr.length) {
                        break;
                    }
                    fq3 fq3Var = fq3VarArr[i2];
                    if (fq3Var != null && (cq3Var = fq3Var.a) != null) {
                        cq3Var.setGlowColor(getThemedColor(l8c.X5));
                    }
                    i2++;
                }
            }
            np3 np3Var = this.G0;
            if (np3Var != null && (beaVar = np3Var.e0) != null) {
                beaVar.setGlowColor(getThemedColor(l8c.X5));
            }
            qo3 qo3Var = this.H1;
            if (qo3Var != null) {
                qo3Var.setScrimViewBackgroundColor(getThemedColor(l8c.X5));
            }
            ws5 ws5Var = this.t0;
            if (ws5Var != null) {
                ws5Var.i(getThemedColor(l8c.oj));
            }
            ws5 ws5Var2 = this.u0;
            if (ws5Var2 != null) {
                ws5Var2.i(getThemedColor(l8c.oj));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void K() {
    }
}
