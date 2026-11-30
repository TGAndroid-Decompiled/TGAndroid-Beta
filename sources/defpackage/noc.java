package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.PowerManager;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.webrtc.EglBase;
import org.webrtc.RendererCommon;
public final class noc implements VoIPService.StateListener, hq7 {
    public static noc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public eq5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public hqc G;
    public boolean G0;
    public moc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public e41 L;
    public int M;
    public bpc M0;
    public qfc N;
    public arc N0;
    public lsb O;
    public arc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public jo0 R;
    public boolean R0;
    public f7 S;
    public TextView T;
    public fx0 U;
    public boolean U0;
    public d44 V;
    public float V0;
    public float W0;
    public float X0;
    public joc Y;
    public float Y0;
    public vnc Z;
    public float Z0;
    public final int a;
    public vnc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public zqb c0;
    public float c1;
    public final TLRPC.User d;
    public kqc d0;
    public int d1;
    public hrc e;
    public kqc e0;
    public int e1;
    public hrc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public hrc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public knc j0;
    public boolean j1;
    public kqc k1;
    public boolean l1;
    public boolean m0;
    public koc n;
    public boolean n0;
    public hoc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public ioc s;
    public boolean s0;
    public float t0;
    public goc u0;
    public int v0;
    public zqc w;
    public AccessibilityManager w0;
    public wqc x;
    public brc y;
    public boolean z0;
    public final jnc r = new jnc();
    public final de0[] W = new de0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final pn L0 = new pn((int[]) null);
    public final o3c Q0 = new o3c(this, (byte) 8);
    public final ync S0 = new ync(this, (byte) 12);
    public final ync T0 = new ync(this, (byte) 13);
    public float f1 = 1.0f;

    public noc(int i) {
        this.a = i;
        this.c = ef7.s1(i).X1(Long.valueOf(wec.h(i).e()));
        VoIPServiceState sharedState = VoIPService.getSharedState();
        if (sharedState == null) {
            return;
        }
        this.d = sharedState.getUser();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        sharedState.isOutgoing();
        this.q0 = -1;
        this.p0 = sharedState.getCallState();
        lq7.e().b(this, lq7.R4);
        lq7.f(i).b(this, lq7.P4);
        lq7.e().b(this, lq7.l4);
        lq7.e().b(this, lq7.D2);
        lq7.e().b(this, lq7.J5);
    }

