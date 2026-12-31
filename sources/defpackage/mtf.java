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
public final class mtf implements VoIPService.StateListener, ss7 {
    public static mtf p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public jr5 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public evf J;
    public boolean J0;
    public bd K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public j51 O;
    public int P;
    public ztf P0;
    public qif Q;
    public xvf Q0;
    public ktf R;
    public xvf R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public xp0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public ky0 X;
    public boolean X0;
    public c54 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public ktf b0;
    public float b1;
    public final s8d c;
    public wsf c0;
    public float c1;
    public final s8d d;
    public wsf d0;
    public boolean d1;
    public ewf e;
    public boolean e0;
    public float e1;
    public ewf f;
    public due f0;
    public float f1;
    public hvf g0;
    public int g1;
    public ewf h;
    public hvf h0;
    public int h1;
    public q4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public lsf m0;
    public boolean m1;
    public ltf n;
    public hvf n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public itf r0;
    public jtf s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public wvf w;
    public float w0;
    public tvf x;
    public htf x0;
    public yvf y;
    public int y0;
    public AccessibilityManager z0;
    public final ksf r = new ksf();
    public final wf0[] Z = new wf0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final ep O0 = new ep((int[]) null);
    public final fbb T0 = new fbb(this, (byte) 24);
    public final zsf V0 = new zsf(this, (byte) 12);
    public final zsf W0 = new zsf(this, (byte) 13);
    public float i1 = 1.0f;

    public mtf(int i) {
        this.a = i;
        this.c = gg7.w1(i).b2(Long.valueOf(zhf.h(i).e()));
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
        ws7.e().b(this, ws7.X4);
        ws7.f(i).b(this, ws7.V4);
        ws7.e().b(this, ws7.r4);
        ws7.e().b(this, ws7.F2);
        ws7.e().b(this, ws7.P5);
    }

