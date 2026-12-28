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
public final class lhf implements VoIPService.StateListener, uv7 {
    public static lhf p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public qu5 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public gjf J;
    public boolean J0;
    public zc K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public u51 O;
    public int P;
    public aif P0;
    public u6f Q;
    public zjf Q0;
    public jhf R;
    public zjf R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public u8 T;
    public fq0 U;
    public boolean U0;
    public f7 V;
    public TextView W;
    public vy0 X;
    public boolean X0;
    public z64 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public jhf b0;
    public float b1;
    public final qzc c;
    public ugf c0;
    public float c1;
    public final qzc d;
    public ugf d0;
    public boolean d1;
    public gkf e;
    public boolean e0;
    public float e1;
    public gkf f;
    public die f0;
    public float f1;
    public jjf g0;
    public int g1;
    public gkf h;
    public jjf h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public kgf m0;
    public boolean m1;
    public khf n;
    public jjf n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public hhf r0;
    public ihf s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public yjf w;
    public float w0;
    public vjf x;
    public ghf x0;
    public akf y;
    public int y0;
    public AccessibilityManager z0;
    public final jgf r = new jgf();
    public final cg0[] Z = new cg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final cp O0 = new cp((int[]) null);
    public final ogb T0 = new ogb(this, (byte) 24);
    public final xgf V0 = new xgf(this, (byte) 12);
    public final xgf W0 = new xgf(this, (byte) 13);
    public float i1 = 1.0f;

    public lhf(int i) {
        this.a = i;
        this.c = gj7.w1(i).b2(Long.valueOf(b6f.h(i).e()));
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
        yv7.e().b(this, yv7.X4);
        yv7.f(i).b(this, yv7.V4);
        yv7.e().b(this, yv7.r4);
        yv7.e().b(this, yv7.F2);
        yv7.e().b(this, yv7.P5);
    }

