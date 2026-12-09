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
public class bm3 extends e implements zu7, mo4, ab4, bp6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final ii3 H4 = new ii3((byte) 1);
    public static float I4;
    public pl3 A0;
    public yb2 A1;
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
    public il3 D0;
    public jk3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public cra E0;
    public lk3 E1;
    public vl3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public qk3 F0;
    public t7 F1;
    public ArrayList F2;
    public om F3;
    public boolean G;
    public cm3 G0;
    public final TextPaint G1;
    public String G2;
    public yn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public hk3 H1;
    public CharSequence H2;
    public tk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public vma I2;
    public final ik3 I3;
    public ValueAnimator J;
    public float J0;
    public hk3 J1;
    public gg3 J2;
    public final ik3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public cv4 K3;
    public boolean L;
    public wb L0;
    public em3 L1;
    public boolean L2;
    public t7d L3;
    public boolean M;
    public wz5 M0;
    public dm3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public vk3 N0;
    public n9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public an3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public nhc P1;
    public int P2;
    public final uga P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final lj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public kq2 S1;
    public int S2;
    public boolean S3;
    public e41 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final lj3 T3;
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
    public j28 X0;
    public boolean X1;
    public boolean X2;
    public mb3 X3;
    public ol3 Y;
    public yh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public p4a Z;
    public yh3 Z0;
    public TLObject Z1;
    public bm3 Z2;
    public ArrayList Z3;
    public final byte a;
    public c4a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final nn0 b;
    public lrc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final nn0 c;
    public dl4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final nn0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public lf0 d3;
    public float d4;
    public final nn0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public zc0 e3;
    public boolean e4;
    public final nn0 f;
    public am3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public t7 g0;
    public oe0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final nn0 h;
    public t7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public mt5 h4;
    public zs3 i0;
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
    public final nn0 n;
    public t7 n0;
    public t7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public n59 o0;
    public t7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public c8 p0;
    public c8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public yl5 q0;
    public c8 q1;
    public String q2;
    public e41 q3;
    public int q4;
    public final nn0 r;
    public yl5 r0;
    public c8 r1;
    public final ll7 r2;
    public final po r3;
    public final et3 r4;
    public final nn0 s;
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
    public it4 u0;
    public c8 u1;
    public boolean u2;
    public boolean u3;
    public final s45 u4;
    public it4 v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final sm0 v4;
    public final bcd w;
    public l61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final sm0 w4;
    public boolean x;
    public t02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final sm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public final sm0 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public tj3 z4;

    public bm3(Bundle bundle) {
        super(bundle);
        byte b;
        sm0 sm0Var;
        sm0 sm0Var2;
        sm0 sm0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        t63 t63Var = t63.h;
        this.b = new nn0(1, this, t63Var, 350L, false);
        this.c = new nn0(2, this, t63Var, 350L, false);
        this.d = new nn0(3, this, t63Var, 350L, false);
        this.e = new nn0(4, this, t63Var, 350L, false);
        this.f = new nn0(5, this, t63Var, 350L, false);
        this.h = new nn0(6, this, t63Var, 350L, false);
        this.n = new nn0(7, this, t63Var, 350L, false);
        this.r = new nn0(8, this, t63Var, 350L, false);
        this.s = new nn0(9, this, t63Var, 350L, false);
        this.w = new bcd(new lj3(this, (byte) 7));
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
        this.I3 = new ik3(this, (byte) 0);
        this.J3 = new ik3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = od4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.P3 = new uga(new hu3((byte) 23), (HashSet) hashMap.get(Integer.valueOf(i2)), new te(i2, (byte) 5));
        this.Q3 = new lj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new lj3(this, (byte) 9);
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
        s45 d = this.glassEngine.d(new hj3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            et3 et3Var = new et3(false);
            this.r4 = et3Var;
            v45 v45Var = new v45(d);
            this.t4 = v45Var;
            v45Var.f = d;
            v45Var.d = et3Var;
            v45Var.e = -2;
            v45 v45Var2 = new v45(null);
            this.s4 = v45Var2;
            v45Var2.f = d;
            v45Var2.d = et3Var;
            v45Var2.e = -3;
            sm0Var2 = new sm0(v45Var, v45Var, v45Var);
            this.x4 = sm0Var2;
            sm0Var2.k = true;
            if (be6.e(262144)) {
                M = bm.M(8.0f);
            } else {
                M = bm.M(48.0f);
            }
            sm0Var2.d = M;
            sm0Var2.e = M;
            sm0Var = new sm0(v45Var2, v45Var2, v45Var2);
            this.v4 = sm0Var;
            sm0Var.k = true;
            int M2 = bm.M(48.0f);
            sm0Var.d = M2;
            sm0Var.e = M2;
            sm0Var3 = new sm0(v45Var2, v45Var2, v45Var2);
            this.w4 = sm0Var3;
        } else {
            this.r4 = null;
            this.s4 = null;
            this.t4 = null;
            sm0Var = new sm0(d, d, d);
            this.v4 = sm0Var;
            sm0Var2 = new sm0(d, d, d);
            this.x4 = sm0Var2;
            sm0Var3 = new sm0(d, d, d);
            this.w4 = sm0Var3;
        }
        sm0 sm0Var4 = new sm0(d, d, d);
        this.y4 = sm0Var4;
        y35 y35Var = this.glassEngine;
        sm0Var2.j = y35Var;
        sm0Var.j = y35Var;
        sm0Var3.j = y35Var;
        sm0Var4.j = y35Var;
    }

    public static void B3(kw1 kw1Var, pa7 pa7Var) {
        CharSequence charSequence;
        if (pa7Var != null && pa7Var.s2()) {
            try {
                if (!TextUtils.isEmpty(pa7Var.z)) {
                    charSequence = pa7Var.z;
                } else {
                    charSequence = pa7Var.v;
                }
                CharSequence y1 = bm.y1(charSequence, pa7Var.a2, null);
                if (y1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) y1;
                    rr4[] rr4VarArr = (rr4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), rr4.class);
                    if (rr4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(rr4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(rr4VarArr[0]);
                        for (int i = 1; i < rr4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(rr4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(rr4VarArr[i]);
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
                        kw1Var.Mb(pa7Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public static yh3 m3(am3 am3Var) {
        xl3 xl3Var = am3Var.a;
        for (int i = 0; i < xl3Var.getChildCount(); i++) {
            View childAt = xl3Var.getChildAt(i);
            if (childAt instanceof yh3) {
                yh3 yh3Var = (yh3) childAt;
                if (yh3Var.V()) {
                    return yh3Var;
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
            xi7 s1 = xi7.s1(i);
            if (s1.m2 == 0 && !s1.getUserConfig().T) {
                SharedPreferences sharedPreferences = xi7.s1(s1.currentAccount).Z3;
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
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new be7(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new id7(s1, (byte) 7));
            }
            if (!s1.getUserConfig().U && !s1.n2) {
                s1.n2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new id7(s1, (byte) 13));
            }
            s1.d3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.w3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new id7(s1, (byte) 6));
            }
            s1.o3(0, njc.h(i).f(), false);
            sx2.r(i).f();
            dy6.d0(i).w(false);
            bm.g3(new ed3(k5Var, (byte) 5), 200L);
            Iterator it = s1.B3.iterator();
            while (it.hasNext()) {
                dy6.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public final void A2(bl4 bl4Var) {
        il3 il3Var;
        if (this.s3 && (il3Var = this.D0) != null) {
            ArrayList arrayList = il3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (bl4Var.b((bl4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(bl4Var);
            ol3 ol3Var = this.Y;
            ArrayList arrayList2 = ol3Var.H;
            arrayList2.add(bl4Var);
            ol3Var.K = arrayList2.size() - 1;
            ol3Var.f();
            this.Y.r.getText().clear();
            t5(true, null, null, false, true);
        }
    }

    public final void A3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (!z || !this.d2) {
            this.a4 = z;
            v5(true);
            if (z) {
                yl5 yl5Var = this.q0;
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                yl5 yl5Var2 = this.r0;
                if (yl5Var2 != null) {
                    yl5Var2.f(true);
                }
            }
        }
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !bkc.B(user) && !bkc.z(user)) {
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
                pa7 pa7Var = (pa7) obj;
                if (pa7Var.F0() != null && pa7Var.F0().size >= 157286400) {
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
            pa7 pa7Var2 = (pa7) obj2;
            if (pa7Var2.F0() != null && pa7Var2.F0().size >= 157286400) {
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
    public final v45 B() {
        return this.t4;
    }

    public final void B2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && mw7.z0(parentActivity)) {
                if (z) {
                    showDialog(new mw7(parentActivity, !c5f.a(), new mj3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    de deVar = dk.v(parentActivity, new aj3(this, (byte) 1)).a;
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
        vy0 i4 = js8.i(getParentActivity(), false, 1, null);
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
        if (bna.l1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = kh6.M0(2131748417, null);
        } else {
            str = null;
        }
        if (bna.l1) {
            i3 = 2131746912;
        } else {
            i3 = 2131749062;
        }
        CharSequence[] charSequenceArr = {str, kh6.M0(i3, null)};
        z30 z30Var = new z30(this, (byte) 1);
        i4.L = charSequenceArr;
        i4.M = iArr;
        i4.K = z30Var;
        showDialog(i4);
    }

    public final void B5(TLRPC.User user, boolean z) {
        om omVar;
        iwb iwbVar;
        qk3 qk3Var = this.F0;
        om omVar2 = null;
        if (qk3Var != null && (omVar = qk3Var.b0) != null && qk3Var.r0 != null) {
            Long i = bkc.i(user);
            if (i != null) {
                omVar.j(i.longValue(), z);
                omVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    xi7.s1(qk3Var.f);
                    if (xi7.F2(user)) {
                        if (qk3Var.O0 == null) {
                            qk3Var.O0 = qk3Var.getContext().getResources().getDrawable(2131232317).mutate();
                            qk3Var.O0 = new pm(bm.M(18.0f), bm.M(18.0f), qk3Var.O0);
                        }
                        Drawable drawable = qk3Var.O0;
                        int i2 = nwb.oi;
                        bm3 bm3Var = qk3Var.f0;
                        if (bm3Var != null) {
                            iwbVar = bm3Var.getResourceProvider();
                        } else {
                            iwbVar = null;
                        }
                        lxb.x(qk3Var, drawable, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
                        omVar.g(qk3Var.O0, z);
                        omVar.m(false, z);
                    }
                }
                omVar.g(null, z);
                omVar.m(false, z);
            }
            omVar.k(Integer.valueOf(qk3Var.f(nwb.oi)));
            qk3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = bkc.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new gj3(this, (byte) 1));
                m9a.s(this.currentAccount);
            } else {
                if (user != null) {
                    xi7.s1(this.currentAccount);
                    if (xi7.F2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232317).mutate();
                            this.M3 = new pm(bm.M(18.0f), bm.M(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(nwb.oi);
                        this.E4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new gj3(this, (byte) 2));
                        m9a.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            om omVar3 = this.F3;
            int i4 = nwb.oi;
            omVar3.k(Integer.valueOf(getThemedColor(i4)));
            yn ynVar = this.G3;
            if (ynVar != null) {
                ynVar.setColor(getThemedColor(i4));
            }
            vk3 vk3Var = this.N0;
            if (vk3Var != null && (vk3Var.getContentView() instanceof m9a)) {
                qua titleTextView = this.actionBar.getTitleTextView();
                m9a m9aVar = (m9a) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    om omVar4 = this.F3;
                    if (rightDrawable == omVar4) {
                        omVar2 = omVar4;
                    }
                }
                m9aVar.y(omVar2, titleTextView);
            }
        }
    }

    public final void C2(CharSequence charSequence) {
        int i;
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                vma vmaVar = new vma(getParentActivity(), getResourceProvider());
                this.I2 = vmaVar;
                vmaVar.setLayoutClickListener(new gj3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new hj3(this, (byte) 11));
                jk3 jk3Var = this.D1;
                vma vmaVar2 = this.I2;
                if (vmaVar2 == null) {
                    jk3Var.getClass();
                } else {
                    jk3Var.v2 = vmaVar2;
                    jk3Var.addView(vmaVar2, 0, k1f.e(-1, 48, 51));
                    jk3Var.V3 = false;
                    jk3Var.T();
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
                    vma vmaVar3 = this.I2;
                    vmaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        vmaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        vma vmaVar4 = this.I2;
                        vmaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            vmaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            jk3 jk3Var2 = this.D1;
            if (y3()) {
                i = 2131754447;
            } else {
                i = 2131745126;
            }
            jk3Var2.setOverrideHint(kh6.M0(i, null));
            Q2();
            if (this.I2.getMode() != 0) {
                this.D1.l2(false, false);
            }
            z5();
        }
    }

    public final void C3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.C3(int):void");
    }

    public final void C4(android.view.View r27, int r28, defpackage.gf9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.C4(android.view.View, int, gf9):void");
    }

    public final void C5() {
        yl5 yl5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            u5();
            if (!this.R3 && l5 && (yl5Var = this.q0) != null) {
                yl5Var.w();
            }
            this.R3 = l5;
        }
        it4 it4Var = this.u0;
        if (it4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            it4Var.setImageResource(2131231201);
            this.u0.setContentDescription(kh6.M0(2131751312, null));
            return;
        }
        it4Var.setImageResource(2131231112);
        this.u0.setContentDescription(kh6.M0(2131748005, null));
    }

    @Override
    public final void D(float f, int i) {
        t7 t7Var;
        if (i == 3 && (t7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (bna.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = dy6.d0(this.currentAccount).E;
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
                            hf4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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
                    sb.append(kh6.M0(2131745565, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = gi3.k(i2, longValue);
                    } else {
                        r = gi3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return kh6.a0(null, null, 2131745103, sb.toString());
        }
        return kh6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void D3() {
        this.glassEngine.g();
    }

    public final boolean D4(View view, int i, float f, gf9 gf9Var) {
        d5a d5aVar;
        long j;
        d5a d5aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof an3) && gf9Var.d(i) != 21) {
            if (!this.actionBar.C() && !bm.R1() && !this.n2 && (view instanceof yh3)) {
                yh3 yh3Var = (yh3) view;
                if (!getMessagesController().v2(yh3Var.getDialogId()) && !this.H3.c() && yh3Var.Y(f)) {
                    return c5(yh3Var);
                }
            }
            tk3 tk3Var = this.H3;
            if (tk3Var == null || !tk3Var.c()) {
                il3 il3Var = this.D0;
                boolean z = true;
                if (il3Var != null && gf9Var == (d5aVar2 = il3Var.e0)) {
                    Object I = d5aVar2.I(i);
                    il3 il3Var2 = this.D0;
                    if (!il3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = kh6.M0(2131752012, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                deVar.U = kh6.a0("ClearSearchSingleChatAlertText", null, 2131752011, bs4.j(this.currentAccount, chat, false));
                            } else {
                                deVar.U = kh6.a0("ClearSearchSingleChatAlertText", null, 2131752011, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                deVar.U = kh6.a0("ClearSearchSingleChatAlertText", null, 2131752011, kh6.M0(2131745565, null));
                            } else {
                                deVar.U = kh6.a0("ClearSearchSingleUserAlertText", null, 2131752009, sx2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            deVar.U = kh6.a0("ClearSearchSingleUserAlertText", null, 2131752009, sx2.m(0, X1.first_name, X1.last_name));
                            E = gi3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(kh6.M0(2131752013, null), new q12(this, E, (byte) 1));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            lxb.X(textView, nwb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    il3Var = il3Var2;
                }
                if (il3Var != null && gf9Var == (d5aVar = il3Var.e0)) {
                    if (this.n2) {
                        C4(view, i, gf9Var);
                        return false;
                    }
                    if ((view instanceof m39) && !d5aVar.N(i)) {
                        j = ((m39) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        h5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((mm3) gf9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || d3()) && H5(dialog.id)) {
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
                                    f8c f8cVar = new f8c(bundle);
                                    f8cVar.M0 = this;
                                    presentFragment(f8cVar);
                                    return false;
                                }
                                z2(dialog.id, view);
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
        qk3 qk3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i3;
        qk3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.L && !this.N) {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -q3()) + (-bm.M(81.0f))) - bm.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                qk3 qk3Var2 = this.F0;
                qk3Var2.setClipTop((int) (bm.m - qk3Var2.getY()));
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
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -q3()) + this.y3)) - bm.M(8.0f));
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

    public final int E2() {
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
            if (njc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new l23((byte) 12));
        wz5 K = wz5.K(this, view);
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
                int i3 = nwb.i6;
                Drawable Y = nwb.Y(getThemedColor(i3), 0, 0);
                hxb M = lxb.M(i3);
                iwb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                lxb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = njc.h(intValue).f();
                zc0 zc0Var = new zc0((iwb) null);
                zc0Var.q(f);
                nl3 nl3Var = new nl3(this, getParentActivity(), z);
                linearLayout.addView(nl3Var, k1f.t(34, 34, 16, 12, 0, 0, 0));
                lf0 lf0Var = new lf0(getParentActivity());
                if (z) {
                    lf0Var.setScaleX(0.833f);
                    lf0Var.setScaleY(0.833f);
                }
                lf0Var.setRoundRadius(bm.M(16.0f));
                lf0Var.getImageReceiver().d = intValue;
                lf0Var.g(f, zc0Var);
                nl3Var.addView(lf0Var, k1f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                lxb.X(textView, nwb.j5, getResourceProvider());
                textView.setText(bkc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, k1f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue(this, intValue, K, (byte) 7));
                K.r(linearLayout, k1f.o(230, 48));
            }
        }
        ShapeDrawable b0 = nwb.b0(bm.M(24.0f), getThemedColor(nwb.d6));
        b0.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
        K.G.set(-bm.M(4.0f), -bm.M(4.0f), -bm.M(4.0f), -bm.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -bm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        reb u3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            tk3 tk3Var = this.H3;
            if ((tk3Var == null || !tk3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.C() && !this.n2) {
                gkb gkbVar = gkb.H2;
                int i2 = 0;
                if ((gkbVar != null && gkbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
                    z = false;
                }
                if (!F3() && u3().H()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.a3 != 0) {
                    z3 = false;
                } else if (F3()) {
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
                    qk3 qk3Var = this.F0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    qk3Var.p(z, z5);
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
                        this.K.setInterpolator(t63.f);
                        this.K.start();
                    } else {
                        qk3 qk3Var2 = this.F0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        qk3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new hl3(this, f5, z3, f3));
                        this.J.addListener(new zk3(this, z3, (byte) 2));
                        this.J.setDuration(200L);
                        this.J.setInterpolator(t63.f);
                        this.J.start();
                        return;
                    }
                    this.L = z3;
                    qk3 qk3Var3 = this.F0;
                    if ((z3 || this.M) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    qk3Var3.setVisibility(i3);
                    if (!z3) {
                        W4(0.0f);
                    } else {
                        this.A3 = -bm.M(81.0f);
                        W4(-p3());
                    }
                    while (true) {
                        am3[] am3VarArr = this.f0;
                        if (i2 >= am3VarArr.length) {
                            break;
                        }
                        am3 am3Var = am3VarArr[i2];
                        if (am3Var != null) {
                            am3Var.a.requestLayout();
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

    @Override
    public final List F() {
        return Arrays.asList(new lo4(kh6.M0(2131751606, null)), new lo4(kh6.M0(2131752034, null), new bj3(this, (byte) 28)), new lo4(kh6.M0(2131751607, null), new bj3(this, (byte) 29)));
    }

    public final boolean F2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (M0 != null && !we2.l(M0)) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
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
            ((ia9) ((zc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            mt5 mt5Var = new mt5(0, true, true);
            this.h4 = mt5Var;
            mt5Var.I = true;
            mt5Var.a = this;
            mt5Var.b = new ml3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(njc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = njc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        f32 f32Var = this.h4.c;
        if (f32Var != null) {
            f32Var.O();
        }
        mt5 mt5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        mt5Var2.n(z, new bj3(this, (byte) 5), new dj3(this, (byte) 0), 0);
    }

    public final void F5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            di7 w3 = w3();
            this.U3 = -1;
            boolean z3 = false;
            if (w3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(w3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            pl3 pl3Var = this.A0;
            if (z && pl3Var.getVisibility() == 0) {
                z3 = true;
            }
            pl3Var.m(z2, z3);
        }
    }

    public final void G2() {
        int themedColor;
        nr8 nr8Var;
        fk3 fk3Var;
        d5a d5aVar;
        dxb dxbVar;
        il3 il3Var = this.D0;
        if (il3Var != null && (d5aVar = il3Var.e0) != null && (dxbVar = d5aVar.l0) != null) {
            int childCount = dxbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = dxbVar.getChildAt(i);
                if (childAt instanceof sl5) {
                    sl5 sl5Var = (sl5) childAt;
                    zc0 zc0Var = sl5Var.c;
                    boolean D = gi3.D(sl5Var.f);
                    int i2 = sl5Var.h;
                    if (D) {
                        TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(sl5Var.f));
                        sl5Var.e = X1;
                        zc0Var.q(X1);
                    } else {
                        zc0Var.p(xi7.s1(i2).M0(Long.valueOf(-sl5Var.f)));
                        sl5Var.e = null;
                    }
                    sl5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                am3[] am3VarArr = this.f0;
                if (i3 >= am3VarArr.length) {
                    break;
                }
                am3 am3Var = am3VarArr[i3];
                if (am3Var != null && (fk3Var = am3Var.n) != null) {
                    fk3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(nwb.G8), true);
            this.actionBar.N(getThemedColor(nwb.E8), false, true);
            this.actionBar.N(getThemedColor(nwb.F8), true, true);
            this.actionBar.O(getThemedColor(nwb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(nwb.oi);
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
        an3 an3Var = this.O1;
        if (an3Var != null) {
            nwb.H1(an3Var.getBackground(), nwb.x0(null, nwb.i6, false), true);
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(nwb.v8));
        }
        jk3 jk3Var = this.D1;
        if (jk3Var != null) {
            jk3Var.updateColors();
        }
        pl3 pl3Var = this.A0;
        if (pl3Var != null) {
            qm0 qm0Var = pl3Var.G0;
            if (qm0Var != null) {
                qm0Var.updateColors();
            }
            rp0 rp0Var = pl3Var.A0;
            if (rp0Var != null) {
                rp0Var.e();
            }
            pl3Var.invalidate();
        }
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            dl4Var.updateColors();
        }
        il3 il3Var2 = this.D0;
        if (il3Var2 != null && (nr8Var = il3Var2.s0) != null) {
            nr8Var.c();
        }
        lrc lrcVar = this.b0;
        if (lrcVar != null) {
            lrcVar.updateColors();
        }
        c4a c4aVar = this.a0;
        if (c4aVar != null) {
            c4aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = vo2.o(getThemedColor(nwb.d6), 100);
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
        it4 it4Var = this.u0;
        if (it4Var != null) {
            it4Var.updateColors();
        }
        it4 it4Var2 = this.v0;
        if (it4Var2 != null) {
            it4Var2.updateColors();
        }
        int i4 = nwb.d6;
        this.u4.a(getThemedColor(i4));
        em3 em3Var = this.L1;
        if (em3Var != null) {
            em3Var.updateColors();
        }
        dm3 dm3Var = this.M1;
        if (dm3Var != null) {
            dm3Var.setColor(nwb.x0(null, i4, false));
        }
        hk3 hk3Var = this.J1;
        if (hk3Var != null) {
            hk3Var.updateColors();
        }
        hk3 hk3Var2 = this.H1;
        if (hk3Var2 != null) {
            hk3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        qk3 qk3Var = this.F0;
        if (qk3Var != null) {
            qk3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(nwb.Vl)) != this.D4) {
            this.D4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        ol3 ol3Var = this.Y;
        if (ol3Var != null) {
            ol3Var.updateColors();
        }
    }

    public final boolean G3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!bkc.w(X1)) {
            return false;
        }
        ArrayList l = xi7.s1(this.currentAccount).j4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !xi7.s1(this.currentAccount).j4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void G4() {
        if (!this.R3) {
            yl5 yl5Var = this.r0;
            if (yl5Var != null) {
                if (yl5Var.W) {
                    return;
                }
                bm.E2(yl5Var);
            }
            SpannableStringBuilder Q2 = bm.Q2(kh6.N0("StoriesPremiumHint2").replace('\n', ' '), nwb.vj, 0, new lj3(this, (byte) 16), null);
            yl5 yl5Var2 = new yl5(getParentActivity(), 2);
            yl5Var2.r(8.0f);
            yl5Var2.d = 8000L;
            yl5Var2.j(true);
            yl5Var2.q(true);
            yl5Var2.h = bm.q.x - bm.M(148.0f);
            yl5Var2.u(Q2);
            yl5Var2.o(1.0f, -40.0f);
            yl5Var2.i(getThemedColor(nwb.uj));
            this.r0 = yl5Var2;
            yl5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, k1f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        yl5 yl5Var3 = this.q0;
        if (yl5Var3 != null) {
            yl5Var3.f(true);
        }
        uy n = xi7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new fa6(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        gkb D = gkb.D(getParentActivity(), this.currentAccount);
        D.y = new kk3(this);
        D.R(null);
    }

    public final void G5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.G5(int, boolean):void");
    }

    public final void H2() {
        bm.g3(new bj3(this, (byte) 7), 300L);
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.f0[0].s;
            di7 di7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.E(null))) {
                di7[] di7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                di7Var = di7VarArr[c];
            }
            if (di7Var != null) {
                if (di7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean H4(am3 am3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (am3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(am3Var)) {
                    return true;
                }
                di7 r3 = r3(am3Var);
                if (r3 != null) {
                    int i = r3.g;
                    int i2 = xi7.w5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (gi3.B(j) && (a1 = xi7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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

    public final boolean H5(long j) {
        TLRPC.Chat M0;
        jk3 jk3Var;
        if ((this.U0 <= 1 && ((jk3Var = this.D1) == null || jk3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !gi3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || we2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        dk.r0(this, kh6.M0(2131744974, null), kh6.M0(2131744966, null), null);
        return false;
    }

    public final boolean I2(am3 am3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int p3 = p3();
            int q3 = q3();
            if (i != 0 && i != p3 && i != q3 && am3Var.a.canScrollVertically(-1)) {
                if (q3 < i && i < p3) {
                    int M = bm.M(48.0f);
                    int i2 = i - q3;
                    int i3 = M / 2;
                    jq jqVar = am3Var.b;
                    if (i2 < i3) {
                        jqVar.z(-i2);
                        return true;
                    }
                    jqVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / bm.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                jq jqVar2 = am3Var.b;
                if (i4 < 0) {
                    jqVar2.z(-i);
                    return true;
                }
                jqVar2.z(q3 - i);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I3(int i) {
        char c;
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            xi7 messagesController = getMessagesController();
            di7[] di7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.u2(di7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(am3 am3Var) {
        if (am3Var == null) {
            return false;
        }
        if (K3(am3Var)) {
            return true;
        }
        di7 r3 = r3(am3Var);
        if (r3 != null) {
            int i = r3.g;
            int i2 = xi7.w5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean J2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 != 15 && i2 != 16 && this.j2 == null && this.u2) {
            if (gi3.y(j)) {
                long j2 = -j;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                if (we2.T(M0) && !M0.megagroup) {
                    if (!this.s2) {
                        TLRPC.Chat M02 = xi7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((we2.n(M02) || M02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = kh6.M0(2131745260, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M03;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        deVar.U = kh6.M0(2131743677, null);
                    } else if (i3 == 2) {
                        deVar.U = kh6.M0(2131746253, null);
                    } else {
                        deVar.U = kh6.M0(2131752407, null);
                    }
                    alertDialog$Builder.g(kh6.M0(2131747497, null), null);
                    showDialog(deVar);
                    return false;
                }
                return true;
            } else if (gi3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = kh6.M0(2131745260, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M04;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        deVar2.U = kh6.M0(2131743676, null);
                    } else if (i4 != 0) {
                        deVar2.U = kh6.M0(2131746842, null);
                    } else {
                        deVar2.U = kh6.M0(2131748842, null);
                    }
                    alertDialog$Builder2.g(kh6.M0(2131747497, null), null);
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
            if (we2.r0(chat)) {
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
            getNotificationCenter().k(dv7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final void K2(boolean z) {
        kq2 kq2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        em3 em3Var = this.L1;
        if (em3Var != null && (kq2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            em3Var.j(kq2Var, z2, z);
            this.S1.setTitle(kh6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean K3(am3 am3Var) {
        if (am3Var != null && I3(am3Var.s)) {
            return true;
        }
        return false;
    }

    public final void K4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void L2(defpackage.am3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.L2(am3):void");
    }

    public final void L3() {
        l31 l31Var = new l31(getParentActivity(), this.resourceProvider);
        l31Var.h(2131624009, new String[0]);
        l31Var.b.setText(kh6.M0(2131742302, null));
        e41.g(this, l31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, di7 di7Var, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        boolean L3;
        int i4 = 0;
        if (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int K0 = this.f0[0].c.K0();
        if (di7Var != null) {
            int i5 = di7Var.j.get(j, Integer.MIN_VALUE);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 <= i2 && z2) {
            U4(true, true);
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
        if (di7Var != null) {
            LongSparseIntArray longSparseIntArray = di7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(di7Var);
            }
            L3 = true;
        } else {
            L3 = getMessagesController().L3(j, z, null, -1L);
        }
        if (L3) {
            if (z3) {
                if (this.T0 != 10) {
                    A3(false);
                }
                R4(true, false);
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
                    am3 am3Var = this.f0[0];
                    ck3 ck3Var = am3Var.c;
                    if (am3Var.s == 0 && x3() && this.f0[0].w == 2) {
                        i4 = 1;
                    }
                    ck3Var.g1(i4, (int) this.O);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    bm.g3(new bj3(this, (byte) 26), 200L);
                    return;
                }
            }
            U4(false, true);
        }
    }

    public final void M2() {
        getMessagesStorage().getClass();
    }

    public final void M3(int i) {
        Object obj;
        sgc G = this.D0.r0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = zs0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.a3(j);
            }
            presentFragment(f0);
        } else if (obj instanceof pa7) {
            pa7 pa7Var = (pa7) obj;
            Bundle bundle = new Bundle();
            int i3 = (pa7.B0(pa7Var.k) > 0L ? 1 : (pa7.B0(pa7Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = pa7Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", pa7.B0(message));
            } else {
                bundle.putLong("chat_id", -pa7.B0(message));
            }
            bundle.putInt("message_id", pa7Var.f1());
            kw1 kw1Var = new kw1(bundle);
            B3(kw1Var, pa7Var);
            presentFragment(kw1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(nwb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        W2();
    }

    public final void N2() {
        if (this.f0 != null) {
            int E2 = E2();
            int i = 0;
            while (true) {
                am3[] am3VarArr = this.f0;
                if (i < am3VarArr.length) {
                    am3 am3Var = am3VarArr[i];
                    if (am3Var != null) {
                        xl3 xl3Var = am3Var.a;
                        xl3Var.setPadding(0, xl3Var.h3, 0, E2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void N3(int i) {
        Object obj;
        TLRPC.User user;
        y4a y4aVar = this.D0.r0;
        if (i >= y4aVar.a0 && i < y4aVar.b0) {
            sgc G = y4aVar.G(i);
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
            String M0 = kh6.M0(2131754165, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.a0(null, null, 2131754164, "\"" + bkc.r(user) + "\"");
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder.j(kh6.M0(2131745987, null), new n92(this, (TLRPC.User) obj, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        am3[] am3VarArr = this.f0;
        if (am3VarArr != null && !this.U1) {
            for (am3 am3Var : am3VarArr) {
                if (am3Var.getVisibility() == 0) {
                    if (z) {
                        ak3 ak3Var = am3Var.y;
                        ak3Var.D();
                        ak3Var.A = true;
                    }
                    am3Var.b(z);
                    L2(am3Var);
                }
            }
        }
        pl3 pl3Var = this.A0;
        if (pl3Var != null && pl3Var.getVisibility() == 0) {
            this.A0.d();
        }
    }

    public final void O2() {
        yb2 yb2Var = this.A1;
        if (yb2Var != null) {
            yb2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f));
        }
    }

    public final void O3(am3 am3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof bb5) {
            return;
        }
        boolean z = view instanceof yh3;
        if (z) {
            yh3 yh3Var = (yh3) view;
            if (yh3Var.n2) {
                i5(yh3Var.getDialogId(), view);
                return;
            }
        }
        if (d3()) {
            D4(view, i, 0.0f, am3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof gtb)) {
            am3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle k = lu2.k("forImport", true);
            k.putLongArray("result", new long[]{getUserConfig().e()});
            k.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                k.putString("title", string);
            }
            ki5 ki5Var = new ki5(k);
            ki5Var.Z = new dk3(this);
            presentFragment(ki5Var);
            return;
        }
        if ((view instanceof an3) && ((i2 = am3Var.s) == 7 || i2 == 8)) {
            km3 km3Var = (km3) am3Var.d.N.get(0);
            if (km3Var != null && km3Var.a == 17) {
                tL_chatlists_chatlistUpdates = km3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                di7 di7Var = getMessagesController().N[am3Var.s - 7];
                if (di7Var != null) {
                    int i5 = di7Var.a;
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
                            } else if (((di7) arrayList2.get(i4)).a == i5) {
                                wz0Var.T1 = ((di7) arrayList2.get(i4)).b;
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
            ImageReceiver imageReceiver = ((yh3) view).Y1;
            bm.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, am3Var.d);
    }

    public final void O4(am3 am3Var) {
        int i;
        bo4 bo4Var;
        if (am3Var.getVisibility() != 0) {
            return;
        }
        int i2 = am3Var.d.w;
        if (am3Var.s == 0 && x3() && am3Var.a.getChildCount() == 0 && am3Var.w == 2) {
            ((ra6) am3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        am3Var.d.getClass();
        am3Var.d.Q();
        int b = am3Var.d.b();
        if (b == 1 && i2 == 1 && am3Var.d.d(0) == 5) {
            am3Var.b(true);
        } else {
            am3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                am3Var.E.b(i2);
            }
        }
        try {
            xl3 xl3Var = am3Var.a;
            if (this.Y2 == 0 && this.a3 == 0) {
                bo4Var = am3Var.x;
            } else {
                bo4Var = null;
            }
            xl3Var.setEmptyView(bo4Var);
        } catch (Exception e) {
            mf4.g(e, true);
        }
        L2(am3Var);
    }

    public final void P2() {
        int i;
        am3 am3Var;
        boolean z = true;
        float o3 = o3(true);
        pl3 pl3Var = this.A0;
        if (pl3Var != null) {
            if (pl3Var.getAlpha() == o3) {
                z = false;
            }
            float U1 = bm.U1(0.98f, 1.0f, o3);
            this.A0.setAlpha(o3);
            this.A0.setScaleX(U1);
            this.A0.setScaleY(U1);
            pl3 pl3Var2 = this.A0;
            if (o3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            pl3Var2.setVisibility(i);
            if (z && (am3Var = this.f0[0]) != null) {
                am3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void P3() {
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).w()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(ll7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.r(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (xi7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(lu2.k("destroyAfterSelect", true)));
        }
    }

    public final void P4() {
        boolean z;
        float f = 0.0f;
        if (this.O != 0.0f && !(z = this.L)) {
            if (z) {
                f = -q3();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
            animatorSet.setInterpolator(t63.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Q2() {
        int i;
        int i2;
        float f = this.n.e;
        float U1 = bm.U1(0.2f, 1.0f, f);
        lk3 lk3Var = this.E1;
        int i3 = 8;
        if (lk3Var != null) {
            lk3Var.setScaleX(U1);
            this.E1.setScaleY(U1);
            this.E1.setAlpha(f);
            lk3 lk3Var2 = this.E1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            lk3Var2.setVisibility(i2);
        }
        yb2 yb2Var = this.A1;
        if (yb2Var != null) {
            yb2Var.setAlpha(f);
            yb2 yb2Var2 = this.A1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            yb2Var2.setVisibility(i);
            this.A1.getFadeView().setAlpha(f);
            View fadeView = this.A1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Q3() {
        xi7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    public final void Q4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.Q4(int):void");
    }

    public final void R2() {
        if (this.actionBar == null) {
            return;
        }
        it4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e)));
    }

    public final void R3(de[] deVarArr) {
        gr2.e(deVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        int i;
        int i2;
        tk3 tk3Var = this.H3;
        if (tk3Var != null && tk3Var.c()) {
            return;
        }
        if (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.L && !z2 && !this.F0.g()) {
            i2 = -bm.M(81.0f);
        } else {
            i2 = 0;
        }
        am3[] am3VarArr = this.f0;
        if (z) {
            z17 z17Var = am3VarArr[0].r;
            z17Var.b = 1;
            z17Var.n(i, i2, false, false);
            P4();
            return;
        }
        am3VarArr[0].c.g1(i, i2);
        P4();
    }

    public final void S2() {
        float f;
        if (this.j0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        it4.d(this.h0, kwb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void S3(de deVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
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
            mf4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            gu guVar = new gu(this, j, (byte) 14);
            Pattern pattern = dk.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = njc.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    lxb.X(textView, nwb.j5, null);
                    textView.setTextSize(1, 16.0f);
                    if (kh6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    zc0 zc0Var = new zc0((iwb) null);
                    zc0Var.s(bm.M(12.0f));
                    lf0 lf0Var = new lf0(parentActivity);
                    lf0Var.setRoundRadius(bm.M(20.0f));
                    if (kh6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(lf0Var, k1f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    bh4.w(textView2, nwb.E8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (kh6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(kh6.M0(2131748983, null));
                    boolean z = kh6.a0;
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
                    frameLayout.addView(textView2, k1f.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (kh6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, k1f.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (bkc.B(user)) {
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
                    textView.setText(bm.V2(str));
                    alertDialog$Builder.j(kh6.M0(2131749003, null), new m0(guVar, (byte) 10));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        dk.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(dv7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        p4a p4aVar = this.Z;
        if (p4aVar != null) {
            p4aVar.b(true);
        }
        ol3 ol3Var = this.Y;
        if (ol3Var != null) {
            ol3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        float f;
        if (bna.r.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        it4.d(this.g0, kwb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void T3(float f, ValueAnimator valueAnimator) {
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

    public final void T4(float f) {
        am3[] am3VarArr;
        this.d0 = f;
        for (am3 am3Var : this.f0) {
            xl3 xl3Var = am3Var.a;
            for (int i = 0; i < xl3Var.getChildCount(); i++) {
                View childAt = xl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= am3Var.d.f + 1) {
                    childAt.setAlpha(f);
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
        it4.d(this.k0, kwb.C(f, this.f.e, 1.0f - s3(), 1.0f - this.c.e));
        qk3 qk3Var = this.F0;
        if (qk3Var != null) {
            qk3Var.invalidate();
        }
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
                this.T1 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
            } else {
                this.T1 = null;
            }
            this.U1 = z;
            am3 am3Var = this.f0[0];
            am3Var.d.H = z;
            if (!z && z2) {
                boolean e0 = am3Var.a.e0();
                am3[] am3VarArr = this.f0;
                if (e0) {
                    am3VarArr[0].a.post(new bj3(this, (byte) 0));
                } else {
                    am3VarArr[0].d.f();
                }
            }
        }
    }

    public final void V2() {
        it4.d(this.m0, kwb.C(this.b.e, 1.0f - s3(), 1.0f - this.c.e, this.d.e));
    }

    public final void V3(int i, wz5 wz5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            wz5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            vl3 vl3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence2 = this.H2;
            jk3 jk3Var = this.D1;
            if (jk3Var != null) {
                charSequence = jk3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            bm3 bm3Var = new bm3(this.arguments);
            bm3Var.E2 = vl3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    bm3Var.F2 = null;
                } else {
                    bm3Var.F2 = arrayList;
                    bm3Var.G2 = null;
                    bm3Var.O2 = false;
                    if (bm3Var.D1 != null) {
                        bm3Var.C2(charSequence);
                    } else {
                        bm3Var.b4 = charSequence;
                    }
                }
            } else if (str != null) {
                bm3Var.Y4(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    bm3Var.H2 = null;
                } else {
                    bm3Var.H2 = charSequence2;
                    bm3Var.G2 = null;
                    bm3Var.F2 = null;
                    if (bm3Var.D1 != null) {
                        bm3Var.C2(charSequence);
                    } else {
                        bm3Var.b4 = charSequence;
                    }
                }
            }
            launchActivity.u0(bm3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        am3 am3Var;
        if (bna.o() > 1 && be6.e(32768)) {
            am3[] am3VarArr = this.f0;
            if (z) {
                if (am3VarArr != null && (am3Var = am3VarArr[0]) != null) {
                    am3Var.setLayerType(2, null);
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
            if (am3VarArr != null) {
                int i = 0;
                while (true) {
                    am3[] am3VarArr2 = this.f0;
                    if (i >= am3VarArr2.length) {
                        break;
                    }
                    am3 am3Var2 = am3VarArr2[i];
                    if (am3Var2 != null) {
                        am3Var2.setLayerType(0, null);
                        am3Var2.setClipChildren(true);
                        am3Var2.setClipToPadding(true);
                        am3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            qk3 qk3Var = this.F0;
            if (qk3Var != null) {
                qk3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void W2() {
        boolean z;
        wb wbVar;
        if (!this.l2 && ((wbVar = this.L0) == null || wbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        cv4 cv4Var = this.K3;
        if (cv4Var != null) {
            ((cp6) cv4Var.a).F.a(z, true);
        }
    }

    public final void W3() {
        xi7.s1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        am3[] am3VarArr = this.f0;
        int i = 0;
        if (am3VarArr != null) {
            int paddingTop = am3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                am3[] am3VarArr2 = this.f0;
                if (i2 >= am3VarArr2.length) {
                    break;
                }
                am3VarArr2[i2].a.setTopGlowOffset(paddingTop);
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
                this.G3.setAlpha(r2f.a(currentActionBarHeight, 0.0f, 1.0f));
                yn ynVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                ynVar2.setVisibility(i);
            }
            Z2();
            this.fragmentView.invalidate();
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        tk3 tk3Var;
        wb wbVar;
        pl3 pl3Var;
        boolean z2;
        boolean z3;
        if (!this.s3 && (((tk3Var = this.H3) == null || !tk3Var.c()) && (((wbVar = this.L0) == null || wbVar.getVisibility() != 0) && ((pl3Var = this.A0) == null || !pl3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                pl3 pl3Var2 = this.A0;
                if (pl3Var2 != null && pl3Var2.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                pl3 pl3Var3 = this.A0;
                if (pl3Var3 != null && pl3Var3.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                bna.m(this.currentAccount);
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
        R2();
        it4.d(this.l0, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e));
        S2();
        V2();
        T2();
        U2();
    }

    public final void X3() {
        if (this.h4.g()) {
            xi7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        if (bna.o() != 0) {
            be6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        int i;
        if (s3() > 0.5f) {
            i = 2131745370;
        } else {
            i = 2131745477;
        }
        String M0 = kh6.M0(i, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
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
            xi7 messagesController = getMessagesController();
            messagesController.l0 = false;
            messagesController.getNotificationCenter().k(dv7.r, Boolean.TRUE);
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
        K4(arrayList, i, false, false, null);
    }

    public final void Y4(CharSequence charSequence, String str) {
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

    public final void Z2() {
        float f;
        int i;
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - r2f.a(((-this.O) - q3()) / bm.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.w3, this.h.e);
        float f2 = this.b.e;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - s3()) * a);
        this.Y.setAlpha(max2);
        ol3 ol3Var = this.Y;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        ol3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void Z3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        z3(false);
        if (i == 103 && we2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || we2.t0(chat2)) {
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
                    bm3.this.J4(i, j, chat2, z, z2);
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
            U4(false, true);
        }
    }

    public final void Z4(float f) {
        if (bna.o() <= 0) {
            boolean z = o21.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (bna.o() > 1 && be6.e(32768)) {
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
                qk3 qk3Var = this.F0;
                if (qk3Var != null) {
                    qk3Var.setTranslationX(f2);
                }
                ol3 ol3Var = this.Y;
                if (ol3Var != null) {
                    ol3Var.setTranslationX(f2);
                }
                tk3 tk3Var = this.H3;
                if (tk3Var != null && tk3Var.getFragmentView() != null && !this.E) {
                    this.H3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.d4;
            float f4 = (-bm.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            qk3 qk3Var2 = this.F0;
            if (qk3Var2 != null) {
                qk3Var2.setScaleX(f5);
                this.F0.setScaleY(f5);
                this.F0.setTranslationX(f4);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            ol3 ol3Var2 = this.Y;
            if (ol3Var2 != null) {
                ol3Var2.setTranslationX(f4);
                this.Y.setScaleX(f5);
                this.Y.setScaleY(f5);
            }
            tk3 tk3Var2 = this.H3;
            if (tk3Var2 != null && tk3Var2.getFragmentView() != null) {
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
            c4a c4aVar = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            c4aVar.setVisibility(i2);
        }
        lrc lrcVar = this.b0;
        nn0 nn0Var = this.s;
        if (lrcVar != null) {
            float f3 = 1.0f - nn0Var.e;
            lrcVar.setAlpha(f3);
            lrc lrcVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            lrcVar2.setVisibility(i);
        }
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            float f4 = nn0Var.e;
            dl4Var.setAlpha(f4);
            dl4 dl4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            dl4Var2.setVisibility(i3);
        }
    }

    public final void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", njc.h(this.currentAccount).e());
        presentFragment(new kw1(bundle));
    }

    public final void a5(am3 am3Var, float f) {
        int i;
        if (this.U != f) {
            this.U = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            am3Var.a.setViewsOffset(f);
            xl3 xl3Var = am3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            xl3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > bm.M(90.0f) && !this.V) {
                qk3 qk3Var = this.F0;
                ValueAnimator valueAnimator = qk3Var.I0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    qk3Var.i(qk3Var.q0, true);
                    this.V = true;
                    getOrCreateStoryViewer().t(new lj3(this, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.Xk));
        hashSet.add(Integer.valueOf(nwb.Wk));
        hashSet.add(Integer.valueOf(nwb.bl));
        hashSet.add(Integer.valueOf(nwb.al));
        hashSet.add(Integer.valueOf(nwb.Zk));
        hashSet.add(Integer.valueOf(nwb.Yk));
        hashSet.add(Integer.valueOf(nwb.Ri));
        hashSet.add(Integer.valueOf(nwb.g8));
        hashSet.add(Integer.valueOf(nwb.Ne));
        hashSet.add(Integer.valueOf(nwb.Hj));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.Me));
        hashSet.add(Integer.valueOf(nwb.Le));
        hashSet.add(Integer.valueOf(nwb.Ke));
        hashSet.add(Integer.valueOf(nwb.Je));
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.T8));
        hashSet.add(Integer.valueOf(nwb.f9));
        hashSet.add(Integer.valueOf(nwb.W8));
        hashSet.add(Integer.valueOf(nwb.V8));
        hashSet.add(Integer.valueOf(nwb.U8));
        hashSet.add(Integer.valueOf(nwb.S9));
        hashSet.add(Integer.valueOf(nwb.R9));
        hashSet.add(Integer.valueOf(nwb.g9));
        hashSet.add(Integer.valueOf(nwb.m9));
        hashSet.add(Integer.valueOf(nwb.Xl));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.e9));
        hashSet.add(Integer.valueOf(nwb.d9));
        hashSet.add(Integer.valueOf(nwb.c9));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.M7));
        hashSet.add(Integer.valueOf(nwb.N7));
        hashSet.add(Integer.valueOf(nwb.h9));
        hashSet.add(Integer.valueOf(nwb.n9));
        hashSet.add(Integer.valueOf(nwb.l9));
        hashSet.add(Integer.valueOf(nwb.Y8));
        hashSet.add(Integer.valueOf(nwb.o9));
        hashSet.add(Integer.valueOf(nwb.j9));
        hashSet.add(Integer.valueOf(nwb.k9));
        hashSet.add(Integer.valueOf(nwb.L7));
        hashSet.add(Integer.valueOf(nwb.b8));
        hashSet.add(Integer.valueOf(nwb.a8));
        hashSet.add(Integer.valueOf(nwb.Z7));
        hashSet.add(Integer.valueOf(nwb.Y7));
        hashSet.add(Integer.valueOf(nwb.X7));
        hashSet.add(Integer.valueOf(nwb.W7));
        hashSet.add(Integer.valueOf(nwb.V7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.K7));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.p6));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.k7));
        hashSet.add(Integer.valueOf(nwb.ok));
        hashSet.add(Integer.valueOf(nwb.Z5));
        hashSet.add(Integer.valueOf(nwb.B9));
        hashSet.add(Integer.valueOf(nwb.z9));
        hashSet.add(Integer.valueOf(nwb.A9));
        hashSet.add(Integer.valueOf(nwb.y9));
        hashSet.add(Integer.valueOf(nwb.x9));
        hashSet.add(Integer.valueOf(nwb.w9));
        hashSet.add(Integer.valueOf(nwb.v9));
        hashSet.add(Integer.valueOf(nwb.u9));
        hashSet.add(Integer.valueOf(nwb.t9));
        hashSet.add(Integer.valueOf(nwb.s9));
        hashSet.add(Integer.valueOf(nwb.r9));
        hashSet.add(Integer.valueOf(nwb.q9));
        hashSet.add(Integer.valueOf(nwb.p9));
        hashSet.add(Integer.valueOf(nwb.i9));
        hashSet.add(Integer.valueOf(nwb.Z8));
        hashSet.add(Integer.valueOf(nwb.X8));
        hashSet.add(Integer.valueOf(nwb.b9));
        hashSet.add(Integer.valueOf(nwb.a9));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.U9));
        hashSet.add(Integer.valueOf(nwb.T9));
        hashSet.add(Integer.valueOf(nwb.wi));
        hashSet.add(Integer.valueOf(nwb.I5));
        hashSet.add(Integer.valueOf(nwb.E8));
        hashSet.add(Integer.valueOf(nwb.G8));
    }

    public final void b3(boolean z) {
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
            em3 em3Var = this.L1;
            if (em3Var != null) {
                i2 = (int) em3Var.c(bm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            il3 il3Var = this.D0;
            SparseArray sparseArray = il3Var.h;
            il3Var.W0 = i7;
            il3Var.X0 = i3;
            t3a t3aVar = il3Var.b0;
            if (z) {
                t3aVar.x1(0, i7, 0, i3);
            } else {
                t3aVar.setPadding(0, i7, 0, i3);
            }
            il3Var.P0.j(il3Var.W0, il3Var.X0, z);
            x4a x4aVar = il3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) x4aVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = il3Var.W0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != il3Var.X0) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = il3Var.X0;
                x4aVar.requestLayout();
            }
            k5a.Q(il3Var.i0, il3Var.l0, il3Var.W0, il3Var.X0, z);
            k5a.Q(il3Var.n0, il3Var.q0, il3Var.W0, il3Var.X0, z);
            k5a.Q(il3Var.u0, il3Var.x0, il3Var.W0, il3Var.X0, z);
            nr8 nr8Var = il3Var.s0;
            int i10 = il3Var.W0;
            int i11 = il3Var.X0;
            nr8Var.setClipToPadding(false);
            gic gicVar = nr8Var.c;
            nr8Var.K = z;
            nr8Var.setPadding(0, i10, 0, i11);
            if (z) {
                gicVar.x1(0, i10, 0, i11);
            } else {
                gicVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) gicVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            nr8Var.K = false;
            y3a y3aVar = il3Var.J0;
            if (y3aVar != null) {
                y3aVar.b(il3Var.W0, il3Var.X0, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof kk4) {
                    ((kk4) view).j(il3Var.W0, il3Var.X0, z);
                }
            }
            for (int i13 = 0; i13 < il3Var.getChildCount(); i13++) {
                if (il3Var.getChildAt(i13) instanceof kk4) {
                    ((kk4) il3Var.getChildAt(i13)).j(il3Var.W0, il3Var.X0, z);
                }
            }
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        dy6 d0 = dy6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new sd7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        ws wsVar = new ws(getParentActivity(), this.currentAccount, getResourceProvider(), new gg3(this, r1, (byte) 2), new ed3(r1, (byte) 4));
        vy0 i = js8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = wsVar;
        i.S0 = (byte) 49;
        i.show();
        vy0[] vy0VarArr = {i};
        i.I(nwb.h5);
    }

    public final void c3() {
        if (this.L1 != null) {
            float U1 = bm.U1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(U1);
            this.L1.setScaleY(U1);
            this.L1.setVisibility(0);
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = xi7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new no0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean c5(defpackage.yh3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.c5(yh3):boolean");
    }

    @Override
    public final boolean canBeginSlide() {
        pl3 pl3Var;
        if (!this.H3.c()) {
            if (this.T0 == 3 && (pl3Var = this.A0) != null && pl3Var.getVisibility() == 0 && this.A0.L > 0) {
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
            il3 il3Var = this.D0;
            if (il3Var != null) {
                il3Var.S();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final a createActionBar(Context context) {
        f30 f30Var = new f30(this, context, this.resourceProvider, (byte) 1);
        f30Var.setAllowOverlayTitle(true);
        f30Var.H0 = true;
        if (f30Var.G0 == null) {
            b6 b6Var = new b6(f30Var.getContext(), (byte) 0);
            f30Var.G0 = b6Var;
            f30Var.addView(b6Var);
        }
        lxb.l(f30Var, 3, nwb.t8, getResourceProvider());
        lxb.a(f30Var, nwb.z8, getResourceProvider(), true);
        lxb.l(f30Var, 1, nwb.v8, getResourceProvider());
        lxb.b(f30Var, nwb.y8, getResourceProvider(), true);
        if (f30Var.A1 == null) {
            c6 c6Var = new c6(f30Var, f30Var.getContext(), f30Var.K0, f30Var.P0);
            f30Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            f30Var.addView(f30Var.A1);
        }
        f30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(bm.M(4.0f));
        f30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-bm.M(3.0f));
        if (!this.inPreviewMode && (!bm.R1() || this.Y2 == 0 || F3())) {
            return f30Var;
        }
        f30Var.setOccupyStatusBar(false);
        return f30Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.createView(android.content.Context):android.view.View");
    }

    public boolean d3() {
        if (this.T0 == 10) {
            return true;
        }
        return false;
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            l6d.a(getParentActivity(), new rd(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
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
        this.V3.addListener(new zk3(this, z, (byte) 1));
        this.V3.start();
    }

    @Override
    public final void didReceivedNotification(int r25, int r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.didReceivedNotification(int, int, java.lang.Object[]):void");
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

    public final void e3() {
        if (bm.R1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                il3 il3Var = this.D0;
                if (il3Var != null) {
                    il3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
                return;
            }
            return;
        }
        this.X1 = true;
    }

    public final void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        fy0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (!this.B0 && getMessagesController().N0 && getMessagesController().p3 && this.A0 != null && getMessagesController().T0().isEmpty() && !this.isPaused && getUserConfig().Q && !this.inPreviewMode) {
            SharedPreferences e1 = xi7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                bm.g3(new bj3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void f3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.o0) {
            aVar.r(true);
            this.s3 = false;
            s5(true, true);
        }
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
        Z2();
        R2();
    }

    public final void f5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.f5():void");
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        wz5 wz5Var = this.M0;
        if (wz5Var != null) {
            wz5Var.v();
        }
    }

    public final void g3(String str) {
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
            lxb.s(this.i1, nwb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = nwb.z8;
            lxb.R(imageView2, nwb.f0(getThemedColor(i), 1, -1), null, lxb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new gj3(this, (byte) 5));
            u.addView(this.i1, k1f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(bm.o());
        this.j1.setTextColor(getThemedColor(nwb.y8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        u.addView(numberTextView2, k1f.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new m12((byte) 5));
        this.m1 = u.g(100, 2131232303, bm.M(48.0f));
        this.n1 = u.g(104, 2131232266, bm.M(48.0f));
        this.o1 = u.g(107, 2131232061, bm.M(48.0f));
        this.l1 = u.h(102, 2131232118, bm.M(48.0f), kh6.M0(2131751556, null));
        t7 h = u.h(0, 2131231250, bm.M(48.0f), kh6.M0(2131754834, null));
        u.addView(new View(getParentActivity()), k1f.o(5, -1));
        this.s1 = h.e(105, 2131232061, kh6.M0(2131754157, null));
        this.p1 = h.e(108, 2131232303, kh6.M0(2131751411, null));
        this.q1 = h.e(109, 2131232056, kh6.M0(2131750770, null));
        this.r1 = h.e(110, 2131232339, kh6.M0(2131750668, null));
        this.u1 = h.e(101, 2131232225, kh6.M0(2131748416, null));
        this.t1 = h.e(103, 2131232102, kh6.M0(2131752047, null));
        this.v1 = h.e(106, 2131232077, kh6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new kj3(this, (byte) 1));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        p5(false);
    }

    public final void g4() {
        presentFragment(new PrivacySettingsActivity());
        bm.i3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = kh6.M0(2131749057, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.V2(kh6.M0(2131749058, null));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    alertDialog$Builder.j(kh6.M0(2131749288, null), new hj3(this, (byte) 5));
                    showDialog(deVar, new dj3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final eq5 getBackButtonState() {
        if (!F3() && !this.H3.f) {
            return eq5.b;
        }
        return eq5.a;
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
        ofFloat2.addUpdateListener(new ej3(this, (byte) 1));
        this.g4.setInterpolator(t63.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        int i;
        il3 il3Var = this.D0;
        if ((il3Var != null && il3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.p2 != null) {
            i = 2;
        } else if (!this.n2) {
            i = 1;
        } else {
            i = 0;
        }
        il3 il3Var2 = new il3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new xu9(this, (byte) 26));
        this.D0 = il3Var2;
        this.glassEngine.c(il3Var2);
        ((ul3) this.fragmentView).addView(this.D0, this.C0);
        il3 il3Var3 = this.D0;
        il3Var3.e0.V = new kl3(this);
        il3Var3.l0.setOnItemClickListener(new hj3(this, (byte) 0));
        this.D0.q0.setOnItemClickListener(new hj3(this, (byte) 1));
        this.D0.x0.setOnItemClickListener(new ij3(this, (byte) 0));
        this.D0.q0.setOnItemLongClickListener(new hj3(this, (byte) 2));
        this.D0.b0.setOnItemClickListener(new hj3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new dk3(this));
        this.D0.setFilteredSearchViewDelegate(new hj3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.w4);
    }

    public final void h4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void h5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.h5(long, android.view.View):void");
    }

    public final void i3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new dl3(this, parentActivity);
                FrameLayout.LayoutParams d = k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((ul3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        String str;
        e41 K;
        int i = -this.N3;
        this.N3 = i;
        bm.D3(i, view, null);
        gy0.APP_ERROR.a();
        if (j >= 0) {
            str = bkc.r(xi7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().N3()) {
            K = m41.b0(this).Q(2131624214, 36, bm.V2(kh6.a0(null, null, 2131743348, str)));
        } else {
            K = m41.b0(this).K(2131624214, bm.V2(kh6.a0(null, null, 2131743348, str)), kh6.M0(2131743347, null), new lj3(this, (byte) 3));
        }
        K.j();
    }

    @Override
    public final boolean isLightStatusBar() {
        tk3 tk3Var;
        if (!this.l2 && (tk3Var = this.H3) != null && tk3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (vo2.h(getThemedColor(nwb.d6)) > 0.699999988079071d) {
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

    public final void j3(final long j, final long j2, boolean z, final f8c f8cVar) {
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
                        if (gi3.B(j)) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (X1 != null) {
                                M0 = kh6.M0(2131745260, null);
                                b0 = kh6.b0(this.h2, bkc.r(X1));
                                M02 = kh6.M0(2131745304, null);
                            } else {
                                return;
                            }
                        } else if (gi3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = kh6.M0(2131745260, null);
                                b0 = kh6.b0(this.i2, kh6.M0(2131745565, null));
                                M02 = kh6.M0(2131745304, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.h2 != null) {
                                    M0 = kh6.M0(2131745260, null);
                                    b0 = kh6.b0(this.h2, bkc.r(X12));
                                    M02 = kh6.M0(2131745304, null);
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
                                    M0 = kh6.M0(2131754359, null);
                                    b0 = kh6.b0(this.j2, str);
                                    M02 = kh6.M0(2131754479, null);
                                } else {
                                    M0 = kh6.M0(2131745260, null);
                                    b0 = kh6.b0(this.i2, str);
                                    M02 = kh6.M0(2131745304, null);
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
                            public final void m(de deVar2, int i2) {
                                bm3.this.j3(j, j2, false, f8cVar);
                            }
                        });
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        if (showDialog(deVar) == null) {
                            deVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable tg2Var = new tg2(this, j, new v40(this, j, j2, f8cVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        m5(getMessagesController().M0(Long.valueOf(-j)), tg2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = kh6.a0(null, null, 2131754059, bkc.k(X13, true), bkc.k(X14, true));
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = a0;
                    deVar2.U = TextUtils.concat(bm.V2(kh6.a0(null, null, 2131754060, bkc.k(X13, true), bkc.k(X14, true))));
                    alertDialog$Builder2.j(kh6.a0("Send", null, 2131745304, new Object[0]), new nv2(tg2Var, (byte) 23));
                    alertDialog$Builder2.g(kh6.a0("Cancel", null, 2131752563, new Object[0]), new zma((byte) 0));
                    showDialog(deVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ll7.a(j, j2));
                    if (this.E2.r(this, arrayList, null, false, this.L2, this.M2, this.N2, f8cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (gi3.D(j)) {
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
                if (we2.N(M04) && we2.w(1, M04)) {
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
            de deVar3 = new de(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new yj3(this, deVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                deVar3.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void j4() {
        xi7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 != null && this.O3 != z) {
            this.O3 = z;
            int i = 0;
            while (true) {
                am3[] am3VarArr = this.f0;
                if (i < am3VarArr.length) {
                    if (z) {
                        am3VarArr[i].a.setScrollbarFadingEnabled(false);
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

    public final void k3(Canvas canvas, int i) {
        jq5 jq5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (jq5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) jq5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void k4() {
        xi7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        q5();
    }

    public final void k5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.k5(boolean, boolean, boolean, boolean):void");
    }

    public final void l3(long j, boolean z) {
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                am3[] am3VarArr = this.f0;
                if (i < am3VarArr.length) {
                    int childCount = am3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.f0[i].a.getChildAt(i2);
                            if (childAt instanceof yh3) {
                                yh3 yh3Var = (yh3) childAt;
                                if (yh3Var.getDialogId() == j) {
                                    yh3Var.c0(z, true);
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

    public final void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        xi7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !bna.w) {
            if (!this.L || this.F0.g()) {
                c9a[] c9aVarArr = new c9a[1];
                TLRPC.User f = njc.h(njc.t0).f();
                qua titleTextView = this.actionBar.getTitleTextView();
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
                uk3 uk3Var = new uk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), c9aVarArr);
                if (f != null && gi3.g(f.emoji_status) > 0) {
                    uk3Var.setExpireDateHint(gi3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    uk3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof qm) {
                        l = Long.valueOf(((qm) drawable2).h());
                    } else {
                        l = null;
                    }
                    uk3Var.setSelected(l);
                }
                uk3Var.setSaveState(1);
                uk3Var.y(this.F3, titleTextView);
                vk3 vk3Var = new vk3(this, uk3Var);
                this.N0 = vk3Var;
                c9aVarArr[0] = vk3Var;
                vk3Var.showAsDropDown(this.actionBar, bm.M(16.0f), i2, 48);
                c9aVarArr[0].a();
            }
        }
    }

    public final void m4() {
        xi7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        q5();
    }

    public final void m5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.m5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final java.util.ArrayList n3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.n3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void n4(wk0 wk0Var) {
        ArrayList arrayList = wk0Var.c;
        if (arrayList.size() == 1) {
            a35 a35Var = new a35(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            a35Var.V0(true);
            showDialog(a35Var);
            return;
        }
        d25.a1(false, wk0Var);
    }

    public final void n5(boolean z) {
        am3[] am3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            am3VarArr = this.f0;
            if (i2 >= am3VarArr.length) {
                break;
            }
            am3VarArr[i2].a.G0();
            i2++;
        }
        if (z && am3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = am3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().T0().size()) {
            di7 di7Var = (di7) getMessagesController().T0().get(this.f0[c].h);
            boolean d = di7Var.d();
            am3[] am3VarArr2 = this.f0;
            if (d) {
                am3 am3Var = am3VarArr2[c];
                am3Var.s = this.T0;
                xl3 xl3Var = am3Var.a;
                int i4 = xl3.D3;
                xl3Var.K1();
            } else {
                if (am3VarArr2[c ^ 1].s == 7) {
                    am3VarArr2[c].s = 8;
                } else {
                    am3VarArr2[c].s = 7;
                }
                am3VarArr2[c].a.setScrollEnabled(true);
                xi7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                di7[] di7VarArr = messagesController.N;
                di7 di7Var2 = di7VarArr[c2];
                if (di7Var2 != di7Var) {
                    di7VarArr[c2] = di7Var;
                    int i5 = c2 ^ 1;
                    if (di7VarArr[i5] == di7Var) {
                        di7VarArr[i5] = null;
                    }
                    if (di7VarArr[c2] == null) {
                        if (di7Var2 != null) {
                            di7Var2.k.clear();
                            di7Var2.l.clear();
                        }
                    } else {
                        messagesController.i5(null);
                    }
                }
            }
            am3[] am3VarArr3 = this.f0;
            if (am3VarArr3.length > 1) {
                am3VarArr3[1].F = di7Var.p;
            }
            am3 am3Var2 = am3VarArr3[c];
            gk3 gk3Var = am3Var2.d;
            gk3Var.h = am3Var2.s;
            gk3Var.f();
            am3 am3Var3 = this.f0[c];
            ck3 ck3Var = am3Var3.c;
            if (am3Var3.s == 0 && x3() && this.f0[c].w == 2) {
                i = 1;
            }
            ck3Var.g1(i, (int) this.O);
            L2(this.f0[c]);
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

    public final void o4() {
        yk0 a = yk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        wk0 wk0Var = a.c;
        if (wk0Var != null && !set.contains(wk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = xi7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            dv7.f(i).k(dv7.l5, new Object[0]);
        }
        xi7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        e41 G = m41.b0(this).G(2131624034, 4, kh6.M0(2131753316, null));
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
        c4a c4aVar = this.a0;
        if (c4aVar != null && c4aVar.getVisibility() != 8) {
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
            f3 = (f * f12) + bh4.A(1.0f, f12, f2, f11);
            f4 = this.z3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.z3;
        }
        float f13 = f3 + f4 + this.U;
        ol3 ol3Var = this.Y;
        if (ol3Var != null && ol3Var.getVisibility() == 0) {
            f5 = this.Y.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = bm.M(4.0f) * f5;
        pl3 pl3Var = this.A0;
        if (pl3Var != null) {
            pl3Var.setTranslationY(f13 - M);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + bm.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        em3 em3Var = this.L1;
        if (em3Var != null) {
            float f14 = f6 - M;
            int i2 = -bm.M(3.0f);
            if (this.b0 == null) {
                i = bm.M(44.0f);
            } else {
                i = 0;
            }
            em3Var.setTranslationY(bm.U1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        dm3 dm3Var = this.M1;
        if (dm3Var != null) {
            dm3Var.setTranslationY(f13 - M);
            float X1 = bm.X1(Math.min(f9, f7), bm.M(7.0f), bm.M(50.0f));
            dm3 dm3Var2 = this.M1;
            float min = Math.min(bm.M(40.0f), (f10 + f8) - X1);
            Matrix matrix = dm3Var2.b;
            if (dm3Var2.e != X1 || dm3Var2.f != min) {
                dm3Var2.e = X1;
                dm3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, X1);
                LinearGradient linearGradient = dm3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                dm3Var2.invalidate();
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
                il3 il3Var = this.D0;
                if (il3Var != null) {
                    il3Var.S();
                    return false;
                }
            }
        } else {
            wz5 wz5Var = this.M0;
            if (wz5Var != null) {
                if (z) {
                    wz5Var.v();
                    this.M0 = null;
                    return false;
                }
            } else {
                pl3 pl3Var = this.A0;
                if (pl3Var != null && pl3Var.n) {
                    if (z) {
                        pl3Var.setIsEditing(false);
                        d5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.C()) {
                        if (z) {
                            il3 il3Var2 = this.D0;
                            if (il3Var2 != null && il3Var2.getVisibility() == 0) {
                                this.D0.R(false);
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
                        pl3 pl3Var2 = this.A0;
                        if (pl3Var2 != null && pl3Var2.getVisibility() == 0 && !this.j3) {
                            pl3 pl3Var3 = this.A0;
                            if (!pl3Var3.Q && !this.o3) {
                                ArrayList arrayList = pl3Var3.h;
                                if (!arrayList.isEmpty() && pl3Var3.M != ((nj4) arrayList.get(0)).a) {
                                    if (z) {
                                        pl3 pl3Var4 = this.A0;
                                        ArrayList arrayList2 = pl3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            pl3Var4.i((nj4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        jk3 jk3Var = this.D1;
                        if (jk3Var != null && jk3Var.T0()) {
                            if (z) {
                                this.D1.M0(true);
                            }
                        } else {
                            qk3 qk3Var = this.F0;
                            if (qk3Var.P == 0 && qk3Var.T.K0() != 0) {
                                qk3Var.h.C0(0);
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
        pl3 pl3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                il3 il3Var = this.D0;
                if (il3Var != null) {
                    il3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (pl3Var = this.A0) != null && pl3Var.getVisibility() == 0 && this.r.f) {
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
        W2();
        this.s0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        yl5 yl5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = xi7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = n3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                xi7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (yl5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            yl5Var.w();
        }
        bm.g3(new lj3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        wz5 wz5Var = this.M0;
        if (wz5Var != null) {
            wz5Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        de deVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (deVar = this.V1) != null && dialog == deVar && getParentActivity() != null) {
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
            this.W1 = xi7.f1().getBoolean("askAboutContacts", true);
            bna.t();
        }
        dv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new t7d(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.c(dv7.n4);
            if (!this.n2) {
                this.L3.c(dv7.N4);
                this.L3.c(dv7.F4);
                this.L3.b(dv7.S2);
                this.L3.b(dv7.f2);
            }
            t7d t7dVar = this.L3;
            t7dVar.b(dv7.r);
            t7dVar.b(dv7.P2);
            t7dVar.b(dv7.Q2);
            t7dVar.b(dv7.R2);
            t7dVar.b(2);
            t7dVar.b(dv7.a0);
            t7dVar.b(dv7.N);
            t7dVar.b(dv7.J2);
            t7dVar.b(dv7.j0);
            t7dVar.b(dv7.h0);
            t7dVar.b(dv7.I);
            t7dVar.b(dv7.J);
            t7dVar.b(dv7.L);
            t7dVar.b(dv7.R0);
            t7dVar.b(dv7.u0);
            t7dVar.b(dv7.v5);
            t7dVar.b(dv7.U0);
            t7dVar.b(dv7.V1);
            t7dVar.b(dv7.g5);
            t7dVar.b(dv7.L2);
            t7dVar.b(dv7.f0);
            t7dVar.b(dv7.u1);
            t7dVar.b(dv7.d5);
            t7dVar.b(dv7.e5);
            t7dVar.b(dv7.M);
            t7dVar.b(dv7.r5);
            t7dVar.b(dv7.k5);
            this.L3.c(dv7.p0);
        }
        t7d t7dVar2 = this.L3;
        t7dVar2.b(dv7.v);
        t7dVar2.b(dv7.X4);
        t7dVar2.b(dv7.f5);
        t7dVar2.b(dv7.V);
        t7dVar2.b(dv7.Q4);
        t7dVar2.b(dv7.y5);
        t7dVar2.b(dv7.A5);
        t7dVar2.b(dv7.c3);
        t7dVar2.b(dv7.g3);
        t7dVar2.b(dv7.l5);
        t7dVar2.b(dv7.B3);
        t7dVar2.b(dv7.D3);
        t7dVar2.b(dv7.X5);
        t7dVar2.b(dv7.Y5);
        t7dVar2.b(dv7.T3);
        t7dVar2.b(dv7.U3);
        if (this.T0 == 0) {
            this.L3.b(dv7.E5);
            this.L3.b(dv7.R1);
        }
        x4(getAccountInstance());
        reb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new udb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            mb3 mb3Var = this.X3;
            if (mb3Var.getParent() != null) {
                ((ViewGroup) mb3Var.getParent()).removeView(mb3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            reb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            k1a F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        yk0 a = yk0.a(this.currentAccount);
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
        this.P3.Q();
        super.onFragmentDestroy();
        t7d t7dVar = this.L3;
        if (t7dVar != null) {
            t7dVar.a();
            this.L3 = null;
        }
        jk3 jk3Var = this.D1;
        if (jk3Var != null) {
            jk3Var.f1();
        }
        vma vmaVar = this.I2;
        if (vmaVar != null) {
            vmaVar.j();
        }
        gg3 gg3Var = this.J2;
        if (gg3Var != null) {
            bm.r(gg3Var);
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
            jk3 jk3Var = this.D1;
            int i = 0;
            if (jk3Var != null && jk3Var.T0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    am3[] am3VarArr = this.f0;
                    if (i >= am3VarArr.length) {
                        break;
                    }
                    am3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(0.0f);
                    e41 e41Var = this.q3;
                    if (e41Var != null) {
                        e41Var.l();
                    }
                }
                il3 il3Var = this.D0;
                if (il3Var != null) {
                    il3Var.setTranslationY(this.J0);
                    return;
                }
                return;
            }
            while (true) {
                am3[] am3VarArr2 = this.f0;
                if (i >= am3VarArr2.length) {
                    break;
                }
                am3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(f);
                e41 e41Var2 = this.q3;
                if (e41Var2 != null) {
                    e41Var2.l();
                }
            }
            il3 il3Var2 = this.D0;
            if (il3Var2 != null) {
                il3Var2.setTranslationY(this.K0 + this.J0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        bm.r(this.Q3);
        this.P3.Q();
        e41 e41Var = this.T;
        if (e41Var != null) {
            e41Var.b();
            this.T = null;
        }
        tk3 tk3Var = this.H3;
        if (tk3Var != null) {
            tk3Var.r = true;
            al3 al3Var = tk3Var.a;
            if (al3Var != null) {
                al3Var.onPause();
            }
        }
        wz5 wz5Var = this.M0;
        if (wz5Var != null) {
            wz5Var.v();
        }
        jk3 jk3Var = this.D1;
        if (jk3Var != null) {
            jk3Var.h1();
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
            am3[] am3VarArr = this.f0;
            if (i < am3VarArr.length) {
                am3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ic0 ic0Var;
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
                                cx7.n(this.currentAccount).Y();
                                break;
                            } else {
                                mw7.y0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                vs5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                bm.f3(new lj3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = xi7.f1().edit();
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
            if (Build.VERSION.SDK_INT >= 30 && (ic0Var = FilesMigrationService.e) != null) {
                ic0Var.y0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        bm3 bm3Var;
        am3 am3Var;
        gk3 gk3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        d5a d5aVar;
        wb wbVar;
        super.onResume();
        w4();
        qk3 qk3Var = this.F0;
        char c = 0;
        if (qk3Var != null) {
            ArrayList arrayList = qk3Var.y;
            reb rebVar = qk3Var.s;
            rebVar.k(rebVar.g);
            rebVar.k(rebVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = rebVar.x(((wi3) arrayList.get(i)).c);
                if (x != null) {
                    rebVar.Z(x);
                }
            }
        }
        tk3 tk3Var = this.H3;
        if (tk3Var != null) {
            tk3Var.r = false;
            al3 al3Var = tk3Var.a;
            if (al3Var != null) {
                al3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (wbVar = this.L0) != null && wbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                am3[] am3VarArr = this.f0;
                if (i2 >= am3VarArr.length) {
                    break;
                }
                am3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    am3[] am3VarArr2 = this.f0;
                    if (i3 >= am3VarArr2.length) {
                        break;
                    }
                    am3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        jk3 jk3Var = this.D1;
        if (jk3Var != null) {
            jk3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        il3 il3Var = this.D0;
        if (il3Var != null && (d5aVar = il3Var.e0) != null) {
            d5aVar.f();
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
                bm3Var = this;
                cx2 cx2Var = new cx2(bm3Var, z4, z2, z3, parentActivity);
                if (bm3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                bm.g3(cx2Var, j);
            } else {
                bm3Var = this;
            }
        } else {
            bm3Var = this;
            if (!bm3Var.n2 && bm3Var.Y2 == 0 && bm3Var.a3 == 0 && vcf.b() && !vcf.a()) {
                if (bm3Var.getParentActivity() != null) {
                    if (!xi7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bm3Var.getParentActivity());
                        int i5 = nwb.L5;
                        alertDialog$Builder.l(2131624119, 72, bm3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, bm3Var.getResourceProvider());
                        String M0 = kh6.M0(2131746964, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        alertDialog$Builder.j(kh6.M0(2131746966, null), new hj3(bm3Var, (byte) 8));
                        alertDialog$Builder.g(kh6.M0(2131751730, null), new mc3((byte) 17));
                        bm3Var.showDialog(deVar);
                    }
                } else {
                    return;
                }
            } else if (bm3Var.Y2 == 0 && bm3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (bm3Var.getParentActivity() != null) {
                    if (!xi7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bm3Var.getParentActivity());
                        int i6 = nwb.L5;
                        alertDialog$Builder2.l(2131624119, 72, bm3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, bm3Var.getResourceProvider());
                        String M02 = kh6.M0(2131746980, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.U = M02;
                        alertDialog$Builder2.j(kh6.M0(2131746966, null), new hj3(bm3Var, (byte) 9));
                        alertDialog$Builder2.g(kh6.M0(2131751730, null), new mc3((byte) 18));
                        bm3Var.showDialog(deVar2);
                    }
                } else {
                    return;
                }
            }
        }
        bm3Var.e5();
        if (bm3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                am3[] am3VarArr3 = bm3Var.f0;
                if (i7 >= am3VarArr3.length) {
                    break;
                }
                am3 am3Var2 = am3VarArr3[i7];
                if (am3Var2.s == 0 && am3Var2.w == 2 && am3Var2.c.K0() == 0 && bm3Var.x3()) {
                    bm3Var.f0[i7].c.g1(1, (int) bm3Var.O);
                }
                am3[] am3VarArr4 = bm3Var.f0;
                if (i7 == 0) {
                    am3VarArr4[i7].d.getClass();
                } else {
                    am3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        bm3Var.g5();
        bm3Var.setBulletinDelegate(new ez(bm3Var, (byte) 9));
        if (bm3Var.s3) {
            bm.Y2(bm3Var.getParentActivity(), bm3Var.classGuid);
        }
        bm3Var.G5(0, false);
        bm3Var.w5(false, true);
        bm3Var.E5(false);
        bm3Var.M2();
        bm3Var.W2();
        if (bm3Var.A0 != null && (am3Var = bm3Var.f0[0]) != null && (gk3Var = am3Var.d) != null) {
            int i8 = gk3Var.h;
            if (i8 == 7 || i8 == 8) {
                di7[] di7VarArr = bm3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                di7 di7Var = di7VarArr[c];
                if (di7Var != null) {
                    bm3Var.A0.k(di7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (bna.o() <= 0) {
            boolean z2 = o21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(nwb.d6));
            G2();
            r5();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        bm3 bm3Var;
        tk3 tk3Var = this.H3;
        if (tk3Var != null && tk3Var.c()) {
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
        if (!z && (bm3Var = this.Z2) != null) {
            bm3Var.removeSelfFromStack();
        }
        W2();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        tk3 tk3Var = this.H3;
        if (tk3Var != null && tk3Var.c()) {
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
        W2();
    }

    public final int p3() {
        if (this.L) {
            return bm.M(48.0f) + bm.M(81.0f);
        }
        return bm.M(48.0f);
    }

    public final void p4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 I = m41.b0(this).I(2131624034, kh6.M0(2131746524, null), kh6.M0(2131746523, null));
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
                String M0 = kh6.M0(2131746520, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131746521, null);
                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                showDialog(deVar);
                return;
            }
            return;
        }
        lu2.u(null, 2131743467, m41.b0(this), 2131624012, 36);
    }

    public final void p5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.p5(boolean):void");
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
                am3[] am3VarArr = this.f0;
                if (i >= am3VarArr.length) {
                    break;
                }
                am3VarArr[i].d.getClass();
                i++;
            }
        }
        yl5 yl5Var = this.q0;
        if (yl5Var != null) {
            yl5Var.f(true);
        }
        yl5 yl5Var2 = this.r0;
        if (yl5Var2 != null) {
            yl5Var2.f(true);
        }
        e41.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return bm.M(81.0f);
        }
        return 0;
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
        getConnectionsManager().sendRequest(updatebirthday, new no0(this, Y1, tL_birthday2, (byte) 21), 1024);
        xi7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    public final void q5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.q5():void");
    }

    public final di7 r3(am3 am3Var) {
        char c;
        if (am3Var != null) {
            int i = am3Var.s;
            if (i == 7 || i == 8) {
                di7[] di7VarArr = getMessagesController().N;
                if (am3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return di7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void r4() {
        xi7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
        e41 K = m41.b0(this).K(2131623982, kh6.M0(2131753699, null), kh6.M0(2131745159, null), new bj3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        t3a t3aVar;
        xl3 xl3Var;
        boolean z;
        int i;
        try {
            jk3 jk3Var = this.D1;
            if (jk3Var != null && jk3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(nwb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(nwb.y8));
            }
            pl3 pl3Var = this.A0;
            int i2 = 0;
            if (pl3Var != null && (pl3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = nwb.vi;
                } else {
                    i = nwb.K8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(nwb.Q8), false);
                    this.actionBar.P(getThemedColor(nwb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(nwb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    am3[] am3VarArr = this.f0;
                    if (i2 >= am3VarArr.length) {
                        break;
                    }
                    am3 am3Var = am3VarArr[i2];
                    if (am3Var != null && (xl3Var = am3Var.a) != null) {
                        xl3Var.setGlowColor(getThemedColor(nwb.d6));
                    }
                    i2++;
                }
            }
            il3 il3Var = this.D0;
            if (il3Var != null && (t3aVar = il3Var.b0) != null) {
                t3aVar.setGlowColor(getThemedColor(nwb.d6));
            }
            lk3 lk3Var = this.E1;
            if (lk3Var != null) {
                lk3Var.setScrimViewBackgroundColor(getThemedColor(nwb.d6));
            }
            yl5 yl5Var = this.q0;
            if (yl5Var != null) {
                yl5Var.i(getThemedColor(nwb.uj));
            }
            yl5 yl5Var2 = this.r0;
            if (yl5Var2 != null) {
                yl5Var2.i(getThemedColor(nwb.uj));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final float s3() {
        tk3 tk3Var = this.H3;
        if (tk3Var != null && tk3Var.c()) {
            return this.H3.e;
        }
        return 0.0f;
    }

    public final void s4() {
        xi7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        q5();
        e41 G = m41.b0(this).G(2131624034, 4, kh6.M0(2131753316, null));
        G.j = 5000;
        G.j();
    }

    public final void s5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.s5(boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        qk3 qk3Var = this.F0;
        if (qk3Var != null) {
            if (this.H0 && !z) {
                qk3Var.setVisibility(0);
            } else {
                qk3Var.setVisibility(8);
            }
        }
        v5(true);
        q5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            X2();
            Z2();
            c3();
            P2();
            a3();
            ol3 ol3Var = this.Y;
            nn0 nn0Var = this.b;
            ol3Var.setBlurredBackgroundVisibility(nn0Var.e);
            float a = iue.a(nn0Var.e);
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
                float U1 = bm.U1(0.9f, 1.0f, a);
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
                t02 t02Var = this.x0;
                if (i5 > 0) {
                    i4 = 0;
                }
                t02Var.setVisibility(i4);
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
        return -bm.X1(this.b.e, bm.M(4.0f), bm.M(48.0f));
    }

    public final void t4() {
        xi7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        q5();
    }

    public final void t5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.t5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final reb u3() {
        return getMessagesController().O1();
    }

    public final void u4() {
        String str;
        xi7 s1 = xi7.s1(this.currentAccount);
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
        it4 it4Var = this.u0;
        if (it4Var != null) {
            it4Var.setTranslationY(f);
        }
        it4 it4Var2 = this.v0;
        if (it4Var2 != null) {
            it4Var2.setTranslationY(f - bm.M(52.0f));
            yl5 yl5Var = this.q0;
            if (yl5Var != null) {
                yl5Var.setTranslationY(f - bm.M(52.0f));
            }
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
            ul3 ul3Var = (ul3) this.fragmentView;
            ul3Var.removeView(undoViewArr[0]);
            ul3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void v4() {
        xi7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        it4 it4Var = this.u0;
        if (it4Var != null) {
            it4Var.e(z2, z);
        }
        it4 it4Var2 = this.v0;
        if (it4Var2 != null) {
            it4Var2.e(z2, z);
        }
    }

    @Override
    public final void w() {
        R4(true, true);
    }

    public final di7 w3() {
        am3[] am3VarArr = this.f0;
        if (am3VarArr != null && am3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (di7) T0.get(i);
            }
        }
        return null;
    }

    public final void w4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.w4():void");
    }

    public final void w5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.o0 != null) {
            t7 t7Var = this.n0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().H.size()) {
                        if (getFileLoader().U(((pa7) getDownloadController().H.get(i2)).T0())) {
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
                c8 c8Var = this.p0;
                if (z5) {
                    if (z4) {
                        i = 2131748343;
                    } else {
                        i = 2131748342;
                    }
                } else {
                    i = 2131748341;
                }
                c8Var.setSubtext(kh6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final boolean x3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            xi7 messagesController = getMessagesController();
            messagesController.getClass();
            if (bna.l1 && messagesController.T.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void x5() {
        int i;
        int i2;
        if (this.u3 && this.actionBar != null) {
            if (this.Y2 == 0 && this.a3 == 0) {
                i = nwb.v8;
            } else {
                i = nwb.O8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = nwb.y8;
            aVar.L(vo2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(vo2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = nwb.t8;
            } else {
                i2 = nwb.N8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(vo2.f(this.z1, themedColor2, getThemedColor(nwb.z8)), false);
        }
    }

    public final boolean y3() {
        ArrayList arrayList = this.F2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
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
        if ((!this.actionBar.C() || this.actionBar.E(null)) && H4(this.f0[0], dialog)) {
            z = true;
        } else {
            z = false;
        }
        int i2 = -1;
        if (z) {
            U4(true, true);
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
                    U4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            xi7 messagesController = getMessagesController();
            ml7 messagesStorage = messagesController.getMessagesStorage();
            zf7 zf7Var = new zf7(messagesController, j2);
            dr3 dr3Var = messagesStorage.a;
            tg2 tg2Var = new tg2(messagesStorage, j2, zf7Var, (byte) 5);
            j2 = j2;
            dr3Var.b(tg2Var);
        }
        getMessagesController().w3(j2, 0L);
        xi7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        vma vmaVar;
        int i;
        jk3 jk3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (jk3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            z5();
            if (arrayList.isEmpty()) {
                if (this.T0 == 3 && this.h2 == null) {
                    i = 2131750528;
                } else {
                    i = 2131745333;
                }
                String M0 = kh6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.R(M0, true, 350L, t63.h);
                }
                if (this.D1.getTag() != null) {
                    this.D1.N0(false, false, false);
                    this.D1.V();
                    this.D1.setTag(null);
                    this.fragmentView.requestLayout();
                }
            } else {
                if (this.D1.getTag() == null) {
                    if (!y3() && this.G2 == null) {
                        this.D1.setFieldText("");
                    }
                    this.D1.setTag(1);
                    if (!this.c4 && (vmaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = kh6.M0(2131745093, null);
                        vmaVar.j();
                        vmaVar.G = M02;
                        ((qua) vmaVar.a[0].f).l(M02, false);
                        jea jeaVar = new jea(vmaVar, (byte) 5);
                        vmaVar.H = jeaVar;
                        bm.g3(jeaVar, 1000L);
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
                        M1 = gi3.j(getMessagesController().P2(longValue));
                    }
                    j += M1;
                }
                this.E1.i(i2, j, true);
                this.D1.H2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(kh6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.R(kh6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, t63.h);
                }
            }
            this.W3 = arrayList.isEmpty();
        } else if (this.T0 == 10) {
            A3(arrayList.isEmpty());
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
            if (view instanceof yh3) {
                ((yh3) view).c0(false, true);
            } else if (view instanceof m39) {
                ((m39) view).w(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof yh3) {
            ((yh3) view).c0(true, true);
        } else if (view instanceof m39) {
            ((m39) view).w(true, true);
        }
        return true;
    }

    public final void z3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        oe0 oe0Var = this.g1;
        if (oe0Var != null) {
            oe0Var.c(true, 0.0f);
        }
        pl3 pl3Var = this.A0;
        if (pl3Var != null) {
            pl3Var.c(nwb.K8, nwb.I8, nwb.J8, nwb.L8, nwb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        W4(-p3());
        int i2 = 0;
        while (true) {
            am3[] am3VarArr = this.f0;
            if (i2 >= am3VarArr.length) {
                break;
            }
            am3 am3Var = am3VarArr[i2];
            if (am3Var != null) {
                am3Var.a.N0(true);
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
        ofFloat.addUpdateListener(new pj3(this, max, (byte) 1));
        this.x3.addListener(new cl3(this, max, (byte) 0));
        this.x3.setInterpolator(t63.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                di7 di7Var = (di7) arrayList.get(i3);
                zi4.z0(di7Var, di7Var.g, di7Var.b, di7Var.c, di7Var.n, di7Var.m, di7Var.h, di7Var.i, di7Var.j, false, false, true, true, false, this, null);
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
                am3[] am3VarArr2 = this.f0;
                if (i4 >= am3VarArr2.length) {
                    break;
                }
                am3VarArr2[i4].d.I = z2;
                i4++;
            }
        }
        int i5 = xi7.w5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        G5(196608 | i6, true);
    }

    public final boolean z4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.z4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void z5() {
        vma vmaVar = this.I2;
        if (vmaVar != null) {
            int i = this.currentAccount;
            vmaVar.h(i);
            vmaVar.d = njc.h(k5.a(i).a).e();
            ArrayList arrayList = vmaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            my3 my3Var = vmaVar.a[0];
            if (vmaVar.b == 1) {
                ((qua) my3Var.e).l(vmaVar.c(my3Var), false);
            }
        }
    }

    @Override
    public final void H() {
    }
}
