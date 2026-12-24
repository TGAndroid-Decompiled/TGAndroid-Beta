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
public final class r7d implements VoIPService.StateListener, f38 {
    public static r7d p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public o06 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public n9d J;
    public boolean J0;
    public q7d K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public d71 O;
    public int P;
    public f8d P0;
    public bxc Q;
    public had Q0;
    public z8c R;
    public had R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public ir0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public a01 X;
    public boolean X0;
    public va4 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public n7d b0;
    public float b1;
    public final TLRPC.User c;
    public z6d c0;
    public float c1;
    public final TLRPC.User d;
    public z6d d0;
    public boolean d1;
    public oad e;
    public boolean e0;
    public float e1;
    public oad f;
    public n7c f0;
    public float f1;
    public r9d g0;
    public int g1;
    public oad h;
    public r9d h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public p6d m0;
    public boolean m1;
    public o7d n;
    public r9d n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public l7d r0;
    public m7d s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public gad w;
    public float w0;
    public dad x;
    public k7d x0;
    public iad y;
    public int y0;
    public AccessibilityManager z0;
    public final o6d r = new o6d();
    public final yg0[] Z = new yg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final rp O0 = new rp((int[]) null);
    public final usb T0 = new usb(this, (byte) 23);
    public final c7d V0 = new c7d(this, (byte) 12);
    public final c7d W0 = new c7d(this, (byte) 13);
    public float i1 = 1.0f;

    public r7d(int i) {
        this.a = i;
        this.c = pq7.v1(i).a2(Long.valueOf(hwc.h(i).e()));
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
        j38.e().b(this, j38.X4);
        j38.f(i).b(this, j38.V4);
        j38.e().b(this, j38.r4);
        j38.e().b(this, j38.F2);
        j38.e().b(this, j38.P5);
    }