    public static void h(int[] iArr, int i) {
        noc nocVar = m1;
        if (nocVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    nocVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    nocVar.i(new jwa((byte) 10));
                } else if (!nocVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    yoc.h(nocVar.b, new ync(nocVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    nocVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    nocVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int size;
        int size2;
        float f;
        noc nocVar = m1;
        if (nocVar != null && nocVar.u0.getParent() == null) {
            noc nocVar2 = m1;
            if (nocVar2 != null) {
                nocVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                goc gocVar = m1.u0;
                if (gocVar != null) {
                    gocVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (fpc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                noc nocVar3 = new noc(i);
                nocVar3.b = activity;
                m1 = nocVar3;
                goc gocVar2 = new goc(activity, !z, nocVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                gocVar2.setLockOnScreen(m1.J0);
                nocVar3.u0 = gocVar2;
                xnc xncVar = new xnc(nocVar3, (byte) 3);
                WeakHashMap weakHashMap = hlc.a;
                zkc.i(gocVar2, xncVar);
                ((WindowManager) activity.getSystemService("window")).addView(gocVar2, tqc.a());
                nocVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                nocVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                ioc iocVar = new ioc(nocVar3, activity);
                iocVar.setClipToPadding(false);
                iocVar.setClipChildren(false);
                iocVar.setBackgroundColor(-16777216);
                nocVar3.x();
                nocVar3.s = iocVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jnc jncVar = nocVar3.r;
                nocVar3.w = new zqc(activity, z2, jncVar);
                kqc kqcVar = new kqc(activity, false, true, false, false);
                nocVar3.d0 = kqcVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                kqcVar.d.setScalingType(scalingType);
                nocVar3.d0.d.setEnableHardwareScaler(true);
                nocVar3.d0.d.setRotateTextureWithScreen(true);
                nocVar3.d0.b0 = (byte) 1;
                iocVar.addView(nocVar3.w, rwe.c(-1.0f, -1));
                TLRPC.User user = nocVar3.d;
                wqc wqcVar = new wqc(activity, user, jncVar);
                nocVar3.x = wqcVar;
                iocVar.addView(wqcVar, rwe.c(-1.0f, -1));
                ?? view = new View(activity);
                if (oa6.e(512)) {
                    int i3 = xrb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new rra(0);
                    }
                }
                nocVar3.y = view;
                iocVar.addView((View) view, rwe.c(220.0f, -1));
                iocVar.addView(nocVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new yd0(orientation, new int[]{-14994098, -14328963}).f(al6.A(1), new wtb(nocVar3, (byte) 1), 0L);
                vnc vncVar = new vnc(activity);
                nocVar3.Z = vncVar;
                vncVar.setDelegate(new xnc(nocVar3, (byte) 2));
                nocVar3.Z.d(1.0f, 1.0f);
                nocVar3.b0 = true;
                kqc kqcVar2 = new kqc(activity, true, false);
                nocVar3.e0 = kqcVar2;
                kqcVar2.d.setIsCamera(true);
                nocVar3.e0.d.setUseCameraRotation(true);
                nocVar3.Z.setOnTapListener(new znc(nocVar3, (byte) 1));
                nocVar3.e0.d.setMirror(true);
                nocVar3.Z.addView(nocVar3.e0);
                vnc vncVar2 = new vnc(activity);
                nocVar3.a0 = vncVar2;
                vncVar2.T = true;
                vncVar2.c(true, false);
                zqb zqbVar = new zqb(activity);
                nocVar3.c0 = zqbVar;
                zqbVar.setEnableHardwareScaler(true);
                nocVar3.c0.setIsCamera(false);
                nocVar3.c0.setFpsReduction(30.0f);
                nocVar3.c0.setScalingType(scalingType);
                nocVar3.a0.addView(nocVar3.c0, rwe.e(-1, -2, 17));
                nocVar3.a0.setOnTapListener(new znc(nocVar3, (byte) 2));
                nocVar3.a0.setVisibility(8);
                iocVar.addView(nocVar3.Z, rwe.c(-2.0f, -2));
                iocVar.addView(nocVar3.a0);
                View view2 = new View(activity);
                nocVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, fn2.o(-16777216, 127)}));
                iocVar.addView(nocVar3.h0, rwe.e(-1, 160, 80));
                View view3 = new View(activity);
                nocVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{fn2.o(-16777216, 102), 0}));
                iocVar.addView(nocVar3.i0, rwe.e(-1, 160, 48));
                lsb lsbVar = new lsb((byte) 23, activity, nocVar3);
                nocVar3.O = lsbVar;
                lsbVar.setOrientation(0);
                nocVar3.O.setPadding(0, 0, 0, hl.M(30.0f));
                nocVar3.O.setClipToPadding(false);
                nocVar3.O.setContentDescription(xd6.M0(2131742946, null));
                nocVar3.O.setOnClickListener(new znc(nocVar3, (byte) 3));
                nocVar3.Q = new t8(activity, jncVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                nocVar3.P = frameLayout;
                frameLayout.addView(nocVar3.Q, rwe.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                nocVar3.P.setVisibility(8);
                nocVar3.P.setOnClickListener(new znc(nocVar3, (byte) 4));
                f7 f7Var = new f7(activity, jncVar);
                nocVar3.S = f7Var;
                f7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                nocVar3.T = textView;
                textView.setText(xd6.M0(2131743135, null));
                nocVar3.T.setTextSize(1, 15.0f);
                nocVar3.T.setTypeface(hl.o());
                nocVar3.T.setTextColor(-1);
                nocVar3.T.setGravity(17);
                fx0 fx0Var = new fx0((byte) 8, activity, nocVar3);
                nocVar3.U = fx0Var;
                fx0Var.setTextSize(1, 15.0f);
                nocVar3.U.setTextColor(-1);
                nocVar3.U.setGravity(17);
                nocVar3.U.setText(xd6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(jfc.k(user, true), nocVar3.U.getPaint(), hl.M(300.0f), TextUtils.TruncateAt.END)));
                nocVar3.S.setVisibility(8);
                nocVar3.S.addView(nocVar3.T);
                nocVar3.S.addView(nocVar3.U, rwe.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                nocVar3.S.setPadding(hl.M(18.0f), hl.M(80.0f), hl.M(18.0f), hl.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    de0 de0Var = new de0(activity);
                    de0[] de0VarArr = nocVar3.W;
                    de0VarArr[i6] = de0Var;
                    de0VarArr[i6].getImageReceiver().S0 = true;
                    lsb lsbVar2 = nocVar3.O;
                    de0 de0Var2 = de0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    lsbVar2.addView(de0Var2, rwe.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                joc jocVar = new joc(nocVar3, activity);
                nocVar3.Y = jocVar;
                jocVar.setOrientation(1);
                nocVar3.Y.setFocusable(true);
                nocVar3.Y.setFocusableInTouchMode(true);
                nocVar3.E = new eq5(activity);
                rb0 rb0Var = new rb0((trb) null);
                rb0Var.q(user);
                eq5 eq5Var = nocVar3.E;
                int i7 = nocVar3.a;
                eq5Var.b.n(mp5.m(i7, 0, user), null, rb0Var, user);
                nocVar3.E.setRoundRadius(hl.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                nocVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                nocVar3.F.setText(bw3.m(wv2.m(0, user.first_name, user.last_name), nocVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                nocVar3.F.setMaxLines(2);
                nocVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                nocVar3.F.setTextColor(-1);
                nocVar3.F.setGravity(1);
                nocVar3.F.setImportantForAccessibility(2);
                nocVar3.Y.addView(nocVar3.F, rwe.t(-2, -2, 1, 8, 0, 8, 6));
                ?? frameLayout2 = new FrameLayout(activity);
                frameLayout2.a = new TextView[2];
                int i8 = 0;
                for (int i9 = 2; i8 < i9; i9 = 2) {
                    frameLayout2.a[i8] = new TextView(activity);
                    frameLayout2.a[i8].setTextSize(1, 15.0f);
                    frameLayout2.a[i8].setTextColor(-1);
                    frameLayout2.a[i8].setGravity(1);
                    frameLayout2.addView(frameLayout2.a[i8]);
                    i8++;
                }
                FrameLayout frameLayout3 = new FrameLayout(activity);
                frameLayout2.c = frameLayout3;
                rr8 rr8Var = new rr8(frameLayout2, activity, jncVar);
                rr8Var.setTextSize(1, 15.0f);
                rr8Var.setTextColor(-1);
                rr8Var.setGravity(1);
                rr8Var.setPadding(hl.M(12.0f), hl.M(2.0f), hl.M(12.0f), hl.M(2.0f));
                rr8Var.setText(xd6.M0(2131742861, null));
                frameLayout3.addView(rr8Var, rwe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, rwe.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, rwe.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131742897, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new snc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                lqc lqcVar = new lqc(activity);
                frameLayout2.d = lqcVar;
                frameLayout2.addView(lqcVar, rwe.c(-2.0f, -1));
                nocVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = hlc.a;
                frameLayout2.setImportantForAccessibility(4);
                nocVar3.Y.addView(nocVar3.G, rwe.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    moc mocVar = new moc(activity);
                    nocVar3.H = mocVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            mocVar.setVisibility(8);
                            nocVar3.Y.addView(nocVar3.H, rwe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                        } else {
                            size = 0;
                        }
                    } else {
                        size = groupParticipants.size();
                    }
                    int max = Math.max(i10, size);
                    if (groupParticipants == null) {
                        size2 = 0;
                    } else {
                        size2 = groupParticipants.size();
                    }
                    int min = Math.min(3, size2);
                    ic0 ic0Var = mocVar.b;
                    ic0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        ic0Var.j(i11, i7, ef7.s1(i7).b2(ig3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    ic0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && ig3.n(groupParticipants.get(0).peer) == j2))) {
                        mocVar.setVisibility(8);
                    } else {
                        mocVar.c = new mob(xd6.H(',', "Participants", max), 14.0f, hl.o());
                        mocVar.setVisibility(0);
                        mocVar.invalidate();
                    }
                    nocVar3.Y.addView(nocVar3.H, rwe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                nocVar3.Y.setClipChildren(false);
                nocVar3.Y.setClipToPadding(false);
                nocVar3.Y.setPadding(0, 0, 0, hl.M(15.0f));
                nocVar3.V = new d44(activity);
                nocVar3.R = new jo0(activity, jncVar);
                nocVar3.V.setAlpha(0.0f);
                nocVar3.R.setVisibility(8);
                iocVar.addView(nocVar3.E, rwe.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                iocVar.addView(nocVar3.Y, rwe.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                iocVar.addView(nocVar3.P, rwe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                iocVar.addView(nocVar3.S, rwe.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                iocVar.addView(nocVar3.O, rwe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                iocVar.addView(nocVar3.V, rwe.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                iocVar.addView(nocVar3.R, rwe.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                nocVar3.j0 = new knc(activity);
                nocVar3.e = new hrc(activity, jncVar);
                nocVar3.f = new hrc(activity, jncVar);
                nocVar3.h = new hrc(activity, jncVar);
                nocVar3.n = new nqc(activity, 52.0f);
                nocVar3.e.setTranslationY(hl.M(100.0f));
                nocVar3.e.setScaleX(0.0f);
                nocVar3.e.setScaleY(0.0f);
                nocVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                nocVar3.f.setTranslationY(hl.M(100.0f));
                nocVar3.f.setScaleX(0.0f);
                nocVar3.f.setScaleY(0.0f);
                nocVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                nocVar3.h.setTranslationY(hl.M(100.0f));
                nocVar3.h.setScaleX(0.0f);
                nocVar3.h.setScaleY(0.0f);
                nocVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                nocVar3.n.setTranslationY(hl.M(100.0f));
                nocVar3.n.setScaleX(0.0f);
                nocVar3.n.setScaleY(0.0f);
                nocVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                nocVar3.j0.addView(nocVar3.e);
                nocVar3.j0.addView(nocVar3.f);
                nocVar3.j0.addView(nocVar3.h);
                nocVar3.j0.addView(nocVar3.n);
                o4 o4Var = new o4(activity);
                nocVar3.f0 = o4Var;
                o4Var.setListener(new loc(nocVar3));
                nocVar3.f0.setScaleX(1.15f);
                nocVar3.f0.setScaleY(1.15f);
                iocVar.addView(nocVar3.j0, rwe.e(-1, -2, 80));
                if (hl.P1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                iocVar.addView(nocVar3.f0, rwe.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                nocVar3.J = imageView;
                imageView.setBackground(xrb.f0(fn2.o(-1, 76), 1, -1));
                nocVar3.J.setImageResource(2131232053);
                nocVar3.J.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                iocVar.addView(nocVar3.J, rwe.e(56, 56, 53));
                c3f.a(nocVar3.J);
                ImageView imageView2 = new ImageView(activity);
                nocVar3.I = imageView2;
                imageView2.setBackground(xrb.f0(fn2.o(-1, 76), 1, -1));
                nocVar3.I.setImageResource(2131232088);
                nocVar3.I.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                nocVar3.I.setContentDescription(xd6.M0(2131753741, null));
                iocVar.addView(nocVar3.I, rwe.e(56, 56, 51));
                c3f.a(nocVar3.I);
                e41 e41Var = new e41(activity, (byte) 5);
                nocVar3.L = e41Var;
                e41Var.setContentDescription(xd6.M0(2131742883, null));
                nocVar3.L.setBackground(xrb.f0(fn2.o(-1, 76), 1, -1));
                nocVar3.L.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
                iocVar.addView(nocVar3.L, rwe.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                nocVar3.L.setAlpha(0.0f);
                nocVar3.L.setOnClickListener(new znc(nocVar3, (byte) 5));
                nocVar3.I.setOnClickListener(new znc(nocVar3, (byte) 6));
                nocVar3.J.setOnClickListener(new anb(nocVar3, activity, (byte) 14));
                if (nocVar3.u0.b) {
                    nocVar3.I.setVisibility(8);
                    nocVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = jncVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(hl.M(14.0f));
                nocVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                nocVar3.M0.setOnViewsUpdated(new ync(nocVar3, (byte) 5));
                iocVar.addView(nocVar3.M0, rwe.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                arc arcVar = new arc(activity, 3, jncVar, true);
                arcVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                arcVar.L = alignment;
                arcVar.d = -1L;
                arcVar.r0 = new ync(nocVar3, (byte) 6);
                arcVar.U = true;
                arcVar.h = hl.M(320.0f);
                arcVar.e = true;
                arcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                arcVar.r(8.0f);
                nocVar3.N0 = arcVar;
                arcVar.u(xd6.M0(2131743899, null));
                iocVar.addView(nocVar3.N0, rwe.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                arc arcVar2 = new arc(activity, 1, jncVar, false);
                arcVar2.q(true);
                arcVar2.L = alignment;
                arcVar2.d = 4000L;
                arcVar2.U = true;
                arcVar2.h = hl.M(320.0f);
                arcVar2.e = true;
                arcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                arcVar2.r(8.0f);
                nocVar3.O0 = arcVar2;
                arcVar2.u(xd6.M0(2131742946, null));
                iocVar.addView(nocVar3.O0, rwe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                nocVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!nocVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        nocVar3.U0 = z3;
                    }
                    nocVar3.f();
                }
                gocVar2.addView(iocVar);
                if (z) {
                    nocVar3.F0 = 0.0f;
                    nocVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        nocVar3.d0.setStub(fpc.d().s);
                        nocVar3.e0.setStub(fpc.d().r);
                    }
                    nocVar3.u0.setAlpha(0.0f);
                    nocVar3.y();
                    nocVar3.E0 = true;
                    fpc.T = true;
                    if (fpc.V == null) {
                        nocVar3.L0.d();
                        hl.e3(new ync(nocVar3, (byte) 11), 32L);
                    } else {
                        fpc.U.getClass();
                        throw null;
                    }
                } else {
                    nocVar3.F0 = 1.0f;
                    nocVar3.x();
                }
                gpc.c();
            }
        }
    }

    public final ValueAnimator a(boolean z) {
        char c;
        float measuredWidth;
        final float measuredHeight;
        final float f;
        final boolean z2;
        final float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        boolean z3;
        this.Z.animate().cancel();
        float f9 = fpc.d().d.x + fpc.d().F;
        float f10 = fpc.d().d.y + fpc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        fpc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        vnc vncVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = vncVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = dp1.v(fpc.d().f, 0.25f, 0.4f, (fpc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - hl.M(4.0f);
                f8 = dp1.v(fpc.d().h, 0.25f, 0.4f, (fpc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - hl.M(4.0f);
                z3 = true;
            } else {
                c = 0;
                f7 = 0.0f;
                measuredWidth = 1.0f;
                f8 = 1.0f;
                z3 = false;
            }
            float f12 = f7;
            measuredHeight = f8;
            z2 = z3;
            f = f12;
        } else {
            c = 0;
            measuredWidth = f9 - ((vncVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = hl.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (hl.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            fpc.U.getClass();
        } else {
            f11 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.Z.setScaleX(f);
                this.Z.setScaleY(f);
                this.Z.setTranslationX(f13);
                this.Z.setTranslationY(measuredHeight);
                this.Z.setCornerRadius(M);
                this.Z.setAlpha(f11);
            }
            this.d0.setScaleX(0.25f);
            this.d0.setScaleY(0.25f);
            this.d0.setTranslationX(measuredWidth2);
            this.d0.setTranslationY(measuredHeight2);
            f3 = 0.25f;
            this.d0.setRoundCorners((hl.M(6.0f) * 1.0f) / 0.25f);
        } else {
            f3 = 0.25f;
        }
        if (z) {
            f5 = 1.0f;
            f4 = 0.0f;
        } else {
            f4 = 1.0f;
            f5 = 0.0f;
        }
        float[] fArr = new float[2];
        fArr[c] = f5;
        fArr[1] = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        if (z) {
            f6 = 0.0f;
        } else {
            f6 = 1.0f;
        }
        this.F0 = f6;
        x();
        final float f14 = f3;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f15 = 1.0f - floatValue;
                noc nocVar = noc.this;
                nocVar.F0 = f15;
                nocVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    nocVar.Z.setScaleX(f16);
                    nocVar.Z.setScaleY(f16);
                    nocVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    nocVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    nocVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    nocVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                nocVar.d0.setScaleX(f17);
                nocVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                nocVar.d0.setTranslationX(f19);
                nocVar.d0.setTranslationY(f20);
                nocVar.d0.setRoundCorners(((hl.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!nocVar.Z.Q) {
                    nocVar.e0.d(false, floatValue);
                }
                nocVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        lq7.e().n(this, lq7.R4);
        lq7.f(this.a).n(this, lq7.P4);
        lq7.e().n(this, lq7.l4);
        lq7.e().n(this, lq7.D2);
        lq7.e().n(this, lq7.J5);
        qfc qfcVar = this.N;
        if (qfcVar != null) {
            qfcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            wqc wqcVar = this.x;
            if (wqcVar.L && z != wqcVar.F) {
                wqcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                wqcVar.c = ofFloat;
                ofFloat.addUpdateListener(new vqc(wqcVar, (byte) 1));
                wqcVar.c.setInterpolator(v43.f);
                wqcVar.c.setDuration(200L);
                wqcVar.c.start();
            }
            if (z) {
                int i = qia.b1;
                if (i < 2) {
                    qia.b1 = i + 2;
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", qia.b1);
                    edit.apply();
                }
                this.O0.f(true);
                hl.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(hl.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(v43.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(v43.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(hl.M(140.0f));
                v43 v43Var = v43.f;
                tn8.t(translationY, v43Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-hl.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new doc(this, (byte) 3)).setInterpolator(v43Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(v43.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                v43 v43Var2 = v43.f;
                duration.setInterpolator(v43Var2).setListener(new jg4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(v43Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-hl.M(120.0f)).setListener(new doc(this, (byte) 4)).setDuration(250L).setInterpolator(v43Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.P4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == lq7.l4) {
            v(true);
        } else if (i == lq7.D2) {
            this.u0.b();
        } else if (i == lq7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == lq7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        noc nocVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            nocVar = this;
            ofFloat.addUpdateListener(new du4(nocVar, this.f1, this.Y0, this.Z0, (byte) 2));
            nocVar.i1.addListener(new doc(nocVar, (byte) 0));
            nocVar.i1.setDuration(350L);
            nocVar.i1.setInterpolator(v43.f);
            nocVar.i1.start();
        } else {
            nocVar = this;
        }
        nocVar.h1 = false;
        nocVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new eoc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new foc(this), EglBase.CONFIG_PLAIN, new ooc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            hoc hocVar = this.o0;
            if (hocVar != null) {
                hocVar.a(false, false);
            } else if (this.m0 && this.n0 && this.H0) {
                this.H0 = false;
                this.Z.setRelativePosition(this.a0);
                this.b0 = false;
                this.q0 = this.p0;
                y();
            } else if (this.C0) {
                c(false);
            } else if (this.S.getVisibility() == 8) {
                if (this.D0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting()) {
                    if (!this.G0 && m1 != null) {
                        this.G0 = true;
                        if (VoIPService.getSharedInstance() != null) {
                            int measuredHeight = m1.u0.getMeasuredHeight();
                            noc nocVar = m1;
                            fpc.f(nocVar.b, nocVar.a, nocVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                fpc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (fpc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            v43 v43Var = v43.f;
                            duration.setInterpolator(v43Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                            fpc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new doc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(v43Var);
                            a.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.u0.b();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.f0.getLocationOnScreen(new int[2]);
            o4 o4Var = this.f0;
            ValueAnimator valueAnimator = o4Var.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o4Var.c0 = null;
                o4Var.V.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.f0.getLocationOnScreen(new int[2]);
        o4 o4Var2 = this.f0;
        ValueAnimator valueAnimator2 = o4Var2.c0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            o4Var2.c0 = null;
            o4Var2.V.stop();
        }
        this.n.c(2131230921, -1, -1041108, 1.0f, true, xd6.M0(2131743055, null), false, false);
        this.e.d(5, false, false);
        this.h.d(1, false, false);
        this.f.d(3, true, false);
        this.n.setVisibility(0);
        this.e.setVisibility(0);
        this.h.setVisibility(0);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.e.setAlpha(0.0f);
        this.h.setAlpha(0.0f);
        this.f.setAlpha(0.0f);
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f0.getLayoutParams();
        final int marginEnd = marginLayoutParams.getMarginEnd();
        final int M = hl.M(24.0f);
        final int M2 = hl.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                noc nocVar = noc.this;
                nocVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                nocVar.f0.requestLayout();
            }
        });
        o4 o4Var3 = this.f0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o4Var3, View.SCALE_X, o4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        o4 o4Var4 = this.f0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o4Var4, View.SCALE_Y, o4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        o4 o4Var5 = this.f0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o4Var5, View.ALPHA, o4Var5.getAlpha(), this.f0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new fh8(this, runnable, (byte) 22));
        animatorSet.start();
        hl.e3(new ync(this, (byte) 7), 133L);
    }

    public final void j(hrc hrcVar, VoIPService voIPService) {
        if (!this.n0) {
            hrcVar.d(2, false, false);
            hrcVar.setOnBtnClickedListener(null);
            hrcVar.setEnabled(false);
            return;
        }
        hrcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            hrcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            hrcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        hrcVar.setOnBtnClickedListener(new u78(this, voIPService, hrcVar, (byte) 19));
    }

    public final void k(hrc hrcVar, VoIPService voIPService, boolean z) {
        hrcVar.d(1, voIPService.isMicMute(), false);
        vnc vncVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = vncVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            vncVar.L = f;
            vncVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = vncVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            vncVar.g0 = ofFloat;
            ofFloat.addUpdateListener(vncVar.h0);
            vncVar.g0.setDuration(150L);
            vncVar.g0.start();
        }
        hrcVar.setOnBtnClickedListener(new xnc(this, (byte) 4));
    }

    public final void l(final hrc hrcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            hrcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            hrcVar.d(5, true, false);
        } else {
            hrcVar.d(5, false, false);
            i = 1;
        }
        hrcVar.setEnabled(true);
        hrcVar.setOnBtnClickedListener(new frc() {
            @Override
            public final void c(grc grcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    noc nocVar = noc.this;
                    hl.r(nocVar.S0);
                    nocVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(nocVar.b, false, Integer.valueOf(i));
                    nocVar.l(hrcVar, voIPService);
                }
            }
        });
    }

    public final void m(hrc hrcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    hrcVar.d(3, false, z);
                } else {
                    hrcVar.d(3, false, z);
                }
            } else {
                hrcVar.d(3, true, z);
            }
            hrcVar.setOnBtnClickedListener(new xnc(this, (byte) 5));
            hrcVar.setEnabled(true);
            return;
        }
        hrcVar.d(3, true, false);
        hrcVar.setOnClickListener(null);
        hrcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        eq5 eq5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (eq5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        eq5 eq5Var2 = this.E;
                        if (z2) {
                            eq5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(v43.f).start();
                        } else {
                            eq5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-hl.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(v43.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(hl.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (eq5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(v43.f).setListener(new doc(this, (byte) 8)).start();
            }
        } else {
            eq5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            eq5 eq5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            eq5Var3.setVisibility(i);
        }
        eq5 eq5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        eq5Var4.setTag(num);
    }

    @Override
    public final void onAudioSettingsChanged() {
        u(true);
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        this.q0 = this.p0;
        y();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        this.q0 = this.p0;
        if (i2 == 2 && !this.U0) {
            this.U0 = true;
        }
        gpc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        zqc zqcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (zqcVar = this.w) != null) {
            int i2 = zqcVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                hl.e3(new yg7(this, i, (byte) 26), 400L);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        int i2 = this.p0;
        if (i2 != i) {
            this.q0 = i2;
            this.p0 = i;
            if (this.u0 != null) {
                y();
            }
        }
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
        this.q0 = this.p0;
        if (z && !this.U0) {
            this.U0 = true;
        }
        y();
    }

    public final void p(CharSequence charSequence) {
        TextView textView;
        if (this.b.isFinishing()) {
            return;
        }
        id idVar = new id(0, null, this.b);
        boolean[] zArr = new boolean[3];
        idVar.S = xd6.M0(2131743052, null);
        idVar.U = charSequence;
        idVar.m0 = xd6.M0(2131747550, null);
        idVar.n0 = null;
        idVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) idVar.c(-(i + 1))) != null) {
                vsb.X(textView, xrb.q7, idVar.j1);
            }
        }
        idVar.setCanceledOnTouchOutside(true);
        idVar.setOnDismissListener(new oo8(this, (byte) 14));
    }

    public final void q(int i, boolean z) {
        boolean z2;
        boolean z3;
        AnimatorSet animatorSet;
        if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
            this.Z.setUiVisible(this.x0);
        }
        if (!z && (animatorSet = this.A0) != null) {
            animatorSet.removeAllListeners();
            this.A0.cancel();
        }
        vnc vncVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (vncVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    vnc vncVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(vncVar2, View.ALPHA, vncVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        vnc vncVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vncVar3, View.SCALE_X, vncVar3.getScaleX(), 0.7f);
                        vnc vncVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(vncVar4, View.SCALE_Y, vncVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new doc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(v43.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                vncVar.setVisibility(8);
            }
        } else {
            if (vncVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            vnc vncVar5 = this.Z;
            if (z) {
                if (vncVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
                    if (this.Z.getVisibility() == 8) {
                        this.Z.setAlpha(0.0f);
                        this.Z.setScaleX(0.7f);
                        this.Z.setScaleY(0.7f);
                        this.Z.setVisibility(0);
                    }
                    AnimatorSet animatorSet4 = this.A0;
                    if (animatorSet4 != null) {
                        animatorSet4.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.Z, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, View.SCALE_Y, 0.7f, 1.0f));
                    this.A0 = animatorSet5;
                    animatorSet5.setDuration(150L).start();
                }
            } else {
                vncVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                vnc vncVar6 = this.Z;
                if (vncVar6.E < 0.0f) {
                    vncVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            vnc vncVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            vncVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.noc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            ync yncVar = this.S0;
            hl.r(yncVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                hl.e3(yncVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        String M0;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                if (!this.n0) {
                    M0 = xd6.M0(2131754727, null);
                } else {
                    M0 = xd6.M0(2131754728, null);
                }
                this.s.announceForAccessibility(M0);
            }
            if (!this.n0) {
                if (this.o0 == null) {
                    sharedInstance.createCaptureDevice(false);
                    if (!sharedInstance.isFrontFaceCamera()) {
                        sharedInstance.switchCamera();
                    }
                    this.u0.setLockOnScreen(true);
                    int[] iArr = new int[2];
                    this.f.getLocationOnScreen(iArr);
                    hoc hocVar = new hoc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = hocVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        hocVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
                    }
                    this.s.addView(this.o0);
                    return;
                }
                return;
            }
            this.e0.c();
            sharedInstance.setVideoState(false, 0);
            sharedInstance.clearCamera();
            this.q0 = this.p0;
            y();
        }
    }

    public final void u(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                TransitionSet transitionSet = new TransitionSet();
                Transition duration = new h7((byte) 4).setDuration(250L);
                v43 v43Var = v43.f;
                transitionSet.addTransition(duration.setInterpolator(v43Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(v43Var));
                transitionSet.excludeChildren(nqc.class, true);
                transitionSet.excludeChildren(hrc.class, true);
                TransitionManager.beginDelayedTransition(this.j0, transitionSet);
            }
            int i = this.p0;
            if (i == 11) {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.h.setVisibility(8);
                this.n.setVisibility(8);
                return;
            }
            int i2 = 0;
            if (i != 15 && i != 17) {
                if (m1 == null) {
                    return;
                }
                if (!sharedInstance.isScreencast() && (this.n0 || this.m0)) {
                    j(this.e, sharedInstance);
                    if (this.x0) {
                        this.L.setTag(1);
                        this.L.animate().alpha(1.0f).start();
                    }
                } else {
                    l(this.e, sharedInstance);
                    this.L.setTag(null);
                    this.L.animate().alpha(0.0f).start();
                }
                m(this.f, sharedInstance, false);
                k(this.h, sharedInstance, z);
                this.n.c(2131230921, -1, -1041108, 1.0f, true, xd6.M0(2131743055, null), false, z);
                this.n.setOnClickListener(new znc(this, (byte) 0));
            } else {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                if (phoneCall != null && phoneCall.video && i == 15) {
                    if (!sharedInstance.isScreencast() && (this.n0 || this.m0)) {
                        j(this.e, sharedInstance);
                        if (this.x0) {
                            this.L.animate().alpha(1.0f).start();
                        }
                    } else {
                        l(this.e, sharedInstance);
                        this.L.animate().alpha(0.0f).start();
                    }
                    m(this.f, sharedInstance, false);
                    k(this.h, sharedInstance, z);
                } else {
                    this.e.setVisibility(8);
                    this.f.setVisibility(8);
                    this.h.setVisibility(8);
                }
                this.n.setVisibility(8);
            }
            if (this.e.getVisibility() == 0) {
                this.e.f = 0;
                i2 = 16;
            }
            if (this.f.getVisibility() == 0) {
                this.f.f = i2;
                i2 += 16;
            }
            if (this.h.getVisibility() == 0) {
                this.h.f = i2;
                i2 += 16;
            }
            if (this.n.getVisibility() == 0) {
                this.n.G = i2;
            }
            w();
        }
    }

    public final void v(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.noc.v(boolean):void");
    }

    public final void w() {
        int i;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isBluetoothOn()) {
            i = 2131230919;
        } else if (VoipAudioManager.get().isSpeakerphoneOn()) {
            i = 2131230927;
        } else if (sharedInstance.isHeadsetPlugged()) {
            i = 2131230923;
        } else {
            i = 2131230924;
        }
        int i2 = this.K;
        e41 e41Var = this.L;
        if (i2 != i) {
            hl.M3(e41Var, i);
        } else {
            e41Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(fn2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(fn2.o(-16777216, (int) (127.5f * this.F0)));
        ioc iocVar = this.s;
        if (iocVar != null) {
            iocVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.noc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