    public static void h(int[] iArr, int i) {
        lhf lhfVar = p1;
        if (lhfVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    lhfVar.x0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    lhfVar.i(new u0b((byte) 10));
                } else if (!lhfVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    yhf.h(lhfVar.b, new xgf(lhfVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    lhfVar.x0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    lhfVar.t();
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
        lhf lhfVar = p1;
        if (lhfVar != null && lhfVar.x0.getParent() == null) {
            lhf lhfVar2 = p1;
            if (lhfVar2 != null) {
                lhfVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                ghf ghfVar = p1.x0;
                if (ghfVar != null) {
                    ghfVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 == null && !activity.isFinishing()) {
            if (eif.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                lhf lhfVar3 = new lhf(i);
                lhfVar3.b = activity;
                p1 = lhfVar3;
                ghf ghfVar2 = new ghf(activity, !z, lhfVar3);
                p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                p1.getClass();
                ghfVar2.setLockOnScreen(p1.M0);
                lhfVar3.x0 = ghfVar2;
                wgf wgfVar = new wgf(lhfVar3, (byte) 3);
                WeakHashMap weakHashMap = fef.a;
                xdf.i(ghfVar2, wgfVar);
                ((WindowManager) activity.getSystemService("window")).addView(ghfVar2, sjf.a());
                lhfVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                lhfVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                ihf ihfVar = new ihf(lhfVar3, activity);
                ihfVar.setClipToPadding(false);
                ihfVar.setClipChildren(false);
                ihfVar.setBackgroundColor(-16777216);
                lhfVar3.x();
                lhfVar3.s = ihfVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jgf jgfVar = lhfVar3.r;
                lhfVar3.w = new yjf(activity, z2, jgfVar);
                jjf jjfVar = new jjf(activity, false, true, false, false);
                lhfVar3.g0 = jjfVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                jjfVar.d.setScalingType(scalingType);
                lhfVar3.g0.d.setEnableHardwareScaler(true);
                lhfVar3.g0.d.setRotateTextureWithScreen(true);
                lhfVar3.g0.e0 = (byte) 1;
                ihfVar.addView(lhfVar3.w, nqh.c(-1.0f, -1));
                qzc qzcVar = lhfVar3.d;
                vjf vjfVar = new vjf(activity, qzcVar, jgfVar);
                lhfVar3.x = vjfVar;
                ihfVar.addView(vjfVar, nqh.c(-1.0f, -1));
                ?? view = new View(activity);
                if (crh.e(512)) {
                    int i3 = aje.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new yva(0);
                    }
                }
                lhfVar3.y = view;
                ihfVar.addView((View) view, nqh.c(220.0f, -1));
                ihfVar.addView(lhfVar3.g0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new wf0(orientation, new int[]{-14994098, -14328963}).f(yu9.M0(1), new ble(lhfVar3, (byte) 1), 0L);
                ugf ugfVar = new ugf(activity);
                lhfVar3.c0 = ugfVar;
                ugfVar.setDelegate(new wgf(lhfVar3, (byte) 2));
                lhfVar3.c0.d(1.0f, 1.0f);
                lhfVar3.e0 = true;
                jjf jjfVar2 = new jjf(activity, true, false);
                lhfVar3.h0 = jjfVar2;
                jjfVar2.d.setIsCamera(true);
                lhfVar3.h0.d.setUseCameraRotation(true);
                lhfVar3.c0.setOnTapListener(new ygf(lhfVar3, (byte) 1));
                lhfVar3.h0.d.setMirror(true);
                lhfVar3.c0.addView(lhfVar3.h0);
                ugf ugfVar2 = new ugf(activity);
                lhfVar3.d0 = ugfVar2;
                ugfVar2.W = true;
                ugfVar2.c(true, false);
                die dieVar = new die(activity);
                lhfVar3.f0 = dieVar;
                dieVar.setEnableHardwareScaler(true);
                lhfVar3.f0.setIsCamera(false);
                lhfVar3.f0.setFpsReduction(30.0f);
                lhfVar3.f0.setScalingType(scalingType);
                lhfVar3.d0.addView(lhfVar3.f0, nqh.e(-1, -2, 17));
                lhfVar3.d0.setOnTapListener(new ygf(lhfVar3, (byte) 2));
                lhfVar3.d0.setVisibility(8);
                ihfVar.addView(lhfVar3.c0, nqh.c(-2.0f, -2));
                ihfVar.addView(lhfVar3.d0);
                View view2 = new View(activity);
                lhfVar3.k0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, ro2.p(-16777216, 127)}));
                ihfVar.addView(lhfVar3.k0, nqh.e(-1, 160, 80));
                View view3 = new View(activity);
                lhfVar3.l0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{ro2.p(-16777216, 102), 0}));
                ihfVar.addView(lhfVar3.l0, nqh.e(-1, 160, 48));
                jhf jhfVar = new jhf(lhfVar3, activity, (byte) 0);
                lhfVar3.R = jhfVar;
                jhfVar.setOrientation(0);
                lhfVar3.R.setPadding(0, 0, 0, nm.M(30.0f));
                lhfVar3.R.setClipToPadding(false);
                lhfVar3.R.setContentDescription(ki6.M0(2131742747, null));
                lhfVar3.R.setOnClickListener(new ygf(lhfVar3, (byte) 3));
                lhfVar3.T = new u8(activity, jgfVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                lhfVar3.S = frameLayout;
                frameLayout.addView(lhfVar3.T, nqh.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                lhfVar3.S.setVisibility(8);
                lhfVar3.S.setOnClickListener(new ygf(lhfVar3, (byte) 4));
                f7 f7Var = new f7(activity, jgfVar);
                lhfVar3.V = f7Var;
                f7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                lhfVar3.W = textView;
                textView.setText(ki6.M0(2131742936, null));
                lhfVar3.W.setTextSize(1, 15.0f);
                lhfVar3.W.setTypeface(nm.o());
                lhfVar3.W.setTextColor(-1);
                lhfVar3.W.setGravity(17);
                vy0 vy0Var = new vy0((byte) 9, activity, lhfVar3);
                lhfVar3.X = vy0Var;
                vy0Var.setTextSize(1, 15.0f);
                lhfVar3.X.setTextColor(-1);
                lhfVar3.X.setGravity(17);
                lhfVar3.X.setText(ki6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(n6f.k(qzcVar, true), lhfVar3.X.getPaint(), nm.M(300.0f), TextUtils.TruncateAt.END)));
                lhfVar3.V.setVisibility(8);
                lhfVar3.V.addView(lhfVar3.W);
                lhfVar3.V.addView(lhfVar3.X, nqh.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                lhfVar3.V.setPadding(nm.M(18.0f), nm.M(80.0f), nm.M(18.0f), nm.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    cg0 cg0Var = new cg0(activity);
                    cg0[] cg0VarArr = lhfVar3.Z;
                    cg0VarArr[i6] = cg0Var;
                    cg0VarArr[i6].getImageReceiver().V0 = true;
                    jhf jhfVar2 = lhfVar3.R;
                    cg0 cg0Var2 = cg0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    jhfVar2.addView(cg0Var2, nqh.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                jhf jhfVar3 = new jhf(lhfVar3, activity, (byte) 1);
                lhfVar3.b0 = jhfVar3;
                jhfVar3.setOrientation(1);
                lhfVar3.b0.setFocusable(true);
                lhfVar3.b0.setFocusableInTouchMode(true);
                lhfVar3.H = new qu5(activity);
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.p(qzcVar);
                qu5 qu5Var = lhfVar3.H;
                int i7 = lhfVar3.a;
                qu5Var.b.m(yt5.m(i7, 0, qzcVar), null, sd0Var, qzcVar);
                lhfVar3.H.setRoundRadius(nm.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                lhfVar3.I = textView2;
                textView2.setTextSize(1, 28.0f);
                lhfVar3.I.setText(nz3.m(hx2.m(0, qzcVar.first_name, qzcVar.last_name), lhfVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
                lhfVar3.I.setMaxLines(2);
                lhfVar3.I.setEllipsize(TextUtils.TruncateAt.END);
                lhfVar3.I.setTextColor(-1);
                lhfVar3.I.setGravity(1);
                lhfVar3.I.setImportantForAccessibility(2);
                lhfVar3.b0.addView(lhfVar3.I, nqh.t(-2, -2, 1, 8, 0, 8, 6));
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
                pw8 pw8Var = new pw8(frameLayout2, activity, jgfVar);
                pw8Var.setTextSize(1, 15.0f);
                pw8Var.setTextColor(-1);
                pw8Var.setGravity(1);
                pw8Var.setPadding(nm.M(12.0f), nm.M(2.0f), nm.M(12.0f), nm.M(2.0f));
                pw8Var.setText(ki6.M0(2131742662, null));
                frameLayout3.addView(pw8Var, nqh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, nqh.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, nqh.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131742698, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new rgf(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                kjf kjfVar = new kjf(activity);
                frameLayout2.d = kjfVar;
                frameLayout2.addView(kjfVar, nqh.c(-2.0f, -1));
                lhfVar3.J = frameLayout2;
                WeakHashMap weakHashMap2 = fef.a;
                frameLayout2.setImportantForAccessibility(4);
                lhfVar3.b0.addView(lhfVar3.J, nqh.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    zc zcVar = new zc(activity, (byte) 10);
                    lhfVar3.K = zcVar;
                    long j = sharedState.getUser().id;
                    ArrayList<d1c> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    he0 he0Var = (he0) zcVar.b;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            zcVar.setVisibility(8);
                            lhfVar3.b0.addView(lhfVar3.K, nqh.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                        he0Var.j(i11, i7, gj7.w1(i7).f2(fj3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    he0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && fj3.n(groupParticipants.get(0).peer) == j2))) {
                        zcVar.setVisibility(8);
                    } else {
                        zcVar.d = new qfe(ki6.H(',', "Participants", max), 14.0f, nm.o());
                        zcVar.setVisibility(0);
                        zcVar.invalidate();
                    }
                    lhfVar3.b0.addView(lhfVar3.K, nqh.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                lhfVar3.b0.setClipChildren(false);
                lhfVar3.b0.setClipToPadding(false);
                lhfVar3.b0.setPadding(0, 0, 0, nm.M(15.0f));
                lhfVar3.Y = new z64(activity);
                lhfVar3.U = new fq0(activity, jgfVar);
                lhfVar3.Y.setAlpha(0.0f);
                lhfVar3.U.setVisibility(8);
                ihfVar.addView(lhfVar3.H, nqh.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                ihfVar.addView(lhfVar3.b0, nqh.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                ihfVar.addView(lhfVar3.S, nqh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                ihfVar.addView(lhfVar3.V, nqh.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                ihfVar.addView(lhfVar3.R, nqh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                ihfVar.addView(lhfVar3.Y, nqh.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                ihfVar.addView(lhfVar3.U, nqh.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                lhfVar3.m0 = new kgf(activity);
                lhfVar3.e = new gkf(activity, jgfVar);
                lhfVar3.f = new gkf(activity, jgfVar);
                lhfVar3.h = new gkf(activity, jgfVar);
                lhfVar3.n = new mjf(activity, 52.0f);
                lhfVar3.e.setTranslationY(nm.M(100.0f));
                lhfVar3.e.setScaleX(0.0f);
                lhfVar3.e.setScaleY(0.0f);
                lhfVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                lhfVar3.f.setTranslationY(nm.M(100.0f));
                lhfVar3.f.setScaleX(0.0f);
                lhfVar3.f.setScaleY(0.0f);
                lhfVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                lhfVar3.h.setTranslationY(nm.M(100.0f));
                lhfVar3.h.setScaleX(0.0f);
                lhfVar3.h.setScaleY(0.0f);
                lhfVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                lhfVar3.n.setTranslationY(nm.M(100.0f));
                lhfVar3.n.setScaleX(0.0f);
                lhfVar3.n.setScaleY(0.0f);
                lhfVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                lhfVar3.m0.addView(lhfVar3.e);
                lhfVar3.m0.addView(lhfVar3.f);
                lhfVar3.m0.addView(lhfVar3.h);
                lhfVar3.m0.addView(lhfVar3.n);
                o4 o4Var = new o4(activity);
                lhfVar3.i0 = o4Var;
                o4Var.setListener(new afe(lhfVar3, (byte) 5));
                lhfVar3.i0.setScaleX(1.15f);
                lhfVar3.i0.setScaleY(1.15f);
                ihfVar.addView(lhfVar3.m0, nqh.e(-1, -2, 80));
                if (nm.S1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                ihfVar.addView(lhfVar3.i0, nqh.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                lhfVar3.M = imageView;
                imageView.setBackground(aje.d0(ro2.p(-1, 76), 1, -1));
                lhfVar3.M.setImageResource(2131232060);
                lhfVar3.M.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                ihfVar.addView(lhfVar3.M, nqh.e(56, 56, 53));
                cxh.a(lhfVar3.M);
                ImageView imageView2 = new ImageView(activity);
                lhfVar3.L = imageView2;
                imageView2.setBackground(aje.d0(ro2.p(-1, 76), 1, -1));
                lhfVar3.L.setImageResource(2131232095);
                lhfVar3.L.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                lhfVar3.L.setContentDescription(ki6.M0(2131753710, null));
                ihfVar.addView(lhfVar3.L, nqh.e(56, 56, 51));
                cxh.a(lhfVar3.L);
                u51 u51Var = new u51(activity, (byte) 6);
                lhfVar3.O = u51Var;
                u51Var.setContentDescription(ki6.M0(2131742684, null));
                lhfVar3.O.setBackground(aje.d0(ro2.p(-1, 76), 1, -1));
                lhfVar3.O.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
                ihfVar.addView(lhfVar3.O, nqh.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                lhfVar3.O.setAlpha(0.0f);
                lhfVar3.O.setOnClickListener(new ygf(lhfVar3, (byte) 5));
                lhfVar3.L.setOnClickListener(new ygf(lhfVar3, (byte) 6));
                lhfVar3.M.setOnClickListener(new lde(lhfVar3, activity, (byte) 16));
                if (lhfVar3.x0.b) {
                    lhfVar3.L.setVisibility(8);
                    lhfVar3.M.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = jgfVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(nm.M(14.0f));
                lhfVar3.P0 = linearLayout;
                linearLayout.setGravity(80);
                lhfVar3.P0.setOnViewsUpdated(new xgf(lhfVar3, (byte) 5));
                ihfVar.addView(lhfVar3.P0, nqh.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                zjf zjfVar = new zjf(activity, 3, jgfVar, true);
                zjfVar.r(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                zjfVar.O = alignment;
                zjfVar.d = -1L;
                zjfVar.u0 = new xgf(lhfVar3, (byte) 6);
                zjfVar.a0 = true;
                zjfVar.h = nm.M(320.0f);
                zjfVar.e = true;
                zjfVar.o(10.0f, 6.0f, 10.0f, 6.0f);
                zjfVar.s(8.0f);
                lhfVar3.Q0 = zjfVar;
                zjfVar.v(ki6.M0(2131743703, null));
                ihfVar.addView(lhfVar3.Q0, nqh.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                zjf zjfVar2 = new zjf(activity, 1, jgfVar, false);
                zjfVar2.r(true);
                zjfVar2.O = alignment;
                zjfVar2.d = 4000L;
                zjfVar2.a0 = true;
                zjfVar2.h = nm.M(320.0f);
                zjfVar2.e = true;
                zjfVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
                zjfVar2.s(8.0f);
                lhfVar3.R0 = zjfVar2;
                zjfVar2.v(ki6.M0(2131742747, null));
                ihfVar.addView(lhfVar3.R0, nqh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                lhfVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!lhfVar3.X0) {
                        wic wicVar = sharedInstance.privateCall;
                        if (wicVar != null && wicVar.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        lhfVar3.X0 = z3;
                    }
                    lhfVar3.f();
                }
                ghfVar2.addView(ihfVar);
                if (z) {
                    lhfVar3.I0 = 0.0f;
                    lhfVar3.L0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        lhfVar3.g0.setStub(eif.d().s);
                        lhfVar3.h0.setStub(eif.d().r);
                    }
                    lhfVar3.x0.setAlpha(0.0f);
                    lhfVar3.y();
                    lhfVar3.H0 = true;
                    eif.W = true;
                    if (eif.Y == null) {
                        lhfVar3.O0.d();
                        nm.i3(new xgf(lhfVar3, (byte) 11), 32L);
                    } else {
                        eif.X.getClass();
                        throw null;
                    }
                } else {
                    lhfVar3.I0 = 1.0f;
                    lhfVar3.x();
                }
                fif.c();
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
        float f9 = eif.d().d.x + eif.d().I;
        float f10 = eif.d().d.y + eif.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        eif.X.getClass();
        final float measuredWidth2 = f9 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        ugf ugfVar = this.c0;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = ugfVar.getMeasuredWidth();
            if (this.q0 && measuredWidth3 != 0) {
                f7 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = mq1.f(eif.d().f, 0.25f, 0.4f, (eif.d().f * 0.25f) + (f9 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f7)) / 2.0f))) - nm.M(4.0f);
                f8 = mq1.f(eif.d().h, 0.25f, 0.4f, (eif.d().h * 0.25f) + (f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f7)) / 2.0f))) - nm.M(4.0f);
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
            measuredWidth = f9 - ((ugfVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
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
            eif.X.getClass();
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
                lhf lhfVar = lhf.this;
                lhfVar.I0 = f15;
                lhfVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    lhfVar.c0.setScaleX(f16);
                    lhfVar.c0.setScaleY(f16);
                    lhfVar.c0.setTranslationX((f13 * floatValue) + (x * f15));
                    lhfVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    lhfVar.c0.setCornerRadius((M * floatValue) + (f2 * f15));
                    lhfVar.c0.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                lhfVar.g0.setScaleX(f17);
                lhfVar.g0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                lhfVar.g0.setTranslationX(f19);
                lhfVar.g0.setTranslationY(f20);
                lhfVar.g0.setRoundCorners(((nm.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!lhfVar.c0.T) {
                    lhfVar.h0.d(false, floatValue);
                }
                lhfVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        yv7.e().n(this, yv7.X4);
        yv7.f(this.a).n(this, yv7.V4);
        yv7.e().n(this, yv7.r4);
        yv7.e().n(this, yv7.F2);
        yv7.e().n(this, yv7.P5);
        u6f u6fVar = this.Q;
        if (u6fVar != null) {
            u6fVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            vjf vjfVar = this.x;
            if (vjfVar.O && z != vjfVar.I) {
                vjfVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                vjfVar.c = ofFloat;
                ofFloat.addUpdateListener(new ujf(vjfVar, (byte) 1));
                vjfVar.c.setInterpolator(h63.f);
                vjfVar.c.setDuration(200L);
                vjfVar.c.start();
            }
            if (z) {
                int i = fna.b1;
                if (i < 2) {
                    fna.b1 = i + 2;
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", fna.b1);
                    edit.apply();
                }
                this.R0.f(true);
                nm.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(nm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(h63.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(h63.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(nm.M(140.0f));
                h63 h63Var = h63.f;
                vs8.u(translationY, h63Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-nm.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new chf(this, (byte) 3)).setInterpolator(h63Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(h63.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                h63 h63Var2 = h63.f;
                duration.setInterpolator(h63Var2).setListener(new vl4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(h63Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-nm.M(120.0f)).setListener(new chf(this, (byte) 4)).setDuration(250L).setInterpolator(h63Var2).start();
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
        if (i == yv7.V4) {
            if (this.s0 == 17 && VoIPService.getSharedInstance() != null) {
                this.h0.d.e();
                this.g0.d.e();
                this.f0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == yv7.r4) {
            v(true);
        } else if (i == yv7.F2) {
            this.x0.b();
        } else if (i == yv7.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == yv7.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        lhf lhfVar;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            lhfVar = this;
            ofFloat.addUpdateListener(new dy4(lhfVar, this.i1, this.b1, this.c1, (byte) 2));
            lhfVar.l1.addListener(new chf(lhfVar, (byte) 0));
            lhfVar.l1.setDuration(350L);
            lhfVar.l1.setInterpolator(h63.f);
            lhfVar.l1.start();
        } else {
            lhfVar = this;
        }
        lhfVar.k1 = false;
        lhfVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new dhf(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new fhf(this), EglBase.CONFIG_PLAIN, new nhf());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.J0 && !this.H0) {
            hhf hhfVar = this.r0;
            if (hhfVar != null) {
                hhfVar.a(false, false);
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
                            lhf lhfVar = p1;
                            eif.f(lhfVar.b, lhfVar.a, lhfVar.x0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = p1.u0;
                            if (windowInsets != null) {
                                eif.Z = windowInsets.getSystemWindowInsetTop();
                                p1.u0.getSystemWindowInsetBottom();
                            }
                        }
                        if (eif.d() != null) {
                            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                            h63 h63Var = h63.f;
                            duration.setInterpolator(h63Var).start();
                            this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                            this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                            this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                            this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                            this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                            this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                            this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                            this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                            this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                            eif.W = true;
                            this.H0 = true;
                            ValueAnimator a = a(false);
                            this.O0.d();
                            a.addListener(new chf(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(h63Var);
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
        this.n.c(2131230922, -1, -1041108, 1.0f, true, ki6.M0(2131742856, null), false, false);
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
                lhf lhfVar = lhf.this;
                lhfVar.i0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                lhfVar.i0.requestLayout();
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
        animatorSet.addListener(new e98(this, runnable, (byte) 25));
        animatorSet.start();
        nm.i3(new xgf(this, (byte) 7), 133L);
    }

    public final void j(gkf gkfVar, VoIPService voIPService) {
        if (!this.q0) {
            gkfVar.d(2, false, false);
            gkfVar.setOnBtnClickedListener(null);
            gkfVar.setEnabled(false);
            return;
        }
        gkfVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            gkfVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            gkfVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        gkfVar.setOnBtnClickedListener(new bd8(this, voIPService, gkfVar, (byte) 19));
    }

    public final void k(gkf gkfVar, VoIPService voIPService, boolean z) {
        gkfVar.d(1, voIPService.isMicMute(), false);
        ugf ugfVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = ugfVar.j0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            ugfVar.O = f;
            ugfVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = ugfVar.O;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ugfVar.j0 = ofFloat;
            ofFloat.addUpdateListener(ugfVar.k0);
            ugfVar.j0.setDuration(150L);
            ugfVar.j0.start();
        }
        gkfVar.setOnBtnClickedListener(new wgf(this, (byte) 4));
    }

    public final void l(final gkf gkfVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            gkfVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            gkfVar.d(5, true, false);
        } else {
            gkfVar.d(5, false, false);
            i = 1;
        }
        gkfVar.setEnabled(true);
        gkfVar.setOnBtnClickedListener(new ekf() {
            @Override
            public final void b(fkf fkfVar) {
                if (VoIPService.getSharedInstance() != null) {
                    lhf lhfVar = lhf.this;
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(lhfVar.b, false, Integer.valueOf(i));
                    lhfVar.l(gkfVar, voIPService);
                }
            }
        });
    }

    public final void m(gkf gkfVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.q0 && !this.p0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.q0) {
                if (voIPService.isScreencast()) {
                    gkfVar.d(3, false, z);
                } else {
                    gkfVar.d(3, false, z);
                }
            } else {
                gkfVar.d(3, true, z);
            }
            gkfVar.setOnBtnClickedListener(new wgf(this, (byte) 5));
            gkfVar.setEnabled(true);
            return;
        }
        gkfVar.d(3, true, false);
        gkfVar.setOnClickListener(null);
        gkfVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.q0 && !this.p0) {
            z3 = true;
        } else {
            z3 = false;
        }
        qu5 qu5Var = this.H;
        Integer num = null;
        if (z) {
            if (z3) {
                if (qu5Var.getTag() == null) {
                    this.H.animate().setListener(null).cancel();
                    this.H.setVisibility(0);
                    if (!this.F0) {
                        qu5 qu5Var2 = this.H;
                        if (z2) {
                            qu5Var2.setAlpha(0.0f);
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(h63.f).start();
                        } else {
                            qu5Var2.setAlpha(0.0f);
                            this.H.setTranslationY(-nm.M(135.0f));
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(h63.f).start();
                        }
                    } else if (z2) {
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(nm.M(48.0f));
                        this.H.setScaleX(0.1f);
                        this.H.setScaleY(0.1f);
                    }
                }
            } else if (qu5Var.getTag() != null) {
                this.H.animate().setListener(null).cancel();
                this.H.setTranslationY(0.0f);
                this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(h63.f).setListener(new chf(this, (byte) 8)).start();
            }
        } else {
            qu5Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            qu5 qu5Var3 = this.H;
            if (!z3) {
                i = 8;
            }
            qu5Var3.setVisibility(i);
        }
        qu5 qu5Var4 = this.H;
        if (z3) {
            num = 1;
        }
        qu5Var4.setTag(num);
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
        fif.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        yjf yjfVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J != null && (yjfVar = this.w) != null) {
            int i2 = yjfVar.c0;
            if ((i2 == 2 || i2 == 3) && this.m1) {
                nm.i3(new u7f(this, i, (byte) 2), 400L);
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
        zeVar.V = ki6.M0(2131742853, null);
        zeVar.X = charSequence;
        zeVar.p0 = ki6.M0(2131747396, null);
        zeVar.q0 = null;
        zeVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) zeVar.d(-(i + 1))) != null) {
                cke.X(textView, aje.k7, zeVar.m1);
            }
        }
        zeVar.setCanceledOnTouchOutside(true);
        zeVar.setOnDismissListener(new ri8(this, (byte) 16));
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
        ugf ugfVar = this.c0;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (ugfVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.D0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.D0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    ugf ugfVar2 = this.c0;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(ugfVar2, View.ALPHA, ugfVar2.getAlpha(), 0.0f));
                    if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                        ugf ugfVar3 = this.c0;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ugfVar3, View.SCALE_X, ugfVar3.getScaleX(), 0.7f);
                        ugf ugfVar4 = this.c0;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(ugfVar4, View.SCALE_Y, ugfVar4.getScaleX(), 0.7f));
                    }
                    this.D0 = animatorSet3;
                    animatorSet3.addListener(new chf(this, (byte) 7));
                    this.D0.setDuration(250L).setInterpolator(h63.f);
                    this.D0.setStartDelay(50L);
                    this.D0.start();
                }
            } else {
                ugfVar.setVisibility(8);
            }
        } else {
            if (ugfVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            ugf ugfVar5 = this.c0;
            if (z) {
                if (ugfVar5.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                ugfVar5.setVisibility(0);
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                ugf ugfVar6 = this.c0;
                if (ugfVar6.H < 0.0f) {
                    ugfVar6.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            ugf ugfVar7 = this.c0;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            ugfVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.e0 = z4;
        }
        this.c0.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lhf.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            xgf xgfVar = this.V0;
            nm.r(xgfVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                nm.i3(xgfVar, 3000L);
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
                    M0 = ki6.M0(2131754727, null);
                } else {
                    M0 = ki6.M0(2131754728, null);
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
                    hhf hhfVar = new hhf(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.r0 = hhfVar;
                    WindowInsets windowInsets = this.u0;
                    if (windowInsets != null) {
                        hhfVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                h63 h63Var = h63.f;
                transitionSet.addTransition(duration.setInterpolator(h63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(h63Var));
                transitionSet.excludeChildren(mjf.class, true);
                transitionSet.excludeChildren(gkf.class, true);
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
                this.n.c(2131230922, -1, -1041108, 1.0f, true, ki6.M0(2131742856, null), false, z);
                this.n.setOnClickListener(new ygf(this, (byte) 0));
            } else {
                wic wicVar = sharedInstance.privateCall;
                if (wicVar != null && wicVar.video && i == 15) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lhf.v(boolean):void");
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
        u51 u51Var = this.O;
        if (i2 != i) {
            nm.Q3(u51Var, i);
        } else {
            u51Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(ro2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(ro2.p(-16777216, (int) (127.5f * this.I0)));
        ihf ihfVar = this.s;
        if (ihfVar != null) {
            ihfVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lhf.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