    public static void h(int[] iArr, int i) {
        r7d r7dVar = p1;
        if (r7dVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    r7dVar.x0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    r7dVar.i(new ccb((byte) 11));
                } else if (!r7dVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    d8d.h(r7dVar.b, new c7d(r7dVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    r7dVar.x0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    r7dVar.t();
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
        r7d r7dVar = p1;
        if (r7dVar != null && r7dVar.x0.getParent() == null) {
            r7d r7dVar2 = p1;
            if (r7dVar2 != null) {
                r7dVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                k7d k7dVar = p1.x0;
                if (k7dVar != null) {
                    k7dVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 == null && !activity.isFinishing()) {
            if (k8d.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                r7d r7dVar3 = new r7d(i);
                r7dVar3.b = activity;
                p1 = r7dVar3;
                k7d k7dVar2 = new k7d(activity, !z, r7dVar3);
                p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                p1.getClass();
                k7dVar2.setLockOnScreen(p1.M0);
                r7dVar3.x0 = k7dVar2;
                b7d b7dVar = new b7d(r7dVar3, (byte) 3);
                WeakHashMap weakHashMap = m4d.a;
                e4d.i(k7dVar2, b7dVar);
                ((WindowManager) activity.getSystemService("window")).addView(k7dVar2, aad.a());
                r7dVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                r7dVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                m7d m7dVar = new m7d(r7dVar3, activity);
                m7dVar.setClipToPadding(false);
                m7dVar.setClipChildren(false);
                m7dVar.setBackgroundColor(-16777216);
                r7dVar3.x();
                r7dVar3.s = m7dVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o6d o6dVar = r7dVar3.r;
                r7dVar3.w = new gad(activity, z2, o6dVar);
                r9d r9dVar = new r9d(activity, false, true, false, false);
                r7dVar3.g0 = r9dVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                r9dVar.d.setScalingType(scalingType);
                r7dVar3.g0.d.setEnableHardwareScaler(true);
                r7dVar3.g0.d.setRotateTextureWithScreen(true);
                r7dVar3.g0.e0 = (byte) 1;
                m7dVar.addView(r7dVar3.w, mgf.c(-1.0f, -1));
                TLRPC.User user = r7dVar3.d;
                dad dadVar = new dad(activity, user, o6dVar);
                r7dVar3.x = dadVar;
                m7dVar.addView(dadVar, mgf.c(-1.0f, -1));
                ?? view = new View(activity);
                if (ol6.e(512)) {
                    int i3 = l8c.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new h7b(0);
                    }
                }
                r7dVar3.y = view;
                m7dVar.addView((View) view, mgf.c(220.0f, -1));
                m7dVar.addView(r7dVar3.g0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new sg0(orientation, new int[]{-14994098, -14328963}).f(fxd.b1(1), new qac(r7dVar3, (byte) 1), 0L);
                z6d z6dVar = new z6d(activity);
                r7dVar3.c0 = z6dVar;
                z6dVar.setDelegate(new b7d(r7dVar3, (byte) 2));
                r7dVar3.c0.d(1.0f, 1.0f);
                r7dVar3.e0 = true;
                r9d r9dVar2 = new r9d(activity, true, false);
                r7dVar3.h0 = r9dVar2;
                r9dVar2.d.setIsCamera(true);
                r7dVar3.h0.d.setUseCameraRotation(true);
                r7dVar3.c0.setOnTapListener(new d7d(r7dVar3, (byte) 1));
                r7dVar3.h0.d.setMirror(true);
                r7dVar3.c0.addView(r7dVar3.h0);
                z6d z6dVar2 = new z6d(activity);
                r7dVar3.d0 = z6dVar2;
                z6dVar2.W = true;
                z6dVar2.c(true, false);
                n7c n7cVar = new n7c(activity);
                r7dVar3.f0 = n7cVar;
                n7cVar.setEnableHardwareScaler(true);
                r7dVar3.f0.setIsCamera(false);
                r7dVar3.f0.setFpsReduction(30.0f);
                r7dVar3.f0.setScalingType(scalingType);
                r7dVar3.d0.addView(r7dVar3.f0, mgf.e(-1, -2, 17));
                r7dVar3.d0.setOnTapListener(new d7d(r7dVar3, (byte) 2));
                r7dVar3.d0.setVisibility(8);
                m7dVar.addView(r7dVar3.c0, mgf.c(-2.0f, -2));
                m7dVar.addView(r7dVar3.d0);
                View view2 = new View(activity);
                r7dVar3.k0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, or2.p(-16777216, 127)}));
                m7dVar.addView(r7dVar3.k0, mgf.e(-1, 160, 80));
                View view3 = new View(activity);
                r7dVar3.l0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{or2.p(-16777216, 102), 0}));
                m7dVar.addView(r7dVar3.l0, mgf.e(-1, 160, 48));
                z8c z8cVar = new z8c((byte) 22, activity, r7dVar3);
                r7dVar3.R = z8cVar;
                z8cVar.setOrientation(0);
                r7dVar3.R.setPadding(0, 0, 0, cn.M(30.0f));
                r7dVar3.R.setClipToPadding(false);
                r7dVar3.R.setContentDescription(xo6.M0(2131742744, null));
                r7dVar3.R.setOnClickListener(new d7d(r7dVar3, (byte) 3));
                r7dVar3.T = new w8(activity, o6dVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                r7dVar3.S = frameLayout;
                frameLayout.addView(r7dVar3.T, mgf.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                r7dVar3.S.setVisibility(8);
                r7dVar3.S.setOnClickListener(new d7d(r7dVar3, (byte) 4));
                h7 h7Var = new h7(activity, o6dVar);
                r7dVar3.V = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                r7dVar3.W = textView;
                textView.setText(xo6.M0(2131742933, null));
                r7dVar3.W.setTextSize(1, 15.0f);
                r7dVar3.W.setTypeface(cn.o());
                r7dVar3.W.setTextColor(-1);
                r7dVar3.W.setGravity(17);
                a01 a01Var = new a01((byte) 9, activity, r7dVar3);
                r7dVar3.X = a01Var;
                a01Var.setTextSize(1, 15.0f);
                r7dVar3.X.setTextColor(-1);
                r7dVar3.X.setGravity(17);
                r7dVar3.X.setText(xo6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(uwc.k(user, true), r7dVar3.X.getPaint(), cn.M(300.0f), TextUtils.TruncateAt.END)));
                r7dVar3.V.setVisibility(8);
                r7dVar3.V.addView(r7dVar3.W);
                r7dVar3.V.addView(r7dVar3.X, mgf.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                r7dVar3.V.setPadding(cn.M(18.0f), cn.M(80.0f), cn.M(18.0f), cn.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    yg0 yg0Var = new yg0(activity);
                    yg0[] yg0VarArr = r7dVar3.Z;
                    yg0VarArr[i6] = yg0Var;
                    yg0VarArr[i6].getImageReceiver().V0 = true;
                    z8c z8cVar2 = r7dVar3.R;
                    yg0 yg0Var2 = yg0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    z8cVar2.addView(yg0Var2, mgf.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                n7d n7dVar = new n7d(r7dVar3, activity);
                r7dVar3.b0 = n7dVar;
                n7dVar.setOrientation(1);
                r7dVar3.b0.setFocusable(true);
                r7dVar3.b0.setFocusableInTouchMode(true);
                r7dVar3.H = new o06(activity);
                le0 le0Var = new le0((h8c) null);
                le0Var.q(user);
                o06 o06Var = r7dVar3.H;
                int i7 = r7dVar3.a;
                o06Var.b.m(xz5.m(i7, 0, user), null, le0Var, user);
                r7dVar3.H.setRoundRadius(cn.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                r7dVar3.I = textView2;
                textView2.setTextSize(1, 28.0f);
                r7dVar3.I.setText(u24.m(j03.m(0, user.first_name, user.last_name), r7dVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
                r7dVar3.I.setMaxLines(2);
                r7dVar3.I.setEllipsize(TextUtils.TruncateAt.END);
                r7dVar3.I.setTextColor(-1);
                r7dVar3.I.setGravity(1);
                r7dVar3.I.setImportantForAccessibility(2);
                r7dVar3.b0.addView(r7dVar3.I, mgf.t(-2, -2, 1, 8, 0, 8, 6));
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
                h59 h59Var = new h59(frameLayout2, activity, o6dVar);
                h59Var.setTextSize(1, 15.0f);
                h59Var.setTextColor(-1);
                h59Var.setGravity(1);
                h59Var.setPadding(cn.M(12.0f), cn.M(2.0f), cn.M(12.0f), cn.M(2.0f));
                h59Var.setText(xo6.M0(2131742659, null));
                frameLayout3.addView(h59Var, mgf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, mgf.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, mgf.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131742695, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new w6d(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                s9d s9dVar = new s9d(activity);
                frameLayout2.d = s9dVar;
                frameLayout2.addView(s9dVar, mgf.c(-2.0f, -1));
                r7dVar3.J = frameLayout2;
                WeakHashMap weakHashMap2 = m4d.a;
                frameLayout2.setImportantForAccessibility(4);
                r7dVar3.b0.addView(r7dVar3.J, mgf.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    q7d q7dVar = new q7d(activity);
                    r7dVar3.K = q7dVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            q7dVar.setVisibility(8);
                            r7dVar3.b0.addView(r7dVar3.K, mgf.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    cf0 cf0Var = q7dVar.b;
                    cf0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        cf0Var.j(i11, i7, pq7.v1(i7).e2(km3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    cf0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && km3.n(groupParticipants.get(0).peer) == j2))) {
                        q7dVar.setVisibility(8);
                    } else {
                        q7dVar.c = new z4c(xo6.H(',', "Participants", max), 14.0f, cn.o());
                        q7dVar.setVisibility(0);
                        q7dVar.invalidate();
                    }
                    r7dVar3.b0.addView(r7dVar3.K, mgf.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                r7dVar3.b0.setClipChildren(false);
                r7dVar3.b0.setClipToPadding(false);
                r7dVar3.b0.setPadding(0, 0, 0, cn.M(15.0f));
                r7dVar3.Y = new va4(activity);
                r7dVar3.U = new ir0(activity, o6dVar);
                r7dVar3.Y.setAlpha(0.0f);
                r7dVar3.U.setVisibility(8);
                m7dVar.addView(r7dVar3.H, mgf.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                m7dVar.addView(r7dVar3.b0, mgf.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                m7dVar.addView(r7dVar3.S, mgf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                m7dVar.addView(r7dVar3.V, mgf.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                m7dVar.addView(r7dVar3.R, mgf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                m7dVar.addView(r7dVar3.Y, mgf.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                m7dVar.addView(r7dVar3.U, mgf.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                r7dVar3.m0 = new p6d(activity);
                r7dVar3.e = new oad(activity, o6dVar);
                r7dVar3.f = new oad(activity, o6dVar);
                r7dVar3.h = new oad(activity, o6dVar);
                r7dVar3.n = new u9d(activity, 52.0f);
                r7dVar3.e.setTranslationY(cn.M(100.0f));
                r7dVar3.e.setScaleX(0.0f);
                r7dVar3.e.setScaleY(0.0f);
                r7dVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                r7dVar3.f.setTranslationY(cn.M(100.0f));
                r7dVar3.f.setScaleX(0.0f);
                r7dVar3.f.setScaleY(0.0f);
                r7dVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                r7dVar3.h.setTranslationY(cn.M(100.0f));
                r7dVar3.h.setScaleX(0.0f);
                r7dVar3.h.setScaleY(0.0f);
                r7dVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                r7dVar3.n.setTranslationY(cn.M(100.0f));
                r7dVar3.n.setScaleX(0.0f);
                r7dVar3.n.setScaleY(0.0f);
                r7dVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                r7dVar3.m0.addView(r7dVar3.e);
                r7dVar3.m0.addView(r7dVar3.f);
                r7dVar3.m0.addView(r7dVar3.h);
                r7dVar3.m0.addView(r7dVar3.n);
                o4 o4Var = new o4(activity);
                r7dVar3.i0 = o4Var;
                o4Var.setListener(new p7d(r7dVar3));
                r7dVar3.i0.setScaleX(1.15f);
                r7dVar3.i0.setScaleY(1.15f);
                m7dVar.addView(r7dVar3.m0, mgf.e(-1, -2, 80));
                if (cn.S1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                m7dVar.addView(r7dVar3.i0, mgf.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                r7dVar3.M = imageView;
                imageView.setBackground(l8c.d0(or2.p(-1, 76), 1, -1));
                r7dVar3.M.setImageResource(2131232060);
                r7dVar3.M.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                m7dVar.addView(r7dVar3.M, mgf.e(56, 56, 53));
                anf.a(r7dVar3.M);
                ImageView imageView2 = new ImageView(activity);
                r7dVar3.L = imageView2;
                imageView2.setBackground(l8c.d0(or2.p(-1, 76), 1, -1));
                r7dVar3.L.setImageResource(2131232095);
                r7dVar3.L.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                r7dVar3.L.setContentDescription(xo6.M0(2131753710, null));
                m7dVar.addView(r7dVar3.L, mgf.e(56, 56, 51));
                anf.a(r7dVar3.L);
                d71 d71Var = new d71(activity, (byte) 6);
                r7dVar3.O = d71Var;
                d71Var.setContentDescription(xo6.M0(2131742681, null));
                r7dVar3.O.setBackground(l8c.d0(or2.p(-1, 76), 1, -1));
                r7dVar3.O.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
                m7dVar.addView(r7dVar3.O, mgf.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                r7dVar3.O.setAlpha(0.0f);
                r7dVar3.O.setOnClickListener(new d7d(r7dVar3, (byte) 5));
                r7dVar3.L.setOnClickListener(new d7d(r7dVar3, (byte) 6));
                r7dVar3.M.setOnClickListener(new o2c(r7dVar3, activity, (byte) 16));
                if (r7dVar3.x0.b) {
                    r7dVar3.L.setVisibility(8);
                    r7dVar3.M.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = o6dVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(cn.M(14.0f));
                r7dVar3.P0 = linearLayout;
                linearLayout.setGravity(80);
                r7dVar3.P0.setOnViewsUpdated(new c7d(r7dVar3, (byte) 5));
                m7dVar.addView(r7dVar3.P0, mgf.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                had hadVar = new had(activity, 3, o6dVar, true);
                hadVar.r(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                hadVar.O = alignment;
                hadVar.d = -1L;
                hadVar.u0 = new c7d(r7dVar3, (byte) 6);
                hadVar.a0 = true;
                hadVar.h = cn.M(320.0f);
                hadVar.e = true;
                hadVar.o(10.0f, 6.0f, 10.0f, 6.0f);
                hadVar.s(8.0f);
                r7dVar3.Q0 = hadVar;
                hadVar.v(xo6.M0(2131743700, null));
                m7dVar.addView(r7dVar3.Q0, mgf.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                had hadVar2 = new had(activity, 1, o6dVar, false);
                hadVar2.r(true);
                hadVar2.O = alignment;
                hadVar2.d = 4000L;
                hadVar2.a0 = true;
                hadVar2.h = cn.M(320.0f);
                hadVar2.e = true;
                hadVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
                hadVar2.s(8.0f);
                r7dVar3.R0 = hadVar2;
                hadVar2.v(xo6.M0(2131742744, null));
                m7dVar.addView(r7dVar3.R0, mgf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                r7dVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!r7dVar3.X0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        r7dVar3.X0 = z3;
                    }
                    r7dVar3.f();
                }
                k7dVar2.addView(m7dVar);
                if (z) {
                    r7dVar3.I0 = 0.0f;
                    r7dVar3.L0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        r7dVar3.g0.setStub(k8d.d().s);
                        r7dVar3.h0.setStub(k8d.d().r);
                    }
                    r7dVar3.x0.setAlpha(0.0f);
                    r7dVar3.y();
                    r7dVar3.H0 = true;
                    k8d.W = true;
                    if (k8d.Y == null) {
                        r7dVar3.O0.d();
                        cn.h3(new c7d(r7dVar3, (byte) 11), 32L);
                    } else {
                        k8d.X.getClass();
                        throw null;
                    }
                } else {
                    r7dVar3.I0 = 1.0f;
                    r7dVar3.x();
                }
                l8d.d();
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
        float f9 = k8d.d().d.x + k8d.d().I;
        float f10 = k8d.d().d.y + k8d.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        k8d.X.getClass();
        final float measuredWidth2 = f9 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        z6d z6dVar = this.c0;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = z6dVar.getMeasuredWidth();
            if (this.q0 && measuredWidth3 != 0) {
                f7 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = ds1.f(k8d.d().f, 0.25f, 0.4f, (k8d.d().f * 0.25f) + (f9 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f7)) / 2.0f))) - cn.M(4.0f);
                f8 = ds1.f(k8d.d().h, 0.25f, 0.4f, (k8d.d().h * 0.25f) + (f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f7)) / 2.0f))) - cn.M(4.0f);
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
            measuredWidth = f9 - ((z6dVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.p0) {
            f2 = cn.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (cn.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            k8d.X.getClass();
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
            this.g0.setRoundCorners((cn.M(6.0f) * 1.0f) / 0.25f);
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
                r7d r7dVar = r7d.this;
                r7dVar.I0 = f15;
                r7dVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    r7dVar.c0.setScaleX(f16);
                    r7dVar.c0.setScaleY(f16);
                    r7dVar.c0.setTranslationX((f13 * floatValue) + (x * f15));
                    r7dVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    r7dVar.c0.setCornerRadius((M * floatValue) + (f2 * f15));
                    r7dVar.c0.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                r7dVar.g0.setScaleX(f17);
                r7dVar.g0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                r7dVar.g0.setTranslationX(f19);
                r7dVar.g0.setTranslationY(f20);
                r7dVar.g0.setRoundCorners(((cn.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!r7dVar.c0.T) {
                    r7dVar.h0.d(false, floatValue);
                }
                r7dVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        j38.e().n(this, j38.X4);
        j38.f(this.a).n(this, j38.V4);
        j38.e().n(this, j38.r4);
        j38.e().n(this, j38.F2);
        j38.e().n(this, j38.P5);
        bxc bxcVar = this.Q;
        if (bxcVar != null) {
            bxcVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            dad dadVar = this.x;
            if (dadVar.O && z != dadVar.I) {
                dadVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                dadVar.c = ofFloat;
                ofFloat.addUpdateListener(new cad(dadVar, (byte) 1));
                dadVar.c.setInterpolator(m93.f);
                dadVar.c.setDuration(200L);
                dadVar.c.start();
            }
            if (z) {
                int i = yxa.b1;
                if (i < 2) {
                    yxa.b1 = i + 2;
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", yxa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                cn.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(cn.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(m93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(m93.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(cn.M(140.0f));
                m93 m93Var = m93.f;
                j19.u(translationY, m93Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-cn.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new h7d(this, (byte) 3)).setInterpolator(m93Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(m93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                m93 m93Var2 = m93.f;
                duration.setInterpolator(m93Var2).setListener(new yp4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(m93Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-cn.M(120.0f)).setListener(new h7d(this, (byte) 4)).setDuration(250L).setInterpolator(m93Var2).start();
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
        if (i == j38.V4) {
            if (this.s0 == 17 && VoIPService.getSharedInstance() != null) {
                this.h0.d.e();
                this.g0.d.e();
                this.f0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == j38.r4) {
            v(true);
        } else if (i == j38.F2) {
            this.x0.b();
        } else if (i == j38.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == j38.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        r7d r7dVar;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            r7dVar = this;
            ofFloat.addUpdateListener(new j25(r7dVar, this.i1, this.b1, this.c1, (byte) 2));
            r7dVar.l1.addListener(new h7d(r7dVar, (byte) 0));
            r7dVar.l1.setDuration(350L);
            r7dVar.l1.setInterpolator(m93.f);
            r7dVar.l1.start();
        } else {
            r7dVar = this;
        }
        r7dVar.k1 = false;
        r7dVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new i7d(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new j7d(this), EglBase.CONFIG_PLAIN, new t7d());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.J0 && !this.H0) {
            l7d l7dVar = this.r0;
            if (l7dVar != null) {
                l7dVar.a(false, false);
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
                            r7d r7dVar = p1;
                            k8d.f(r7dVar.b, r7dVar.a, r7dVar.x0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = p1.u0;
                            if (windowInsets != null) {
                                k8d.Z = windowInsets.getSystemWindowInsetTop();
                                p1.u0.getSystemWindowInsetBottom();
                            }
                        }
                        if (k8d.d() != null) {
                            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                            m93 m93Var = m93.f;
                            duration.setInterpolator(m93Var).start();
                            this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                            this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                            this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                            this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                            this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                            this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                            this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                            this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                            this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                            k8d.W = true;
                            this.H0 = true;
                            ValueAnimator a = a(false);
                            this.O0.d();
                            a.addListener(new h7d(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(m93Var);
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
        this.n.c(2131230922, -1, -1041108, 1.0f, true, xo6.M0(2131742853, null), false, false);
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
        final int M = cn.M(24.0f);
        final int M2 = cn.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                r7d r7dVar = r7d.this;
                r7dVar.i0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                r7dVar.i0.requestLayout();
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
        animatorSet.addListener(new fh8(this, runnable, (byte) 24));
        animatorSet.start();
        cn.h3(new c7d(this, (byte) 7), 133L);
    }

    public final void j(oad oadVar, VoIPService voIPService) {
        if (!this.q0) {
            oadVar.d(2, false, false);
            oadVar.setOnBtnClickedListener(null);
            oadVar.setEnabled(false);
            return;
        }
        oadVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            oadVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            oadVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        oadVar.setOnBtnClickedListener(new kl8(this, voIPService, oadVar, (byte) 19));
    }

    public final void k(oad oadVar, VoIPService voIPService, boolean z) {
        oadVar.d(1, voIPService.isMicMute(), false);
        z6d z6dVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = z6dVar.j0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            z6dVar.O = f;
            z6dVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = z6dVar.O;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            z6dVar.j0 = ofFloat;
            ofFloat.addUpdateListener(z6dVar.k0);
            z6dVar.j0.setDuration(150L);
            z6dVar.j0.start();
        }
        oadVar.setOnBtnClickedListener(new b7d(this, (byte) 4));
    }

    public final void l(final oad oadVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            oadVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            oadVar.d(5, true, false);
        } else {
            oadVar.d(5, false, false);
            i = 1;
        }
        oadVar.setEnabled(true);
        oadVar.setOnBtnClickedListener(new mad() {
            @Override
            public final void c(nad nadVar) {
                if (VoIPService.getSharedInstance() != null) {
                    r7d r7dVar = r7d.this;
                    cn.r(r7dVar.V0);
                    r7dVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(r7dVar.b, false, Integer.valueOf(i));
                    r7dVar.l(oadVar, voIPService);
                }
            }
        });
    }

    public final void m(oad oadVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.q0 && !this.p0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.q0) {
                if (voIPService.isScreencast()) {
                    oadVar.d(3, false, z);
                } else {
                    oadVar.d(3, false, z);
                }
            } else {
                oadVar.d(3, true, z);
            }
            oadVar.setOnBtnClickedListener(new b7d(this, (byte) 5));
            oadVar.setEnabled(true);
            return;
        }
        oadVar.d(3, true, false);
        oadVar.setOnClickListener(null);
        oadVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.q0 && !this.p0) {
            z3 = true;
        } else {
            z3 = false;
        }
        o06 o06Var = this.H;
        Integer num = null;
        if (z) {
            if (z3) {
                if (o06Var.getTag() == null) {
                    this.H.animate().setListener(null).cancel();
                    this.H.setVisibility(0);
                    if (!this.F0) {
                        o06 o06Var2 = this.H;
                        if (z2) {
                            o06Var2.setAlpha(0.0f);
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(m93.f).start();
                        } else {
                            o06Var2.setAlpha(0.0f);
                            this.H.setTranslationY(-cn.M(135.0f));
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(m93.f).start();
                        }
                    } else if (z2) {
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(cn.M(48.0f));
                        this.H.setScaleX(0.1f);
                        this.H.setScaleY(0.1f);
                    }
                }
            } else if (o06Var.getTag() != null) {
                this.H.animate().setListener(null).cancel();
                this.H.setTranslationY(0.0f);
                this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(m93.f).setListener(new h7d(this, (byte) 8)).start();
            }
        } else {
            o06Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            o06 o06Var3 = this.H;
            if (!z3) {
                i = 8;
            }
            o06Var3.setVisibility(i);
        }
        o06 o06Var4 = this.H;
        if (z3) {
            num = 1;
        }
        o06Var4.setTag(num);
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
        l8d.d();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        gad gadVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J != null && (gadVar = this.w) != null) {
            int i2 = gadVar.c0;
            if ((i2 == 2 || i2 == 3) && this.m1) {
                cn.h3(new byc(this, i, (byte) 2), 400L);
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
        ef efVar = new ef(0, null, this.b);
        boolean[] zArr = new boolean[3];
        efVar.V = xo6.M0(2131742850, null);
        efVar.X = charSequence;
        efVar.p0 = xo6.M0(2131747393, null);
        efVar.q0 = null;
        efVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) efVar.d(-(i + 1))) != null) {
                n9c.X(textView, l8c.k7, efVar.m1);
            }
        }
        efVar.setCanceledOnTouchOutside(true);
        efVar.setOnDismissListener(new fr8(this, (byte) 16));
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
        z6d z6dVar = this.c0;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (z6dVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.D0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.D0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    z6d z6dVar2 = this.c0;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(z6dVar2, View.ALPHA, z6dVar2.getAlpha(), 0.0f));
                    if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                        z6d z6dVar3 = this.c0;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z6dVar3, View.SCALE_X, z6dVar3.getScaleX(), 0.7f);
                        z6d z6dVar4 = this.c0;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(z6dVar4, View.SCALE_Y, z6dVar4.getScaleX(), 0.7f));
                    }
                    this.D0 = animatorSet3;
                    animatorSet3.addListener(new h7d(this, (byte) 7));
                    this.D0.setDuration(250L).setInterpolator(m93.f);
                    this.D0.setStartDelay(50L);
                    this.D0.start();
                }
            } else {
                z6dVar.setVisibility(8);
            }
        } else {
            if (z6dVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            z6d z6dVar5 = this.c0;
            if (z) {
                if (z6dVar5.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                z6dVar5.setVisibility(0);
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                z6d z6dVar6 = this.c0;
                if (z6dVar6.H < 0.0f) {
                    z6dVar6.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            z6d z6dVar7 = this.c0;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            z6dVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.e0 = z4;
        }
        this.c0.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7d.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            c7d c7dVar = this.V0;
            cn.r(c7dVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                cn.h3(c7dVar, 3000L);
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
                    M0 = xo6.M0(2131754727, null);
                } else {
                    M0 = xo6.M0(2131754728, null);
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
                    l7d l7dVar = new l7d(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.r0 = l7dVar;
                    WindowInsets windowInsets = this.u0;
                    if (windowInsets != null) {
                        l7dVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                m93 m93Var = m93.f;
                transitionSet.addTransition(duration.setInterpolator(m93Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(m93Var));
                transitionSet.excludeChildren(u9d.class, true);
                transitionSet.excludeChildren(oad.class, true);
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
                this.n.c(2131230922, -1, -1041108, 1.0f, true, xo6.M0(2131742853, null), false, z);
                this.n.setOnClickListener(new d7d(this, (byte) 0));
            } else {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                if (phoneCall != null && phoneCall.video && i == 15) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7d.v(boolean):void");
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
        d71 d71Var = this.O;
        if (i2 != i) {
            cn.P3(d71Var, i);
        } else {
            d71Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(or2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(or2.p(-16777216, (int) (127.5f * this.I0)));
        m7d m7dVar = this.s;
        if (m7dVar != null) {
            m7dVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7d.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