    public static void h(int[] iArr, int i) {
        mtf mtfVar = p1;
        if (mtfVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    mtfVar.x0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    mtfVar.i(new doa((byte) 14));
                } else if (!mtfVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    pei.h(mtfVar.b, new zsf(mtfVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    mtfVar.x0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    mtfVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        boolean z;
        boolean z2;
        VoIPServiceState voIPServiceState;
        int i2;
        boolean z3;
        int size;
        int size2;
        float f;
        mtf mtfVar = p1;
        if (mtfVar != null && mtfVar.x0.getParent() == null) {
            mtf mtfVar2 = p1;
            if (mtfVar2 != null) {
                mtfVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                htf htfVar = p1.x0;
                if (htfVar != null) {
                    htfVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 == null && !activity.isFinishing()) {
            if (duf.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                mtf mtfVar3 = new mtf(i);
                mtfVar3.b = activity;
                p1 = mtfVar3;
                htf htfVar2 = new htf(activity, !z, mtfVar3);
                p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                p1.getClass();
                htfVar2.setLockOnScreen(p1.M0);
                mtfVar3.x0 = htfVar2;
                ysf ysfVar = new ysf(mtfVar3, (byte) 3);
                WeakHashMap weakHashMap = fqf.a;
                xpf.i(htfVar2, ysfVar);
                ((WindowManager) activity.getSystemService("window")).addView(htfVar2, qvf.a());
                mtfVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                mtfVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                jtf jtfVar = new jtf(mtfVar3, activity);
                jtfVar.setClipToPadding(false);
                jtfVar.setClipChildren(false);
                jtfVar.setBackgroundColor(-16777216);
                mtfVar3.x();
                mtfVar3.s = jtfVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ksf ksfVar = mtfVar3.r;
                mtfVar3.w = new wvf(activity, z2, ksfVar);
                hvf hvfVar = new hvf(activity, false, true, false, false);
                mtfVar3.g0 = hvfVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                hvfVar.d.setScalingType(scalingType);
                mtfVar3.g0.d.setEnableHardwareScaler(true);
                mtfVar3.g0.d.setRotateTextureWithScreen(true);
                mtfVar3.g0.e0 = (byte) 1;
                jtfVar.addView(mtfVar3.w, g2i.c(-1.0f, -1));
                s8d s8dVar = mtfVar3.d;
                tvf tvfVar = new tvf(activity, s8dVar, ksfVar);
                mtfVar3.x = tvfVar;
                jtfVar.addView(tvfVar, g2i.c(-1.0f, -1));
                ?? view = new View(activity);
                if (a3i.e(512)) {
                    int i3 = ave.a;
                    Calendar calendar = Calendar.getInstance();
                    voIPServiceState = sharedState;
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new bra(0);
                    }
                } else {
                    voIPServiceState = sharedState;
                }
                mtfVar3.y = view;
                jtfVar.addView((View) view, g2i.c(220.0f, -1));
                jtfVar.addView(mtfVar3.g0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new qf0(orientation, new int[]{-14994098, -14328963}).f(tq9.m0(1), new axe(mtfVar3, (byte) 1), 0L);
                wsf wsfVar = new wsf(activity);
                mtfVar3.c0 = wsfVar;
                wsfVar.setDelegate(new ysf(mtfVar3, (byte) 2));
                mtfVar3.c0.d(1.0f, 1.0f);
                mtfVar3.e0 = true;
                hvf hvfVar2 = new hvf(activity, true, false);
                mtfVar3.h0 = hvfVar2;
                hvfVar2.d.setIsCamera(true);
                mtfVar3.h0.d.setUseCameraRotation(true);
                mtfVar3.c0.setOnTapListener(new atf(mtfVar3, (byte) 1));
                mtfVar3.h0.d.setMirror(true);
                mtfVar3.c0.addView(mtfVar3.h0);
                wsf wsfVar2 = new wsf(activity);
                mtfVar3.d0 = wsfVar2;
                wsfVar2.W = true;
                wsfVar2.c(true, false);
                due dueVar = new due(activity);
                mtfVar3.f0 = dueVar;
                dueVar.setEnableHardwareScaler(true);
                mtfVar3.f0.setIsCamera(false);
                mtfVar3.f0.setFpsReduction(30.0f);
                mtfVar3.f0.setScalingType(scalingType);
                mtfVar3.d0.addView(mtfVar3.f0, g2i.e(-1, -2, 17));
                mtfVar3.d0.setOnTapListener(new atf(mtfVar3, (byte) 2));
                mtfVar3.d0.setVisibility(8);
                jtfVar.addView(mtfVar3.c0, g2i.c(-2.0f, -2));
                jtfVar.addView(mtfVar3.d0);
                View view2 = new View(activity);
                mtfVar3.k0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, en2.p(-16777216, 127)}));
                jtfVar.addView(mtfVar3.k0, g2i.e(-1, 160, 80));
                View view3 = new View(activity);
                mtfVar3.l0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{en2.p(-16777216, 102), 0}));
                jtfVar.addView(mtfVar3.l0, g2i.e(-1, 160, 48));
                ktf ktfVar = new ktf(mtfVar3, activity, (byte) 0);
                mtfVar3.R = ktfVar;
                ktfVar.setOrientation(0);
                mtfVar3.R.setPadding(0, 0, 0, pm.M(30.0f));
                mtfVar3.R.setClipToPadding(false);
                mtfVar3.R.setContentDescription(rf6.M0(2131742710, null));
                mtfVar3.R.setOnClickListener(new atf(mtfVar3, (byte) 3));
                mtfVar3.T = new w8(activity, ksfVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                mtfVar3.S = frameLayout;
                frameLayout.addView(mtfVar3.T, g2i.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                mtfVar3.S.setVisibility(8);
                mtfVar3.S.setOnClickListener(new atf(mtfVar3, (byte) 4));
                h7 h7Var = new h7(activity, ksfVar);
                mtfVar3.V = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                mtfVar3.W = textView;
                textView.setText(rf6.M0(2131742899, null));
                mtfVar3.W.setTextSize(1, 15.0f);
                mtfVar3.W.setTypeface(pm.o());
                mtfVar3.W.setTextColor(-1);
                mtfVar3.W.setGravity(17);
                ky0 ky0Var = new ky0((byte) 9, activity, mtfVar3);
                mtfVar3.X = ky0Var;
                ky0Var.setTextSize(1, 15.0f);
                mtfVar3.X.setTextColor(-1);
                mtfVar3.X.setGravity(17);
                mtfVar3.X.setText(rf6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(iif.k(s8dVar, true), mtfVar3.X.getPaint(), pm.M(300.0f), TextUtils.TruncateAt.END)));
                mtfVar3.V.setVisibility(8);
                mtfVar3.V.addView(mtfVar3.W);
                mtfVar3.V.addView(mtfVar3.X, g2i.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                mtfVar3.V.setPadding(pm.M(18.0f), pm.M(80.0f), pm.M(18.0f), pm.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    wf0 wf0Var = new wf0(activity);
                    wf0[] wf0VarArr = mtfVar3.Z;
                    wf0VarArr[i6] = wf0Var;
                    wf0VarArr[i6].getImageReceiver().V0 = true;
                    ktf ktfVar2 = mtfVar3.R;
                    wf0 wf0Var2 = wf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    ktfVar2.addView(wf0Var2, g2i.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                ktf ktfVar3 = new ktf(mtfVar3, activity, (byte) 1);
                mtfVar3.b0 = ktfVar3;
                ktfVar3.setOrientation(1);
                mtfVar3.b0.setFocusable(true);
                mtfVar3.b0.setFocusableInTouchMode(true);
                mtfVar3.H = new jr5(activity);
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.p(s8dVar);
                jr5 jr5Var = mtfVar3.H;
                int i7 = mtfVar3.a;
                jr5Var.b.n(tq5.m(i7, 0, s8dVar), null, nd0Var, s8dVar);
                mtfVar3.H.setRoundRadius(pm.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                mtfVar3.I = textView2;
                textView2.setTextSize(1, 28.0f);
                mtfVar3.I.setText(wx3.m(uv2.m(0, s8dVar.first_name, s8dVar.last_name), mtfVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
                mtfVar3.I.setMaxLines(2);
                mtfVar3.I.setEllipsize(TextUtils.TruncateAt.END);
                mtfVar3.I.setTextColor(-1);
                mtfVar3.I.setGravity(1);
                mtfVar3.I.setImportantForAccessibility(2);
                mtfVar3.b0.addView(mtfVar3.I, g2i.t(-2, -2, 1, 8, 0, 8, 6));
                ?? frameLayout2 = new FrameLayout(activity);
                frameLayout2.a = new TextView[2];
                for (int i8 = 0; i8 < 2; i8++) {
                    frameLayout2.a[i8] = new TextView(activity);
                    frameLayout2.a[i8].setTextSize(1, 15.0f);
                    frameLayout2.a[i8].setTextColor(-1);
                    frameLayout2.a[i8].setGravity(1);
                    frameLayout2.addView(frameLayout2.a[i8]);
                }
                FrameLayout frameLayout3 = new FrameLayout(activity);
                frameLayout2.c = frameLayout3;
                gt8 gt8Var = new gt8(frameLayout2, activity, ksfVar);
                gt8Var.setTextSize(1, 15.0f);
                gt8Var.setTextColor(-1);
                gt8Var.setGravity(1);
                gt8Var.setPadding(pm.M(12.0f), pm.M(2.0f), pm.M(12.0f), pm.M(2.0f));
                gt8Var.setText(rf6.M0(2131742625, null));
                frameLayout3.addView(gt8Var, g2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, g2i.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, g2i.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131742661, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new tsf(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                ivf ivfVar = new ivf(activity);
                frameLayout2.d = ivfVar;
                frameLayout2.addView(ivfVar, g2i.c(-2.0f, -1));
                mtfVar3.J = frameLayout2;
                WeakHashMap weakHashMap2 = fqf.a;
                frameLayout2.setImportantForAccessibility(4);
                mtfVar3.b0.addView(mtfVar3.J, g2i.t(-2, -2, 1, 0, 0, 0, 6));
                if (voIPServiceState != null && voIPServiceState.getUser() != null && voIPServiceState.isConference() && voIPServiceState.getGroupCall() != null) {
                    bd bdVar = new bd(activity, (byte) 12);
                    mtfVar3.K = bdVar;
                    long j = voIPServiceState.getUser().id;
                    ArrayList<xyb> groupParticipants = voIPServiceState.getGroupParticipants();
                    int i9 = voIPServiceState.getGroupCall().participants_count;
                    ce0 ce0Var = (ce0) bdVar.c;
                    if (groupParticipants == null) {
                        if (i9 <= 0) {
                            bdVar.setVisibility(8);
                            mtfVar3.b0.addView(mtfVar3.K, g2i.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                        } else {
                            size = 0;
                        }
                    } else {
                        size = groupParticipants.size();
                    }
                    int max = Math.max(i9, size);
                    if (groupParticipants == null) {
                        size2 = 0;
                    } else {
                        size2 = groupParticipants.size();
                    }
                    int min = Math.min(3, size2);
                    ce0Var.i(min);
                    int i10 = 0;
                    while (i10 < min) {
                        ce0Var.j(i10, i7, gg7.w1(i7).f2(nth.n(groupParticipants.get(i10).peer)));
                        i10++;
                        j = j;
                    }
                    long j2 = j;
                    ce0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && nth.n(groupParticipants.get(0).peer) == j2))) {
                        bdVar.setVisibility(8);
                    } else {
                        bdVar.d = new ore(rf6.H(',', "Participants", max), 14.0f, pm.o());
                        bdVar.setVisibility(0);
                        bdVar.invalidate();
                    }
                    mtfVar3.b0.addView(mtfVar3.K, g2i.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                mtfVar3.b0.setClipChildren(false);
                mtfVar3.b0.setClipToPadding(false);
                mtfVar3.b0.setPadding(0, 0, 0, pm.M(15.0f));
                mtfVar3.Y = new c54(activity);
                mtfVar3.U = new xp0(activity, ksfVar);
                mtfVar3.Y.setAlpha(0.0f);
                mtfVar3.U.setVisibility(8);
                jtfVar.addView(mtfVar3.H, g2i.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                jtfVar.addView(mtfVar3.b0, g2i.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                jtfVar.addView(mtfVar3.S, g2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                jtfVar.addView(mtfVar3.V, g2i.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                jtfVar.addView(mtfVar3.R, g2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                jtfVar.addView(mtfVar3.Y, g2i.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                jtfVar.addView(mtfVar3.U, g2i.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                mtfVar3.m0 = new lsf(activity);
                mtfVar3.e = new ewf(activity, ksfVar);
                mtfVar3.f = new ewf(activity, ksfVar);
                mtfVar3.h = new ewf(activity, ksfVar);
                mtfVar3.n = new kvf(activity, 52.0f);
                mtfVar3.e.setTranslationY(pm.M(100.0f));
                mtfVar3.e.setScaleX(0.0f);
                mtfVar3.e.setScaleY(0.0f);
                mtfVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                mtfVar3.f.setTranslationY(pm.M(100.0f));
                mtfVar3.f.setScaleX(0.0f);
                mtfVar3.f.setScaleY(0.0f);
                mtfVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                mtfVar3.h.setTranslationY(pm.M(100.0f));
                mtfVar3.h.setScaleX(0.0f);
                mtfVar3.h.setScaleY(0.0f);
                mtfVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                mtfVar3.n.setTranslationY(pm.M(100.0f));
                mtfVar3.n.setScaleX(0.0f);
                mtfVar3.n.setScaleY(0.0f);
                mtfVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                mtfVar3.m0.addView(mtfVar3.e);
                mtfVar3.m0.addView(mtfVar3.f);
                mtfVar3.m0.addView(mtfVar3.h);
                mtfVar3.m0.addView(mtfVar3.n);
                q4 q4Var = new q4(activity);
                mtfVar3.i0 = q4Var;
                q4Var.setListener(new m59(mtfVar3, (byte) 24));
                mtfVar3.i0.setScaleX(1.15f);
                mtfVar3.i0.setScaleY(1.15f);
                jtfVar.addView(mtfVar3.m0, g2i.e(-1, -2, 80));
                if (pm.S1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                jtfVar.addView(mtfVar3.i0, g2i.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                mtfVar3.M = imageView;
                imageView.setBackground(ave.d0(en2.p(-1, 76), 1, -1));
                mtfVar3.M.setImageResource(2131232060);
                mtfVar3.M.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                jtfVar.addView(mtfVar3.M, g2i.e(56, 56, 53));
                u8i.a(mtfVar3.M);
                ImageView imageView2 = new ImageView(activity);
                mtfVar3.L = imageView2;
                imageView2.setBackground(ave.d0(en2.p(-1, 76), 1, -1));
                mtfVar3.L.setImageResource(2131232095);
                mtfVar3.L.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                mtfVar3.L.setContentDescription(rf6.M0(2131753710, null));
                jtfVar.addView(mtfVar3.L, g2i.e(56, 56, 51));
                u8i.a(mtfVar3.L);
                j51 j51Var = new j51(activity, (byte) 6);
                mtfVar3.O = j51Var;
                j51Var.setContentDescription(rf6.M0(2131742647, null));
                mtfVar3.O.setBackground(ave.d0(en2.p(-1, 76), 1, -1));
                mtfVar3.O.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
                jtfVar.addView(mtfVar3.O, g2i.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                mtfVar3.O.setAlpha(0.0f);
                mtfVar3.O.setOnClickListener(new atf(mtfVar3, (byte) 5));
                mtfVar3.L.setOnClickListener(new atf(mtfVar3, (byte) 6));
                mtfVar3.M.setOnClickListener(new kpe(mtfVar3, activity, (byte) 16));
                if (mtfVar3.x0.b) {
                    mtfVar3.L.setVisibility(8);
                    mtfVar3.M.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = ksfVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(pm.M(14.0f));
                mtfVar3.P0 = linearLayout;
                linearLayout.setGravity(80);
                mtfVar3.P0.setOnViewsUpdated(new zsf(mtfVar3, (byte) 5));
                jtfVar.addView(mtfVar3.P0, g2i.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                xvf xvfVar = new xvf(activity, 3, ksfVar, true);
                xvfVar.r(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                xvfVar.O = alignment;
                xvfVar.d = -1L;
                xvfVar.u0 = new zsf(mtfVar3, (byte) 6);
                xvfVar.a0 = true;
                xvfVar.h = pm.M(320.0f);
                xvfVar.e = true;
                xvfVar.o(10.0f, 6.0f, 10.0f, 6.0f);
                xvfVar.s(8.0f);
                mtfVar3.Q0 = xvfVar;
                xvfVar.v(rf6.M0(2131743667, null));
                jtfVar.addView(mtfVar3.Q0, g2i.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                xvf xvfVar2 = new xvf(activity, 1, ksfVar, false);
                xvfVar2.r(true);
                xvfVar2.O = alignment;
                xvfVar2.d = 4000L;
                xvfVar2.a0 = true;
                xvfVar2.h = pm.M(320.0f);
                xvfVar2.e = true;
                xvfVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
                xvfVar2.s(8.0f);
                mtfVar3.R0 = xvfVar2;
                xvfVar2.v(rf6.M0(2131742710, null));
                jtfVar.addView(mtfVar3.R0, g2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                mtfVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!mtfVar3.X0) {
                        znc zncVar = sharedInstance.privateCall;
                        if (zncVar != null && zncVar.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        mtfVar3.X0 = z3;
                    }
                    mtfVar3.f();
                }
                htfVar2.addView(jtfVar);
                if (z) {
                    mtfVar3.I0 = 0.0f;
                    mtfVar3.L0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        mtfVar3.g0.setStub(duf.d().s);
                        mtfVar3.h0.setStub(duf.d().r);
                    }
                    mtfVar3.x0.setAlpha(0.0f);
                    mtfVar3.y();
                    mtfVar3.H0 = true;
                    duf.W = true;
                    if (duf.Y == null) {
                        mtfVar3.O0.d();
                        pm.i3(new zsf(mtfVar3, (byte) 11), 32L);
                    } else {
                        duf.X.getClass();
                        throw null;
                    }
                } else {
                    mtfVar3.I0 = 1.0f;
                    mtfVar3.x();
                }
                euf.b();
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
        float f9 = duf.d().d.x + duf.d().I;
        float f10 = duf.d().d.y + duf.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        duf.X.getClass();
        final float measuredWidth2 = f9 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        wsf wsfVar = this.c0;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = wsfVar.getMeasuredWidth();
            if (this.q0 && measuredWidth3 != 0) {
                f7 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = vp1.f(duf.d().f, 0.25f, 0.4f, (duf.d().f * 0.25f) + (f9 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f7)) / 2.0f))) - pm.M(4.0f);
                f8 = vp1.f(duf.d().h, 0.25f, 0.4f, (duf.d().h * 0.25f) + (f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f7)) / 2.0f))) - pm.M(4.0f);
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
            measuredWidth = f9 - ((wsfVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.p0) {
            f2 = pm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (pm.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            duf.X.getClass();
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
            this.g0.setRoundCorners((pm.M(6.0f) * 1.0f) / 0.25f);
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
                mtf mtfVar = mtf.this;
                mtfVar.I0 = f15;
                mtfVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    mtfVar.c0.setScaleX(f16);
                    mtfVar.c0.setScaleY(f16);
                    mtfVar.c0.setTranslationX((f13 * floatValue) + (x * f15));
                    mtfVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    mtfVar.c0.setCornerRadius((M * floatValue) + (f2 * f15));
                    mtfVar.c0.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                mtfVar.g0.setScaleX(f17);
                mtfVar.g0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                mtfVar.g0.setTranslationX(f19);
                mtfVar.g0.setTranslationY(f20);
                mtfVar.g0.setRoundCorners(((pm.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!mtfVar.c0.T) {
                    mtfVar.h0.d(false, floatValue);
                }
                mtfVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ws7.e().n(this, ws7.X4);
        ws7.f(this.a).n(this, ws7.V4);
        ws7.e().n(this, ws7.r4);
        ws7.e().n(this, ws7.F2);
        ws7.e().n(this, ws7.P5);
        qif qifVar = this.Q;
        if (qifVar != null) {
            qifVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            tvf tvfVar = this.x;
            if (tvfVar.O && z != tvfVar.I) {
                tvfVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                tvfVar.c = ofFloat;
                ofFloat.addUpdateListener(new svf(tvfVar, (byte) 1));
                tvfVar.c.setInterpolator(t43.f);
                tvfVar.c.setDuration(200L);
                tvfVar.c.start();
            }
            if (z) {
                int i = oia.b1;
                if (i < 2) {
                    oia.b1 = i + 2;
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", oia.b1);
                    edit.apply();
                }
                this.R0.f(true);
                pm.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(pm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(t43.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(t43.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(pm.M(140.0f));
                t43 t43Var = t43.f;
                qp8.u(translationY, t43Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-pm.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new etf(this, (byte) 3)).setInterpolator(t43Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(t43.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                t43 t43Var2 = t43.f;
                duration.setInterpolator(t43Var2).setListener(new ij4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(t43Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-pm.M(120.0f)).setListener(new etf(this, (byte) 4)).setDuration(250L).setInterpolator(t43Var2).start();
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
        if (i == ws7.V4) {
            if (this.s0 == 17 && VoIPService.getSharedInstance() != null) {
                this.h0.d.e();
                this.g0.d.e();
                this.f0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == ws7.r4) {
            v(true);
        } else if (i == ws7.F2) {
            this.x0.b();
        } else if (i == ws7.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == ws7.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        mtf mtfVar;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            mtfVar = this;
            ofFloat.addUpdateListener(new ov4(mtfVar, this.i1, this.b1, this.c1, (byte) 2));
            mtfVar.l1.addListener(new etf(mtfVar, (byte) 0));
            mtfVar.l1.setDuration(350L);
            mtfVar.l1.setInterpolator(t43.f);
            mtfVar.l1.start();
        } else {
            mtfVar = this;
        }
        mtfVar.k1 = false;
        mtfVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ftf(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gtf(this), EglBase.CONFIG_PLAIN, new otf());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.J0 && !this.H0) {
            itf itfVar = this.r0;
            if (itfVar != null) {
                itfVar.a(false, false);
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
                            mtf mtfVar = p1;
                            duf.f(mtfVar.b, mtfVar.a, mtfVar.x0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = p1.u0;
                            if (windowInsets != null) {
                                duf.Z = windowInsets.getSystemWindowInsetTop();
                                p1.u0.getSystemWindowInsetBottom();
                            }
                        }
                        if (duf.d() != null) {
                            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                            t43 t43Var = t43.f;
                            duration.setInterpolator(t43Var).start();
                            this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                            this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                            this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                            this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                            this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            duf.W = true;
                            this.H0 = true;
                            ValueAnimator a = a(false);
                            this.O0.d();
                            a.addListener(new etf(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(t43Var);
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
            q4 q4Var = this.i0;
            ValueAnimator valueAnimator = q4Var.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                q4Var.f0 = null;
                q4Var.b0.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.i0.getLocationOnScreen(new int[2]);
        q4 q4Var2 = this.i0;
        ValueAnimator valueAnimator2 = q4Var2.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            q4Var2.f0 = null;
            q4Var2.b0.stop();
        }
        this.n.c(2131230922, -1, -1041108, 1.0f, true, rf6.M0(2131742819, null), false, false);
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
        final int M = pm.M(24.0f);
        final int M2 = pm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                mtf mtfVar = mtf.this;
                mtfVar.i0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                mtfVar.i0.requestLayout();
            }
        });
        q4 q4Var3 = this.i0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(q4Var3, View.SCALE_X, q4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        q4 q4Var4 = this.i0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(q4Var4, View.SCALE_Y, q4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        q4 q4Var5 = this.i0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(q4Var5, View.ALPHA, q4Var5.getAlpha(), this.i0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new j68(this, runnable, (byte) 25));
        animatorSet.start();
        pm.i3(new zsf(this, (byte) 7), 133L);
    }

    public final void j(ewf ewfVar, VoIPService voIPService) {
        if (!this.q0) {
            ewfVar.d(2, false, false);
            ewfVar.setOnBtnClickedListener(null);
            ewfVar.setEnabled(false);
            return;
        }
        ewfVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            ewfVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            ewfVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        ewfVar.setOnBtnClickedListener(new da8(this, voIPService, ewfVar, (byte) 19));
    }

    public final void k(ewf ewfVar, VoIPService voIPService, boolean z) {
        ewfVar.d(1, voIPService.isMicMute(), false);
        wsf wsfVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = wsfVar.j0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            wsfVar.O = f;
            wsfVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = wsfVar.O;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            wsfVar.j0 = ofFloat;
            ofFloat.addUpdateListener(wsfVar.k0);
            wsfVar.j0.setDuration(150L);
            wsfVar.j0.start();
        }
        ewfVar.setOnBtnClickedListener(new ysf(this, (byte) 4));
    }

    public final void l(final ewf ewfVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            ewfVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            ewfVar.d(5, true, false);
        } else {
            ewfVar.d(5, false, false);
            i = 1;
        }
        ewfVar.setEnabled(true);
        ewfVar.setOnBtnClickedListener(new cwf() {
            @Override
            public final void b(dwf dwfVar) {
                if (VoIPService.getSharedInstance() != null) {
                    mtf mtfVar = mtf.this;
                    pm.r(mtfVar.V0);
                    mtfVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(mtfVar.b, false, Integer.valueOf(i));
                    mtfVar.l(ewfVar, voIPService);
                }
            }
        });
    }

    public final void m(ewf ewfVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.q0 && !this.p0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.q0) {
                if (voIPService.isScreencast()) {
                    ewfVar.d(3, false, z);
                } else {
                    ewfVar.d(3, false, z);
                }
            } else {
                ewfVar.d(3, true, z);
            }
            ewfVar.setOnBtnClickedListener(new ysf(this, (byte) 5));
            ewfVar.setEnabled(true);
            return;
        }
        ewfVar.d(3, true, false);
        ewfVar.setOnClickListener(null);
        ewfVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.q0 && !this.p0) {
            z3 = true;
        } else {
            z3 = false;
        }
        jr5 jr5Var = this.H;
        Integer num = null;
        if (z) {
            if (z3) {
                if (jr5Var.getTag() == null) {
                    this.H.animate().setListener(null).cancel();
                    this.H.setVisibility(0);
                    if (!this.F0) {
                        jr5 jr5Var2 = this.H;
                        if (z2) {
                            jr5Var2.setAlpha(0.0f);
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                        } else {
                            jr5Var2.setAlpha(0.0f);
                            this.H.setTranslationY(-pm.M(135.0f));
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                        }
                    } else if (z2) {
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(pm.M(48.0f));
                        this.H.setScaleX(0.1f);
                        this.H.setScaleY(0.1f);
                    }
                }
            } else if (jr5Var.getTag() != null) {
                this.H.animate().setListener(null).cancel();
                this.H.setTranslationY(0.0f);
                this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(t43.f).setListener(new etf(this, (byte) 8)).start();
            }
        } else {
            jr5Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            jr5 jr5Var3 = this.H;
            if (!z3) {
                i = 8;
            }
            jr5Var3.setVisibility(i);
        }
        jr5 jr5Var4 = this.H;
        if (z3) {
            num = 1;
        }
        jr5Var4.setTag(num);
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
        euf.b();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        wvf wvfVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J != null && (wvfVar = this.w) != null) {
            int i2 = wvfVar.c0;
            if ((i2 == 2 || i2 == 3) && this.m1) {
                pm.i3(new y9f(this, i, (byte) 5), 400L);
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
        bf bfVar = new bf(0, null, this.b);
        boolean[] zArr = new boolean[3];
        bfVar.V = rf6.M0(2131742816, null);
        bfVar.X = charSequence;
        bfVar.p0 = rf6.M0(2131747363, null);
        bfVar.q0 = null;
        bfVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) bfVar.d(-(i + 1))) != null) {
                bwe.X(textView, ave.k7, bfVar.m1);
            }
        }
        bfVar.setCanceledOnTouchOutside(true);
        bfVar.setOnDismissListener(new of8(this, (byte) 16));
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
        wsf wsfVar = this.c0;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (wsfVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.D0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.D0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    wsf wsfVar2 = this.c0;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(wsfVar2, View.ALPHA, wsfVar2.getAlpha(), 0.0f));
                    if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                        wsf wsfVar3 = this.c0;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wsfVar3, View.SCALE_X, wsfVar3.getScaleX(), 0.7f);
                        wsf wsfVar4 = this.c0;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(wsfVar4, View.SCALE_Y, wsfVar4.getScaleX(), 0.7f));
                    }
                    this.D0 = animatorSet3;
                    animatorSet3.addListener(new etf(this, (byte) 7));
                    this.D0.setDuration(250L).setInterpolator(t43.f);
                    this.D0.setStartDelay(50L);
                    this.D0.start();
                }
            } else {
                wsfVar.setVisibility(8);
            }
        } else {
            if (wsfVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            wsf wsfVar5 = this.c0;
            if (z) {
                if (wsfVar5.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                wsfVar5.setVisibility(0);
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                wsf wsfVar6 = this.c0;
                if (wsfVar6.H < 0.0f) {
                    wsfVar6.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            wsf wsfVar7 = this.c0;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            wsfVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.e0 = z4;
        }
        this.c0.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mtf.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            zsf zsfVar = this.V0;
            pm.r(zsfVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                pm.i3(zsfVar, 3000L);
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
                    M0 = rf6.M0(2131754727, null);
                } else {
                    M0 = rf6.M0(2131754728, null);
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
                    itf itfVar = new itf(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.r0 = itfVar;
                    WindowInsets windowInsets = this.u0;
                    if (windowInsets != null) {
                        itfVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                Transition duration = new j7((byte) 4).setDuration(250L);
                t43 t43Var = t43.f;
                transitionSet.addTransition(duration.setInterpolator(t43Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(t43Var));
                transitionSet.excludeChildren(kvf.class, true);
                transitionSet.excludeChildren(ewf.class, true);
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
                this.n.c(2131230922, -1, -1041108, 1.0f, true, rf6.M0(2131742819, null), false, z);
                this.n.setOnClickListener(new atf(this, (byte) 0));
            } else {
                znc zncVar = sharedInstance.privateCall;
                if (zncVar != null && zncVar.video && i == 15) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mtf.v(boolean):void");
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
        j51 j51Var = this.O;
        if (i2 != i) {
            pm.Q3(j51Var, i);
        } else {
            j51Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(en2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(en2.p(-16777216, (int) (127.5f * this.I0)));
        jtf jtfVar = this.s;
        if (jtfVar != null) {
            jtfVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mtf.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
