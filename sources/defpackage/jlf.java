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
import org.webrtc.EglBase;
import org.webrtc.RendererCommon;
public final class jlf implements VoIPService.StateListener, ax7 {
    public static jlf p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public su5 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public bnf J;
    public boolean J0;
    public zc K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public v51 O;
    public int P;
    public wlf P0;
    public naf Q;
    public unf Q0;
    public hlf R;
    public unf R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public u8 T;
    public fq0 U;
    public boolean U0;
    public f7 V;
    public TextView W;
    public vy0 X;
    public boolean X0;
    public a74 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public hlf b0;
    public float b1;
    public final k2d c;
    public skf c0;
    public float c1;
    public final k2d d;
    public skf d0;
    public boolean d1;
    public bof e;
    public boolean e0;
    public float e1;
    public bof f;
    public ble f0;
    public float f1;
    public enf g0;
    public int g1;
    public bof h;
    public enf h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public hkf m0;
    public boolean m1;
    public ilf n;
    public enf n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public flf r0;
    public glf s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public tnf w;
    public float w0;
    public qnf x;
    public elf x0;
    public vnf y;
    public int y0;
    public AccessibilityManager z0;
    public final gkf r = new gkf();
    public final cg0[] Z = new cg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final cp O0 = new cp((int[]) null);
    public final jib T0 = new jib(this, (byte) 24);
    public final vkf V0 = new vkf(this, (byte) 12);
    public final vkf W0 = new vkf(this, (byte) 13);
    public float i1 = 1.0f;

    public jlf(int i) {
        this.a = i;
        this.c = mk7.w1(i).b2(Long.valueOf(t9f.h(i).e()));
        VoIPServiceState sharedState = VoIPService.getSharedState();
        if (sharedState == null) {
            return;
        }
        this.d = sharedState.getUser();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        sharedState.isOutgoing();
        this.t0 = -1;
        this.s0 = sharedState.getCallState();
        ex7.e().b(this, ex7.X4);
        ex7.f(i).b(this, ex7.V4);
        ex7.e().b(this, ex7.r4);
        ex7.e().b(this, ex7.F2);
        ex7.e().b(this, ex7.P5);
    }

    public static void h(int[] iArr, int i) {
        jlf jlfVar = p1;
        if (jlfVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    jlfVar.x0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    jlfVar.i(new uua((byte) 14));
                } else if (!jlfVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    ulf.h(jlfVar.b, new vkf(jlfVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    jlfVar.x0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    jlfVar.t();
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
        jlf jlfVar = p1;
        if (jlfVar != null && jlfVar.x0.getParent() == null) {
            jlf jlfVar2 = p1;
            if (jlfVar2 != null) {
                jlfVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                elf elfVar = p1.x0;
                if (elfVar != null) {
                    elfVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 == null && !activity.isFinishing()) {
            if (amf.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                jlf jlfVar3 = new jlf(i);
                jlfVar3.b = activity;
                p1 = jlfVar3;
                elf elfVar2 = new elf(activity, !z, jlfVar3);
                p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                p1.getClass();
                elfVar2.setLockOnScreen(p1.M0);
                jlfVar3.x0 = elfVar2;
                ukf ukfVar = new ukf(jlfVar3, (byte) 3);
                WeakHashMap weakHashMap = cif.a;
                uhf.i(elfVar2, ukfVar);
                ((WindowManager) activity.getSystemService("window")).addView(elfVar2, nnf.a());
                jlfVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                jlfVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                glf glfVar = new glf(jlfVar3, activity);
                glfVar.setClipToPadding(false);
                glfVar.setClipChildren(false);
                glfVar.setBackgroundColor(-16777216);
                jlfVar3.x();
                jlfVar3.s = glfVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gkf gkfVar = jlfVar3.r;
                jlfVar3.w = new tnf(activity, z2, gkfVar);
                enf enfVar = new enf(activity, false, true, false, false);
                jlfVar3.g0 = enfVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                enfVar.d.setScalingType(scalingType);
                jlfVar3.g0.d.setEnableHardwareScaler(true);
                jlfVar3.g0.d.setRotateTextureWithScreen(true);
                jlfVar3.g0.e0 = (byte) 1;
                glfVar.addView(jlfVar3.w, euh.c(-1.0f, -1));
                k2d k2dVar = jlfVar3.d;
                qnf qnfVar = new qnf(activity, k2dVar, gkfVar);
                jlfVar3.x = qnfVar;
                glfVar.addView(qnfVar, euh.c(-1.0f, -1));
                ?? view = new View(activity);
                if (tuh.e(512)) {
                    int i3 = yle.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new txa(0);
                    }
                }
                jlfVar3.y = view;
                glfVar.addView((View) view, euh.c(220.0f, -1));
                glfVar.addView(jlfVar3.g0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new wf0(orientation, new int[]{-14994098, -14328963}).f(sw9.M0(1), new aoe(jlfVar3, (byte) 1), 0L);
                skf skfVar = new skf(activity);
                jlfVar3.c0 = skfVar;
                skfVar.setDelegate(new ukf(jlfVar3, (byte) 2));
                jlfVar3.c0.d(1.0f, 1.0f);
                jlfVar3.e0 = true;
                enf enfVar2 = new enf(activity, true, false);
                jlfVar3.h0 = enfVar2;
                enfVar2.d.setIsCamera(true);
                jlfVar3.h0.d.setUseCameraRotation(true);
                jlfVar3.c0.setOnTapListener(new xkf(jlfVar3, (byte) 1));
                jlfVar3.h0.d.setMirror(true);
                jlfVar3.c0.addView(jlfVar3.h0);
                skf skfVar2 = new skf(activity);
                jlfVar3.d0 = skfVar2;
                skfVar2.W = true;
                skfVar2.c(true, false);
                ble bleVar = new ble(activity);
                jlfVar3.f0 = bleVar;
                bleVar.setEnableHardwareScaler(true);
                jlfVar3.f0.setIsCamera(false);
                jlfVar3.f0.setFpsReduction(30.0f);
                jlfVar3.f0.setScalingType(scalingType);
                jlfVar3.d0.addView(jlfVar3.f0, euh.e(-1, -2, 17));
                jlfVar3.d0.setOnTapListener(new xkf(jlfVar3, (byte) 2));
                jlfVar3.d0.setVisibility(8);
                glfVar.addView(jlfVar3.c0, euh.c(-2.0f, -2));
                glfVar.addView(jlfVar3.d0);
                View view2 = new View(activity);
                jlfVar3.k0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, so2.p(-16777216, 127)}));
                glfVar.addView(jlfVar3.k0, euh.e(-1, 160, 80));
                View view3 = new View(activity);
                jlfVar3.l0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{so2.p(-16777216, 102), 0}));
                glfVar.addView(jlfVar3.l0, euh.e(-1, 160, 48));
                hlf hlfVar = new hlf(jlfVar3, activity, (byte) 0);
                jlfVar3.R = hlfVar;
                hlfVar.setOrientation(0);
                jlfVar3.R.setPadding(0, 0, 0, nm.M(30.0f));
                jlfVar3.R.setClipToPadding(false);
                jlfVar3.R.setContentDescription(fj6.M0(2131742712, null));
                jlfVar3.R.setOnClickListener(new xkf(jlfVar3, (byte) 3));
                jlfVar3.T = new u8(activity, gkfVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                jlfVar3.S = frameLayout;
                frameLayout.addView(jlfVar3.T, euh.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                jlfVar3.S.setVisibility(8);
                jlfVar3.S.setOnClickListener(new xkf(jlfVar3, (byte) 4));
                f7 f7Var = new f7(activity, gkfVar);
                jlfVar3.V = f7Var;
                f7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                jlfVar3.W = textView;
                textView.setText(fj6.M0(2131742901, null));
                jlfVar3.W.setTextSize(1, 15.0f);
                jlfVar3.W.setTypeface(nm.o());
                jlfVar3.W.setTextColor(-1);
                jlfVar3.W.setGravity(17);
                vy0 vy0Var = new vy0((byte) 9, activity, jlfVar3);
                jlfVar3.X = vy0Var;
                vy0Var.setTextSize(1, 15.0f);
                jlfVar3.X.setTextColor(-1);
                jlfVar3.X.setGravity(17);
                jlfVar3.X.setText(fj6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(faf.k(k2dVar, true), jlfVar3.X.getPaint(), nm.M(300.0f), TextUtils.TruncateAt.END)));
                jlfVar3.V.setVisibility(8);
                jlfVar3.V.addView(jlfVar3.W);
                jlfVar3.V.addView(jlfVar3.X, euh.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                jlfVar3.V.setPadding(nm.M(18.0f), nm.M(80.0f), nm.M(18.0f), nm.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    cg0 cg0Var = new cg0(activity);
                    cg0[] cg0VarArr = jlfVar3.Z;
                    cg0VarArr[i6] = cg0Var;
                    cg0VarArr[i6].getImageReceiver().V0 = true;
                    hlf hlfVar2 = jlfVar3.R;
                    cg0 cg0Var2 = cg0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    hlfVar2.addView(cg0Var2, euh.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                hlf hlfVar3 = new hlf(jlfVar3, activity, (byte) 1);
                jlfVar3.b0 = hlfVar3;
                hlfVar3.setOrientation(1);
                jlfVar3.b0.setFocusable(true);
                jlfVar3.b0.setFocusableInTouchMode(true);
                jlfVar3.H = new su5(activity);
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.p(k2dVar);
                su5 su5Var = jlfVar3.H;
                int i7 = jlfVar3.a;
                su5Var.b.m(au5.m(i7, 0, k2dVar), null, sd0Var, k2dVar);
                jlfVar3.H.setRoundRadius(nm.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                jlfVar3.I = textView2;
                textView2.setTextSize(1, 28.0f);
                jlfVar3.I.setText(oz3.m(jx2.m(0, k2dVar.first_name, k2dVar.last_name), jlfVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
                jlfVar3.I.setMaxLines(2);
                jlfVar3.I.setEllipsize(TextUtils.TruncateAt.END);
                jlfVar3.I.setTextColor(-1);
                jlfVar3.I.setGravity(1);
                jlfVar3.I.setImportantForAccessibility(2);
                jlfVar3.b0.addView(jlfVar3.I, euh.t(-2, -2, 1, 8, 0, 8, 6));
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
                gy8 gy8Var = new gy8(frameLayout2, activity, gkfVar);
                gy8Var.setTextSize(1, 15.0f);
                gy8Var.setTextColor(-1);
                gy8Var.setGravity(1);
                gy8Var.setPadding(nm.M(12.0f), nm.M(2.0f), nm.M(12.0f), nm.M(2.0f));
                gy8Var.setText(fj6.M0(2131742627, null));
                frameLayout3.addView(gy8Var, euh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, euh.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, euh.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131742663, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new pkf(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                fnf fnfVar = new fnf(activity);
                frameLayout2.d = fnfVar;
                frameLayout2.addView(fnfVar, euh.c(-2.0f, -1));
                jlfVar3.J = frameLayout2;
                WeakHashMap weakHashMap2 = cif.a;
                frameLayout2.setImportantForAccessibility(4);
                jlfVar3.b0.addView(jlfVar3.J, euh.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    zc zcVar = new zc(activity, (byte) 10);
                    jlfVar3.K = zcVar;
                    long j = sharedState.getUser().id;
                    ArrayList<u3c> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    he0 he0Var = (he0) zcVar.b;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            zcVar.setVisibility(8);
                            jlfVar3.b0.addView(jlfVar3.K, euh.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    he0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        he0Var.j(i11, i7, mk7.w1(i7).f2(gj3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    he0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && gj3.n(groupParticipants.get(0).peer) == j2))) {
                        zcVar.setVisibility(8);
                    } else {
                        zcVar.d = new mie(fj6.H(',', "Participants", max), 14.0f, nm.o());
                        zcVar.setVisibility(0);
                        zcVar.invalidate();
                    }
                    jlfVar3.b0.addView(jlfVar3.K, euh.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                jlfVar3.b0.setClipChildren(false);
                jlfVar3.b0.setClipToPadding(false);
                jlfVar3.b0.setPadding(0, 0, 0, nm.M(15.0f));
                jlfVar3.Y = new a74(activity);
                jlfVar3.U = new fq0(activity, gkfVar);
                jlfVar3.Y.setAlpha(0.0f);
                jlfVar3.U.setVisibility(8);
                glfVar.addView(jlfVar3.H, euh.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                glfVar.addView(jlfVar3.b0, euh.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                glfVar.addView(jlfVar3.S, euh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                glfVar.addView(jlfVar3.V, euh.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                glfVar.addView(jlfVar3.R, euh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                glfVar.addView(jlfVar3.Y, euh.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                glfVar.addView(jlfVar3.U, euh.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                jlfVar3.m0 = new hkf(activity);
                jlfVar3.e = new bof(activity, gkfVar);
                jlfVar3.f = new bof(activity, gkfVar);
                jlfVar3.h = new bof(activity, gkfVar);
                jlfVar3.n = new hnf(activity, 52.0f);
                jlfVar3.e.setTranslationY(nm.M(100.0f));
                jlfVar3.e.setScaleX(0.0f);
                jlfVar3.e.setScaleY(0.0f);
                jlfVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                jlfVar3.f.setTranslationY(nm.M(100.0f));
                jlfVar3.f.setScaleX(0.0f);
                jlfVar3.f.setScaleY(0.0f);
                jlfVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                jlfVar3.h.setTranslationY(nm.M(100.0f));
                jlfVar3.h.setScaleX(0.0f);
                jlfVar3.h.setScaleY(0.0f);
                jlfVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                jlfVar3.n.setTranslationY(nm.M(100.0f));
                jlfVar3.n.setScaleX(0.0f);
                jlfVar3.n.setScaleY(0.0f);
                jlfVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                jlfVar3.m0.addView(jlfVar3.e);
                jlfVar3.m0.addView(jlfVar3.f);
                jlfVar3.m0.addView(jlfVar3.h);
                jlfVar3.m0.addView(jlfVar3.n);
                o4 o4Var = new o4(activity);
                jlfVar3.i0 = o4Var;
                o4Var.setListener(new whe(jlfVar3, (byte) 5));
                jlfVar3.i0.setScaleX(1.15f);
                jlfVar3.i0.setScaleY(1.15f);
                glfVar.addView(jlfVar3.m0, euh.e(-1, -2, 80));
                if (nm.S1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                glfVar.addView(jlfVar3.i0, euh.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                jlfVar3.M = imageView;
                imageView.setBackground(yle.d0(so2.p(-1, 76), 1, -1));
                jlfVar3.M.setImageResource(2131232060);
                jlfVar3.M.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                glfVar.addView(jlfVar3.M, euh.e(56, 56, 53));
                u0i.a(jlfVar3.M);
                ImageView imageView2 = new ImageView(activity);
                jlfVar3.L = imageView2;
                imageView2.setBackground(yle.d0(so2.p(-1, 76), 1, -1));
                jlfVar3.L.setImageResource(2131232095);
                jlfVar3.L.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                jlfVar3.L.setContentDescription(fj6.M0(2131753710, null));
                glfVar.addView(jlfVar3.L, euh.e(56, 56, 51));
                u0i.a(jlfVar3.L);
                v51 v51Var = new v51(activity, (byte) 6);
                jlfVar3.O = v51Var;
                v51Var.setContentDescription(fj6.M0(2131742649, null));
                jlfVar3.O.setBackground(yle.d0(so2.p(-1, 76), 1, -1));
                jlfVar3.O.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
                glfVar.addView(jlfVar3.O, euh.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                jlfVar3.O.setAlpha(0.0f);
                jlfVar3.O.setOnClickListener(new xkf(jlfVar3, (byte) 5));
                jlfVar3.L.setOnClickListener(new xkf(jlfVar3, (byte) 6));
                jlfVar3.M.setOnClickListener(new hge(jlfVar3, activity, (byte) 17));
                if (jlfVar3.x0.b) {
                    jlfVar3.L.setVisibility(8);
                    jlfVar3.M.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = gkfVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(nm.M(14.0f));
                jlfVar3.P0 = linearLayout;
                linearLayout.setGravity(80);
                jlfVar3.P0.setOnViewsUpdated(new vkf(jlfVar3, (byte) 5));
                glfVar.addView(jlfVar3.P0, euh.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                unf unfVar = new unf(activity, 3, gkfVar, true);
                unfVar.r(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                unfVar.O = alignment;
                unfVar.d = -1L;
                unfVar.u0 = new vkf(jlfVar3, (byte) 6);
                unfVar.a0 = true;
                unfVar.h = nm.M(320.0f);
                unfVar.e = true;
                unfVar.o(10.0f, 6.0f, 10.0f, 6.0f);
                unfVar.s(8.0f);
                jlfVar3.Q0 = unfVar;
                unfVar.v(fj6.M0(2131743669, null));
                glfVar.addView(jlfVar3.Q0, euh.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                unf unfVar2 = new unf(activity, 1, gkfVar, false);
                unfVar2.r(true);
                unfVar2.O = alignment;
                unfVar2.d = 4000L;
                unfVar2.a0 = true;
                unfVar2.h = nm.M(320.0f);
                unfVar2.e = true;
                unfVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
                unfVar2.s(8.0f);
                jlfVar3.R0 = unfVar2;
                unfVar2.v(fj6.M0(2131742712, null));
                glfVar.addView(jlfVar3.R0, euh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                jlfVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!jlfVar3.X0) {
                        olc olcVar = sharedInstance.privateCall;
                        if (olcVar != null && olcVar.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        jlfVar3.X0 = z3;
                    }
                    jlfVar3.f();
                }
                elfVar2.addView(glfVar);
                if (z) {
                    jlfVar3.I0 = 0.0f;
                    jlfVar3.L0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        jlfVar3.g0.setStub(amf.d().s);
                        jlfVar3.h0.setStub(amf.d().r);
                    }
                    jlfVar3.x0.setAlpha(0.0f);
                    jlfVar3.y();
                    jlfVar3.H0 = true;
                    amf.W = true;
                    if (amf.Y == null) {
                        jlfVar3.O0.d();
                        nm.i3(new vkf(jlfVar3, (byte) 11), 32L);
                    } else {
                        amf.X.getClass();
                        throw null;
                    }
                } else {
                    jlfVar3.I0 = 1.0f;
                    jlfVar3.x();
                }
                bmf.c();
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
        this.c0.animate().cancel();
        float f9 = amf.d().d.x + amf.d().I;
        float f10 = amf.d().d.y + amf.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        amf.X.getClass();
        final float measuredWidth2 = f9 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        skf skfVar = this.c0;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = skfVar.getMeasuredWidth();
            if (this.q0 && measuredWidth3 != 0) {
                f7 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = oq1.f(amf.d().f, 0.25f, 0.4f, (amf.d().f * 0.25f) + (f9 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f7)) / 2.0f))) - nm.M(4.0f);
                f8 = oq1.f(amf.d().h, 0.25f, 0.4f, (amf.d().h * 0.25f) + (f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f7)) / 2.0f))) - nm.M(4.0f);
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
            measuredWidth = f9 - ((skfVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.p0) {
            f2 = nm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (nm.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            amf.X.getClass();
        } else {
            f11 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.c0.setScaleX(f);
                this.c0.setScaleY(f);
                this.c0.setTranslationX(f13);
                this.c0.setTranslationY(measuredHeight);
                this.c0.setCornerRadius(M);
                this.c0.setAlpha(f11);
            }
            this.g0.setScaleX(0.25f);
            this.g0.setScaleY(0.25f);
            this.g0.setTranslationX(measuredWidth2);
            this.g0.setTranslationY(measuredHeight2);
            f3 = 0.25f;
            this.g0.setRoundCorners((nm.M(6.0f) * 1.0f) / 0.25f);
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
        this.I0 = f6;
        x();
        final float f14 = f3;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f15 = 1.0f - floatValue;
                jlf jlfVar = jlf.this;
                jlfVar.I0 = f15;
                jlfVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    jlfVar.c0.setScaleX(f16);
                    jlfVar.c0.setScaleY(f16);
                    jlfVar.c0.setTranslationX((f13 * floatValue) + (x * f15));
                    jlfVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    jlfVar.c0.setCornerRadius((M * floatValue) + (f2 * f15));
                    jlfVar.c0.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                jlfVar.g0.setScaleX(f17);
                jlfVar.g0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                jlfVar.g0.setTranslationX(f19);
                jlfVar.g0.setTranslationY(f20);
                jlfVar.g0.setRoundCorners(((nm.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!jlfVar.c0.T) {
                    jlfVar.h0.d(false, floatValue);
                }
                jlfVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ex7.e().n(this, ex7.X4);
        ex7.f(this.a).n(this, ex7.V4);
        ex7.e().n(this, ex7.r4);
        ex7.e().n(this, ex7.F2);
        ex7.e().n(this, ex7.P5);
        naf nafVar = this.Q;
        if (nafVar != null) {
            nafVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            qnf qnfVar = this.x;
            if (qnfVar.O && z != qnfVar.I) {
                qnfVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                qnfVar.c = ofFloat;
                ofFloat.addUpdateListener(new pnf(qnfVar, (byte) 1));
                qnfVar.c.setInterpolator(i63.f);
                qnfVar.c.setDuration(200L);
                qnfVar.c.start();
            }
            if (z) {
                int i = apa.b1;
                if (i < 2) {
                    apa.b1 = i + 2;
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", apa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                nm.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(nm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(i63.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(i63.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(nm.M(140.0f));
                i63 i63Var = i63.f;
                nu8.u(translationY, i63Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-nm.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new blf(this, (byte) 3)).setInterpolator(i63Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(i63.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                i63 i63Var2 = i63.f;
                duration.setInterpolator(i63Var2).setListener(new wl4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(i63Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-nm.M(120.0f)).setListener(new blf(this, (byte) 4)).setDuration(250L).setInterpolator(i63Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V4) {
            if (this.s0 == 17 && VoIPService.getSharedInstance() != null) {
                this.h0.d.e();
                this.g0.d.e();
                this.f0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == ex7.r4) {
            v(true);
        } else if (i == ex7.F2) {
            this.x0.b();
        } else if (i == ex7.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == ex7.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        jlf jlfVar;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            jlfVar = this;
            ofFloat.addUpdateListener(new ey4(jlfVar, this.i1, this.b1, this.c1, (byte) 2));
            jlfVar.l1.addListener(new blf(jlfVar, (byte) 0));
            jlfVar.l1.setDuration(350L);
            jlfVar.l1.setInterpolator(i63.f);
            jlfVar.l1.start();
        } else {
            jlfVar = this;
        }
        jlfVar.k1 = false;
        jlfVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new clf(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new dlf(this), EglBase.CONFIG_PLAIN, new llf());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.J0 && !this.H0) {
            flf flfVar = this.r0;
            if (flfVar != null) {
                flfVar.a(false, false);
            } else if (this.p0 && this.q0 && this.K0) {
                this.K0 = false;
                this.c0.setRelativePosition(this.d0);
                this.e0 = false;
                this.t0 = this.s0;
                y();
            } else if (this.F0) {
                c(false);
            } else if (this.V.getVisibility() == 8) {
                if (this.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting()) {
                    if (!this.J0 && p1 != null) {
                        this.J0 = true;
                        if (VoIPService.getSharedInstance() != null) {
                            int measuredHeight = p1.x0.getMeasuredHeight();
                            jlf jlfVar = p1;
                            amf.f(jlfVar.b, jlfVar.a, jlfVar.x0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = p1.u0;
                            if (windowInsets != null) {
                                amf.Z = windowInsets.getSystemWindowInsetTop();
                                p1.u0.getSystemWindowInsetBottom();
                            }
                        }
                        if (amf.d() != null) {
                            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                            i63 i63Var = i63.f;
                            duration.setInterpolator(i63Var).start();
                            this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(i63Var).start();
                            this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(i63Var).start();
                            this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(i63Var).start();
                            this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(i63Var).start();
                            this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i63Var).start();
                            this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i63Var).start();
                            this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i63Var).start();
                            this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i63Var).start();
                            this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i63Var).start();
                            amf.W = true;
                            this.H0 = true;
                            ValueAnimator a = a(false);
                            this.O0.d();
                            a.addListener(new blf(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(i63Var);
                            a.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.x0.b();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.i0.getLocationOnScreen(new int[2]);
            o4 o4Var = this.i0;
            ValueAnimator valueAnimator = o4Var.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o4Var.f0 = null;
                o4Var.b0.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.i0.getLocationOnScreen(new int[2]);
        o4 o4Var2 = this.i0;
        ValueAnimator valueAnimator2 = o4Var2.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            o4Var2.f0 = null;
            o4Var2.b0.stop();
        }
        this.n.c(2131230922, -1, -1041108, 1.0f, true, fj6.M0(2131742821, null), false, false);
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
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.i0.getLayoutParams();
        final int marginEnd = marginLayoutParams.getMarginEnd();
        final int M = nm.M(24.0f);
        final int M2 = nm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                jlf jlfVar = jlf.this;
                jlfVar.i0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                jlfVar.i0.requestLayout();
            }
        });
        o4 o4Var3 = this.i0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o4Var3, View.SCALE_X, o4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        o4 o4Var4 = this.i0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o4Var4, View.SCALE_Y, o4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        o4 o4Var5 = this.i0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o4Var5, View.ALPHA, o4Var5.getAlpha(), this.i0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new wa8(this, runnable, (byte) 25));
        animatorSet.start();
        nm.i3(new vkf(this, (byte) 7), 133L);
    }

    public final void j(bof bofVar, VoIPService voIPService) {
        if (!this.q0) {
            bofVar.d(2, false, false);
            bofVar.setOnBtnClickedListener(null);
            bofVar.setEnabled(false);
            return;
        }
        bofVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            bofVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            bofVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        bofVar.setOnBtnClickedListener(new ue8(this, voIPService, bofVar, (byte) 19));
    }

    public final void k(bof bofVar, VoIPService voIPService, boolean z) {
        bofVar.d(1, voIPService.isMicMute(), false);
        skf skfVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = skfVar.j0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            skfVar.O = f;
            skfVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = skfVar.O;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            skfVar.j0 = ofFloat;
            ofFloat.addUpdateListener(skfVar.k0);
            skfVar.j0.setDuration(150L);
            skfVar.j0.start();
        }
        bofVar.setOnBtnClickedListener(new ukf(this, (byte) 4));
    }

    public final void l(final bof bofVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            bofVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            bofVar.d(5, true, false);
        } else {
            bofVar.d(5, false, false);
            i = 1;
        }
        bofVar.setEnabled(true);
        bofVar.setOnBtnClickedListener(new znf() {
            @Override
            public final void b(aof aofVar) {
                if (VoIPService.getSharedInstance() != null) {
                    jlf jlfVar = jlf.this;
                    nm.r(jlfVar.V0);
                    jlfVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(jlfVar.b, false, Integer.valueOf(i));
                    jlfVar.l(bofVar, voIPService);
                }
            }
        });
    }

    public final void m(bof bofVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.q0 && !this.p0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.q0) {
                if (voIPService.isScreencast()) {
                    bofVar.d(3, false, z);
                } else {
                    bofVar.d(3, false, z);
                }
            } else {
                bofVar.d(3, true, z);
            }
            bofVar.setOnBtnClickedListener(new ukf(this, (byte) 5));
            bofVar.setEnabled(true);
            return;
        }
        bofVar.d(3, true, false);
        bofVar.setOnClickListener(null);
        bofVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.q0 && !this.p0) {
            z3 = true;
        } else {
            z3 = false;
        }
        su5 su5Var = this.H;
        Integer num = null;
        if (z) {
            if (z3) {
                if (su5Var.getTag() == null) {
                    this.H.animate().setListener(null).cancel();
                    this.H.setVisibility(0);
                    if (!this.F0) {
                        su5 su5Var2 = this.H;
                        if (z2) {
                            su5Var2.setAlpha(0.0f);
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(i63.f).start();
                        } else {
                            su5Var2.setAlpha(0.0f);
                            this.H.setTranslationY(-nm.M(135.0f));
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(i63.f).start();
                        }
                    } else if (z2) {
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(nm.M(48.0f));
                        this.H.setScaleX(0.1f);
                        this.H.setScaleY(0.1f);
                    }
                }
            } else if (su5Var.getTag() != null) {
                this.H.animate().setListener(null).cancel();
                this.H.setTranslationY(0.0f);
                this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(i63.f).setListener(new blf(this, (byte) 8)).start();
            }
        } else {
            su5Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            su5 su5Var3 = this.H;
            if (!z3) {
                i = 8;
            }
            su5Var3.setVisibility(i);
        }
        su5 su5Var4 = this.H;
        if (z3) {
            num = 1;
        }
        su5Var4.setTag(num);
    }

    @Override
    public final void onAudioSettingsChanged() {
        u(true);
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        this.t0 = this.s0;
        y();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        this.t0 = this.s0;
        if (i2 == 2 && !this.X0) {
            this.X0 = true;
        }
        bmf.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        tnf tnfVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J != null && (tnfVar = this.w) != null) {
            int i2 = tnfVar.c0;
            if ((i2 == 2 || i2 == 3) && this.m1) {
                nm.i3(new o1f(this, i, (byte) 5), 400L);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        int i2 = this.s0;
        if (i2 != i) {
            this.t0 = i2;
            this.s0 = i;
            if (this.x0 != null) {
                y();
            }
        }
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
        this.t0 = this.s0;
        if (z && !this.X0) {
            this.X0 = true;
        }
        y();
    }

    public final void p(CharSequence charSequence) {
        TextView textView;
        if (this.b.isFinishing()) {
            return;
        }
        ze zeVar = new ze(0, null, this.b);
        boolean[] zArr = new boolean[3];
        zeVar.V = fj6.M0(2131742818, null);
        zeVar.X = charSequence;
        zeVar.p0 = fj6.M0(2131747363, null);
        zeVar.q0 = null;
        zeVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) zeVar.d(-(i + 1))) != null) {
                ane.X(textView, yle.k7, zeVar.m1);
            }
        }
        zeVar.setCanceledOnTouchOutside(true);
        zeVar.setOnDismissListener(new jk8(this, (byte) 16));
    }

    public final void q(int i, boolean z) {
        boolean z2;
        boolean z3;
        AnimatorSet animatorSet;
        if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
            this.c0.setUiVisible(this.A0);
        }
        if (!z && (animatorSet = this.D0) != null) {
            animatorSet.removeAllListeners();
            this.D0.cancel();
        }
        skf skfVar = this.c0;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (skfVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.D0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.D0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    skf skfVar2 = this.c0;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(skfVar2, View.ALPHA, skfVar2.getAlpha(), 0.0f));
                    if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                        skf skfVar3 = this.c0;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(skfVar3, View.SCALE_X, skfVar3.getScaleX(), 0.7f);
                        skf skfVar4 = this.c0;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(skfVar4, View.SCALE_Y, skfVar4.getScaleX(), 0.7f));
                    }
                    this.D0 = animatorSet3;
                    animatorSet3.addListener(new blf(this, (byte) 7));
                    this.D0.setDuration(250L).setInterpolator(i63.f);
                    this.D0.setStartDelay(50L);
                    this.D0.start();
                }
            } else {
                skfVar.setVisibility(8);
            }
        } else {
            if (skfVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            skf skfVar5 = this.c0;
            if (z) {
                if (skfVar5.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
                    if (this.c0.getVisibility() == 8) {
                        this.c0.setAlpha(0.0f);
                        this.c0.setScaleX(0.7f);
                        this.c0.setScaleY(0.7f);
                        this.c0.setVisibility(0);
                    }
                    AnimatorSet animatorSet4 = this.D0;
                    if (animatorSet4 != null) {
                        animatorSet4.removeAllListeners();
                        this.D0.cancel();
                    }
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.c0, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, View.SCALE_Y, 0.7f, 1.0f));
                    this.D0 = animatorSet5;
                    animatorSet5.setDuration(150L).start();
                }
            } else {
                skfVar5.setVisibility(0);
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                skf skfVar6 = this.c0;
                if (skfVar6.H < 0.0f) {
                    skfVar6.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            skf skfVar7 = this.c0;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            skfVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.e0 = z4;
        }
        this.c0.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jlf.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            vkf vkfVar = this.V0;
            nm.r(vkfVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                nm.i3(vkfVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        String M0;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                if (!this.q0) {
                    M0 = fj6.M0(2131754727, null);
                } else {
                    M0 = fj6.M0(2131754728, null);
                }
                this.s.announceForAccessibility(M0);
            }
            if (!this.q0) {
                if (this.r0 == null) {
                    sharedInstance.createCaptureDevice(false);
                    if (!sharedInstance.isFrontFaceCamera()) {
                        sharedInstance.switchCamera();
                    }
                    this.x0.setLockOnScreen(true);
                    int[] iArr = new int[2];
                    this.f.getLocationOnScreen(iArr);
                    flf flfVar = new flf(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.r0 = flfVar;
                    WindowInsets windowInsets = this.u0;
                    if (windowInsets != null) {
                        flfVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
                    }
                    this.s.addView(this.r0);
                    return;
                }
                return;
            }
            this.h0.c();
            sharedInstance.setVideoState(false, 0);
            sharedInstance.clearCamera();
            this.t0 = this.s0;
            y();
        }
    }

    public final void u(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                TransitionSet transitionSet = new TransitionSet();
                Transition duration = new h7((byte) 4).setDuration(250L);
                i63 i63Var = i63.f;
                transitionSet.addTransition(duration.setInterpolator(i63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(i63Var));
                transitionSet.excludeChildren(hnf.class, true);
                transitionSet.excludeChildren(bof.class, true);
                TransitionManager.beginDelayedTransition(this.m0, transitionSet);
            }
            int i = this.s0;
            if (i == 11) {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.h.setVisibility(8);
                this.n.setVisibility(8);
                return;
            }
            int i2 = 0;
            if (i != 15 && i != 17) {
                if (p1 == null) {
                    return;
                }
                if (!sharedInstance.isScreencast() && (this.q0 || this.p0)) {
                    j(this.e, sharedInstance);
                    if (this.A0) {
                        this.O.setTag(1);
                        this.O.animate().alpha(1.0f).start();
                    }
                } else {
                    l(this.e, sharedInstance);
                    this.O.setTag(null);
                    this.O.animate().alpha(0.0f).start();
                }
                m(this.f, sharedInstance, false);
                k(this.h, sharedInstance, z);
                this.n.c(2131230922, -1, -1041108, 1.0f, true, fj6.M0(2131742821, null), false, z);
                this.n.setOnClickListener(new xkf(this, (byte) 0));
            } else {
                olc olcVar = sharedInstance.privateCall;
                if (olcVar != null && olcVar.video && i == 15) {
                    if (!sharedInstance.isScreencast() && (this.q0 || this.p0)) {
                        j(this.e, sharedInstance);
                        if (this.A0) {
                            this.O.animate().alpha(1.0f).start();
                        }
                    } else {
                        l(this.e, sharedInstance);
                        this.O.animate().alpha(0.0f).start();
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
                this.n.J = i2;
            }
            w();
        }
    }

    public final void v(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jlf.v(boolean):void");
    }

    public final void w() {
        int i;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isBluetoothOn()) {
            i = 2131230920;
        } else if (VoipAudioManager.get().isSpeakerphoneOn()) {
            i = 2131230928;
        } else if (sharedInstance.isHeadsetPlugged()) {
            i = 2131230924;
        } else {
            i = 2131230925;
        }
        int i2 = this.N;
        v51 v51Var = this.O;
        if (i2 != i) {
            nm.Q3(v51Var, i);
        } else {
            v51Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(so2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(so2.p(-16777216, (int) (127.5f * this.I0)));
        glf glfVar = this.s;
        if (glfVar != null) {
            glfVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jlf.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
