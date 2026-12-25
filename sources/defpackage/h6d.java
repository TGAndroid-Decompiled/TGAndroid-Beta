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
public final class h6d implements VoIPService.StateListener, r28 {
    public static h6d p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public k06 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public b8d J;
    public boolean J0;
    public g6d K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public b71 O;
    public int P;
    public v6d P0;
    public svc Q;
    public v8d Q0;
    public r7c R;
    public v8d R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public hr0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public zz0 X;
    public boolean X0;
    public ta4 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public d6d b0;
    public float b1;
    public final TLRPC.User c;
    public o5d c0;
    public float c1;
    public final TLRPC.User d;
    public o5d d0;
    public boolean d1;
    public c9d e;
    public boolean e0;
    public float e1;
    public c9d f;
    public g6c f0;
    public float f1;
    public f8d g0;
    public int g1;
    public c9d h;
    public f8d h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public e5d m0;
    public boolean m1;
    public e6d n;
    public f8d n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public b6d r0;
    public c6d s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public u8d w;
    public float w0;
    public r8d x;
    public a6d x0;
    public w8d y;
    public int y0;
    public AccessibilityManager z0;
    public final d5d r = new d5d();
    public final yg0[] Z = new yg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final rp O0 = new rp((int[]) null);
    public final grb T0 = new grb(this, (byte) 24);
    public final r5d V0 = new r5d(this, (byte) 12);
    public final r5d W0 = new r5d(this, (byte) 13);
    public float i1 = 1.0f;

    public h6d(int i) {
        this.a = i;
        this.c = cq7.w1(i).b2(Long.valueOf(yuc.h(i).e()));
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
        v28.e().b(this, v28.X4);
        v28.f(i).b(this, v28.V4);
        v28.e().b(this, v28.r4);
        v28.e().b(this, v28.F2);
        v28.e().b(this, v28.P5);
    }

    public static void h(int[] iArr, int i) {
        h6d h6dVar = p1;
        if (h6dVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    h6dVar.x0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    h6dVar.i(new ebb((byte) 11));
                } else if (!h6dVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    t6d.h(h6dVar.b, new r5d(h6dVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    h6dVar.x0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    h6dVar.t();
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
        h6d h6dVar = p1;
        if (h6dVar != null && h6dVar.x0.getParent() == null) {
            h6d h6dVar2 = p1;
            if (h6dVar2 != null) {
                h6dVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                a6d a6dVar = p1.x0;
                if (a6dVar != null) {
                    a6dVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 == null && !activity.isFinishing()) {
            if (z6d.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                h6d h6dVar3 = new h6d(i);
                h6dVar3.b = activity;
                p1 = h6dVar3;
                a6d a6dVar2 = new a6d(activity, !z, h6dVar3);
                p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                p1.getClass();
                a6dVar2.setLockOnScreen(p1.M0);
                h6dVar3.x0 = a6dVar2;
                q5d q5dVar = new q5d(h6dVar3, (byte) 3);
                WeakHashMap weakHashMap = b3d.a;
                t2d.i(a6dVar2, q5dVar);
                ((WindowManager) activity.getSystemService("window")).addView(a6dVar2, o8d.a());
                h6dVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                h6dVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                c6d c6dVar = new c6d(h6dVar3, activity);
                c6dVar.setClipToPadding(false);
                c6dVar.setClipChildren(false);
                c6dVar.setBackgroundColor(-16777216);
                h6dVar3.x();
                h6dVar3.s = c6dVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d5d d5dVar = h6dVar3.r;
                h6dVar3.w = new u8d(activity, z2, d5dVar);
                f8d f8dVar = new f8d(activity, false, true, false, false);
                h6dVar3.g0 = f8dVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                f8dVar.d.setScalingType(scalingType);
                h6dVar3.g0.d.setEnableHardwareScaler(true);
                h6dVar3.g0.d.setRotateTextureWithScreen(true);
                h6dVar3.g0.e0 = (byte) 1;
                c6dVar.addView(h6dVar3.w, eff.c(-1.0f, -1));
                TLRPC.User user = h6dVar3.d;
                r8d r8dVar = new r8d(activity, user, d5dVar);
                h6dVar3.x = r8dVar;
                c6dVar.addView(r8dVar, eff.c(-1.0f, -1));
                ?? view = new View(activity);
                if (ml6.e(512)) {
                    int i3 = d7c.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new i6b(0);
                    }
                }
                h6dVar3.y = view;
                c6dVar.addView((View) view, eff.c(220.0f, -1));
                c6dVar.addView(h6dVar3.g0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new sg0(orientation, new int[]{-14994098, -14328963}).f(wvd.a1(1), new h9c(h6dVar3, (byte) 1), 0L);
                o5d o5dVar = new o5d(activity);
                h6dVar3.c0 = o5dVar;
                o5dVar.setDelegate(new q5d(h6dVar3, (byte) 2));
                h6dVar3.c0.d(1.0f, 1.0f);
                h6dVar3.e0 = true;
                f8d f8dVar2 = new f8d(activity, true, false);
                h6dVar3.h0 = f8dVar2;
                f8dVar2.d.setIsCamera(true);
                h6dVar3.h0.d.setUseCameraRotation(true);
                h6dVar3.c0.setOnTapListener(new s5d(h6dVar3, (byte) 1));
                h6dVar3.h0.d.setMirror(true);
                h6dVar3.c0.addView(h6dVar3.h0);
                o5d o5dVar2 = new o5d(activity);
                h6dVar3.d0 = o5dVar2;
                o5dVar2.W = true;
                o5dVar2.c(true, false);
                g6c g6cVar = new g6c(activity);
                h6dVar3.f0 = g6cVar;
                g6cVar.setEnableHardwareScaler(true);
                h6dVar3.f0.setIsCamera(false);
                h6dVar3.f0.setFpsReduction(30.0f);
                h6dVar3.f0.setScalingType(scalingType);
                h6dVar3.d0.addView(h6dVar3.f0, eff.e(-1, -2, 17));
                h6dVar3.d0.setOnTapListener(new s5d(h6dVar3, (byte) 2));
                h6dVar3.d0.setVisibility(8);
                c6dVar.addView(h6dVar3.c0, eff.c(-2.0f, -2));
                c6dVar.addView(h6dVar3.d0);
                View view2 = new View(activity);
                h6dVar3.k0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, mr2.p(-16777216, 127)}));
                c6dVar.addView(h6dVar3.k0, eff.e(-1, 160, 80));
                View view3 = new View(activity);
                h6dVar3.l0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{mr2.p(-16777216, 102), 0}));
                c6dVar.addView(h6dVar3.l0, eff.e(-1, 160, 48));
                r7c r7cVar = new r7c((byte) 22, activity, h6dVar3);
                h6dVar3.R = r7cVar;
                r7cVar.setOrientation(0);
                h6dVar3.R.setPadding(0, 0, 0, cn.M(30.0f));
                h6dVar3.R.setClipToPadding(false);
                h6dVar3.R.setContentDescription(uo6.M0(2131742747, null));
                h6dVar3.R.setOnClickListener(new s5d(h6dVar3, (byte) 3));
                h6dVar3.T = new w8(activity, d5dVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                h6dVar3.S = frameLayout;
                frameLayout.addView(h6dVar3.T, eff.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                h6dVar3.S.setVisibility(8);
                h6dVar3.S.setOnClickListener(new s5d(h6dVar3, (byte) 4));
                h7 h7Var = new h7(activity, d5dVar);
                h6dVar3.V = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                h6dVar3.W = textView;
                textView.setText(uo6.M0(2131742936, null));
                h6dVar3.W.setTextSize(1, 15.0f);
                h6dVar3.W.setTypeface(cn.o());
                h6dVar3.W.setTextColor(-1);
                h6dVar3.W.setGravity(17);
                zz0 zz0Var = new zz0((byte) 9, activity, h6dVar3);
                h6dVar3.X = zz0Var;
                zz0Var.setTextSize(1, 15.0f);
                h6dVar3.X.setTextColor(-1);
                h6dVar3.X.setGravity(17);
                h6dVar3.X.setText(uo6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(lvc.k(user, true), h6dVar3.X.getPaint(), cn.M(300.0f), TextUtils.TruncateAt.END)));
                h6dVar3.V.setVisibility(8);
                h6dVar3.V.addView(h6dVar3.W);
                h6dVar3.V.addView(h6dVar3.X, eff.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                h6dVar3.V.setPadding(cn.M(18.0f), cn.M(80.0f), cn.M(18.0f), cn.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    yg0 yg0Var = new yg0(activity);
                    yg0[] yg0VarArr = h6dVar3.Z;
                    yg0VarArr[i6] = yg0Var;
                    yg0VarArr[i6].getImageReceiver().V0 = true;
                    r7c r7cVar2 = h6dVar3.R;
                    yg0 yg0Var2 = yg0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    r7cVar2.addView(yg0Var2, eff.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                d6d d6dVar = new d6d(h6dVar3, activity);
                h6dVar3.b0 = d6dVar;
                d6dVar.setOrientation(1);
                h6dVar3.b0.setFocusable(true);
                h6dVar3.b0.setFocusableInTouchMode(true);
                h6dVar3.H = new k06(activity);
                le0 le0Var = new le0((z6c) null);
                le0Var.q(user);
                k06 k06Var = h6dVar3.H;
                int i7 = h6dVar3.a;
                k06Var.b.m(tz5.m(i7, 0, user), null, le0Var, user);
                h6dVar3.H.setRoundRadius(cn.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                h6dVar3.I = textView2;
                textView2.setTextSize(1, 28.0f);
                h6dVar3.I.setText(s24.m(h03.m(0, user.first_name, user.last_name), h6dVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
                h6dVar3.I.setMaxLines(2);
                h6dVar3.I.setEllipsize(TextUtils.TruncateAt.END);
                h6dVar3.I.setTextColor(-1);
                h6dVar3.I.setGravity(1);
                h6dVar3.I.setImportantForAccessibility(2);
                h6dVar3.b0.addView(h6dVar3.I, eff.t(-2, -2, 1, 8, 0, 8, 6));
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
                i49 i49Var = new i49(frameLayout2, activity, d5dVar);
                i49Var.setTextSize(1, 15.0f);
                i49Var.setTextColor(-1);
                i49Var.setGravity(1);
                i49Var.setPadding(cn.M(12.0f), cn.M(2.0f), cn.M(12.0f), cn.M(2.0f));
                i49Var.setText(uo6.M0(2131742662, null));
                frameLayout3.addView(i49Var, eff.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, eff.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, eff.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131742698, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new l5d(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                g8d g8dVar = new g8d(activity);
                frameLayout2.d = g8dVar;
                frameLayout2.addView(g8dVar, eff.c(-2.0f, -1));
                h6dVar3.J = frameLayout2;
                WeakHashMap weakHashMap2 = b3d.a;
                frameLayout2.setImportantForAccessibility(4);
                h6dVar3.b0.addView(h6dVar3.J, eff.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    g6d g6dVar = new g6d(activity);
                    h6dVar3.K = g6dVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            g6dVar.setVisibility(8);
                            h6dVar3.b0.addView(h6dVar3.K, eff.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    cf0 cf0Var = g6dVar.b;
                    cf0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        cf0Var.j(i11, i7, cq7.w1(i7).f2(im3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    cf0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && im3.n(groupParticipants.get(0).peer) == j2))) {
                        g6dVar.setVisibility(8);
                    } else {
                        g6dVar.c = new t3c(uo6.H(',', "Participants", max), 14.0f, cn.o());
                        g6dVar.setVisibility(0);
                        g6dVar.invalidate();
                    }
                    h6dVar3.b0.addView(h6dVar3.K, eff.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                h6dVar3.b0.setClipChildren(false);
                h6dVar3.b0.setClipToPadding(false);
                h6dVar3.b0.setPadding(0, 0, 0, cn.M(15.0f));
                h6dVar3.Y = new ta4(activity);
                h6dVar3.U = new hr0(activity, d5dVar);
                h6dVar3.Y.setAlpha(0.0f);
                h6dVar3.U.setVisibility(8);
                c6dVar.addView(h6dVar3.H, eff.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                c6dVar.addView(h6dVar3.b0, eff.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                c6dVar.addView(h6dVar3.S, eff.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                c6dVar.addView(h6dVar3.V, eff.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                c6dVar.addView(h6dVar3.R, eff.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                c6dVar.addView(h6dVar3.Y, eff.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                c6dVar.addView(h6dVar3.U, eff.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                h6dVar3.m0 = new e5d(activity);
                h6dVar3.e = new c9d(activity, d5dVar);
                h6dVar3.f = new c9d(activity, d5dVar);
                h6dVar3.h = new c9d(activity, d5dVar);
                h6dVar3.n = new i8d(activity, 52.0f);
                h6dVar3.e.setTranslationY(cn.M(100.0f));
                h6dVar3.e.setScaleX(0.0f);
                h6dVar3.e.setScaleY(0.0f);
                h6dVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                h6dVar3.f.setTranslationY(cn.M(100.0f));
                h6dVar3.f.setScaleX(0.0f);
                h6dVar3.f.setScaleY(0.0f);
                h6dVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                h6dVar3.h.setTranslationY(cn.M(100.0f));
                h6dVar3.h.setScaleX(0.0f);
                h6dVar3.h.setScaleY(0.0f);
                h6dVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                h6dVar3.n.setTranslationY(cn.M(100.0f));
                h6dVar3.n.setScaleX(0.0f);
                h6dVar3.n.setScaleY(0.0f);
                h6dVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                h6dVar3.m0.addView(h6dVar3.e);
                h6dVar3.m0.addView(h6dVar3.f);
                h6dVar3.m0.addView(h6dVar3.h);
                h6dVar3.m0.addView(h6dVar3.n);
                o4 o4Var = new o4(activity);
                h6dVar3.i0 = o4Var;
                o4Var.setListener(new f6d(h6dVar3));
                h6dVar3.i0.setScaleX(1.15f);
                h6dVar3.i0.setScaleY(1.15f);
                c6dVar.addView(h6dVar3.m0, eff.e(-1, -2, 80));
                if (cn.S1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                c6dVar.addView(h6dVar3.i0, eff.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                h6dVar3.M = imageView;
                imageView.setBackground(d7c.d0(mr2.p(-1, 76), 1, -1));
                h6dVar3.M.setImageResource(2131232060);
                h6dVar3.M.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                c6dVar.addView(h6dVar3.M, eff.e(56, 56, 53));
                slf.a(h6dVar3.M);
                ImageView imageView2 = new ImageView(activity);
                h6dVar3.L = imageView2;
                imageView2.setBackground(d7c.d0(mr2.p(-1, 76), 1, -1));
                h6dVar3.L.setImageResource(2131232095);
                h6dVar3.L.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                h6dVar3.L.setContentDescription(uo6.M0(2131753710, null));
                c6dVar.addView(h6dVar3.L, eff.e(56, 56, 51));
                slf.a(h6dVar3.L);
                b71 b71Var = new b71(activity, (byte) 6);
                h6dVar3.O = b71Var;
                b71Var.setContentDescription(uo6.M0(2131742684, null));
                h6dVar3.O.setBackground(d7c.d0(mr2.p(-1, 76), 1, -1));
                h6dVar3.O.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
                c6dVar.addView(h6dVar3.O, eff.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                h6dVar3.O.setAlpha(0.0f);
                h6dVar3.O.setOnClickListener(new s5d(h6dVar3, (byte) 5));
                h6dVar3.L.setOnClickListener(new s5d(h6dVar3, (byte) 6));
                h6dVar3.M.setOnClickListener(new i1c(h6dVar3, activity, (byte) 16));
                if (h6dVar3.x0.b) {
                    h6dVar3.L.setVisibility(8);
                    h6dVar3.M.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = d5dVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(cn.M(14.0f));
                h6dVar3.P0 = linearLayout;
                linearLayout.setGravity(80);
                h6dVar3.P0.setOnViewsUpdated(new r5d(h6dVar3, (byte) 5));
                c6dVar.addView(h6dVar3.P0, eff.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                v8d v8dVar = new v8d(activity, 3, d5dVar, true);
                v8dVar.r(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                v8dVar.O = alignment;
                v8dVar.d = -1L;
                v8dVar.u0 = new r5d(h6dVar3, (byte) 6);
                v8dVar.a0 = true;
                v8dVar.h = cn.M(320.0f);
                v8dVar.e = true;
                v8dVar.o(10.0f, 6.0f, 10.0f, 6.0f);
                v8dVar.s(8.0f);
                h6dVar3.Q0 = v8dVar;
                v8dVar.v(uo6.M0(2131743703, null));
                c6dVar.addView(h6dVar3.Q0, eff.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                v8d v8dVar2 = new v8d(activity, 1, d5dVar, false);
                v8dVar2.r(true);
                v8dVar2.O = alignment;
                v8dVar2.d = 4000L;
                v8dVar2.a0 = true;
                v8dVar2.h = cn.M(320.0f);
                v8dVar2.e = true;
                v8dVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
                v8dVar2.s(8.0f);
                h6dVar3.R0 = v8dVar2;
                v8dVar2.v(uo6.M0(2131742747, null));
                c6dVar.addView(h6dVar3.R0, eff.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                h6dVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!h6dVar3.X0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        h6dVar3.X0 = z3;
                    }
                    h6dVar3.f();
                }
                a6dVar2.addView(c6dVar);
                if (z) {
                    h6dVar3.I0 = 0.0f;
                    h6dVar3.L0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        h6dVar3.g0.setStub(z6d.d().s);
                        h6dVar3.h0.setStub(z6d.d().r);
                    }
                    h6dVar3.x0.setAlpha(0.0f);
                    h6dVar3.y();
                    h6dVar3.H0 = true;
                    z6d.W = true;
                    if (z6d.Y == null) {
                        h6dVar3.O0.d();
                        cn.h3(new r5d(h6dVar3, (byte) 11), 32L);
                    } else {
                        z6d.X.getClass();
                        throw null;
                    }
                } else {
                    h6dVar3.I0 = 1.0f;
                    h6dVar3.x();
                }
                a7d.d();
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
        float f9 = z6d.d().d.x + z6d.d().I;
        float f10 = z6d.d().d.y + z6d.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        z6d.X.getClass();
        final float measuredWidth2 = f9 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        o5d o5dVar = this.c0;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = o5dVar.getMeasuredWidth();
            if (this.q0 && measuredWidth3 != 0) {
                f7 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = bs1.f(z6d.d().f, 0.25f, 0.4f, (z6d.d().f * 0.25f) + (f9 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f7)) / 2.0f))) - cn.M(4.0f);
                f8 = bs1.f(z6d.d().h, 0.25f, 0.4f, (z6d.d().h * 0.25f) + (f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f7)) / 2.0f))) - cn.M(4.0f);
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
            measuredWidth = f9 - ((o5dVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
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
            z6d.X.getClass();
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
                h6d h6dVar = h6d.this;
                h6dVar.I0 = f15;
                h6dVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    h6dVar.c0.setScaleX(f16);
                    h6dVar.c0.setScaleY(f16);
                    h6dVar.c0.setTranslationX((f13 * floatValue) + (x * f15));
                    h6dVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    h6dVar.c0.setCornerRadius((M * floatValue) + (f2 * f15));
                    h6dVar.c0.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                h6dVar.g0.setScaleX(f17);
                h6dVar.g0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                h6dVar.g0.setTranslationX(f19);
                h6dVar.g0.setTranslationY(f20);
                h6dVar.g0.setRoundCorners(((cn.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!h6dVar.c0.T) {
                    h6dVar.h0.d(false, floatValue);
                }
                h6dVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        v28.e().n(this, v28.X4);
        v28.f(this.a).n(this, v28.V4);
        v28.e().n(this, v28.r4);
        v28.e().n(this, v28.F2);
        v28.e().n(this, v28.P5);
        svc svcVar = this.Q;
        if (svcVar != null) {
            svcVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            r8d r8dVar = this.x;
            if (r8dVar.O && z != r8dVar.I) {
                r8dVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                r8dVar.c = ofFloat;
                ofFloat.addUpdateListener(new q8d(r8dVar, (byte) 1));
                r8dVar.c.setInterpolator(k93.f);
                r8dVar.c.setDuration(200L);
                r8dVar.c.start();
            }
            if (z) {
                int i = xwa.b1;
                if (i < 2) {
                    xwa.b1 = i + 2;
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", xwa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                cn.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(cn.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(k93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(k93.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(cn.M(140.0f));
                k93 k93Var = k93.f;
                k09.u(translationY, k93Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-cn.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new w5d(this, (byte) 3)).setInterpolator(k93Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(k93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                k93 k93Var2 = k93.f;
                duration.setInterpolator(k93Var2).setListener(new wp4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(k93Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-cn.M(120.0f)).setListener(new w5d(this, (byte) 4)).setDuration(250L).setInterpolator(k93Var2).start();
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
        if (i == v28.V4) {
            if (this.s0 == 17 && VoIPService.getSharedInstance() != null) {
                this.h0.d.e();
                this.g0.d.e();
                this.f0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == v28.r4) {
            v(true);
        } else if (i == v28.F2) {
            this.x0.b();
        } else if (i == v28.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == v28.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        h6d h6dVar;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            h6dVar = this;
            ofFloat.addUpdateListener(new h25(h6dVar, this.i1, this.b1, this.c1, (byte) 2));
            h6dVar.l1.addListener(new w5d(h6dVar, (byte) 0));
            h6dVar.l1.setDuration(350L);
            h6dVar.l1.setInterpolator(k93.f);
            h6dVar.l1.start();
        } else {
            h6dVar = this;
        }
        h6dVar.k1 = false;
        h6dVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new x5d(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new y5d(this), EglBase.CONFIG_PLAIN, new j6d());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.J0 && !this.H0) {
            b6d b6dVar = this.r0;
            if (b6dVar != null) {
                b6dVar.a(false, false);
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
                            h6d h6dVar = p1;
                            z6d.f(h6dVar.b, h6dVar.a, h6dVar.x0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = p1.u0;
                            if (windowInsets != null) {
                                z6d.Z = windowInsets.getSystemWindowInsetTop();
                                p1.u0.getSystemWindowInsetBottom();
                            }
                        }
                        if (z6d.d() != null) {
                            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                            k93 k93Var = k93.f;
                            duration.setInterpolator(k93Var).start();
                            this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                            this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                            this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                            this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                            this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                            this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                            this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                            this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                            this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                            z6d.W = true;
                            this.H0 = true;
                            ValueAnimator a = a(false);
                            this.O0.d();
                            a.addListener(new w5d(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(k93Var);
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
        this.n.c(2131230922, -1, -1041108, 1.0f, true, uo6.M0(2131742856, null), false, false);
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
                h6d h6dVar = h6d.this;
                h6dVar.i0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                h6dVar.i0.requestLayout();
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
        animatorSet.addListener(new fg8(this, runnable, (byte) 24));
        animatorSet.start();
        cn.h3(new r5d(this, (byte) 7), 133L);
    }

    public final void j(c9d c9dVar, VoIPService voIPService) {
        if (!this.q0) {
            c9dVar.d(2, false, false);
            c9dVar.setOnBtnClickedListener(null);
            c9dVar.setEnabled(false);
            return;
        }
        c9dVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            c9dVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            c9dVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        c9dVar.setOnBtnClickedListener(new jk8(this, voIPService, c9dVar, (byte) 19));
    }

    public final void k(c9d c9dVar, VoIPService voIPService, boolean z) {
        c9dVar.d(1, voIPService.isMicMute(), false);
        o5d o5dVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = o5dVar.j0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            o5dVar.O = f;
            o5dVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = o5dVar.O;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            o5dVar.j0 = ofFloat;
            ofFloat.addUpdateListener(o5dVar.k0);
            o5dVar.j0.setDuration(150L);
            o5dVar.j0.start();
        }
        c9dVar.setOnBtnClickedListener(new q5d(this, (byte) 4));
    }

    public final void l(final c9d c9dVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            c9dVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            c9dVar.d(5, true, false);
        } else {
            c9dVar.d(5, false, false);
            i = 1;
        }
        c9dVar.setEnabled(true);
        c9dVar.setOnBtnClickedListener(new a9d() {
            @Override
            public final void c(b9d b9dVar) {
                if (VoIPService.getSharedInstance() != null) {
                    h6d h6dVar = h6d.this;
                    cn.r(h6dVar.V0);
                    h6dVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(h6dVar.b, false, Integer.valueOf(i));
                    h6dVar.l(c9dVar, voIPService);
                }
            }
        });
    }

    public final void m(c9d c9dVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.q0 && !this.p0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.q0) {
                if (voIPService.isScreencast()) {
                    c9dVar.d(3, false, z);
                } else {
                    c9dVar.d(3, false, z);
                }
            } else {
                c9dVar.d(3, true, z);
            }
            c9dVar.setOnBtnClickedListener(new q5d(this, (byte) 5));
            c9dVar.setEnabled(true);
            return;
        }
        c9dVar.d(3, true, false);
        c9dVar.setOnClickListener(null);
        c9dVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.q0 && !this.p0) {
            z3 = true;
        } else {
            z3 = false;
        }
        k06 k06Var = this.H;
        Integer num = null;
        if (z) {
            if (z3) {
                if (k06Var.getTag() == null) {
                    this.H.animate().setListener(null).cancel();
                    this.H.setVisibility(0);
                    if (!this.F0) {
                        k06 k06Var2 = this.H;
                        if (z2) {
                            k06Var2.setAlpha(0.0f);
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(k93.f).start();
                        } else {
                            k06Var2.setAlpha(0.0f);
                            this.H.setTranslationY(-cn.M(135.0f));
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(k93.f).start();
                        }
                    } else if (z2) {
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(cn.M(48.0f));
                        this.H.setScaleX(0.1f);
                        this.H.setScaleY(0.1f);
                    }
                }
            } else if (k06Var.getTag() != null) {
                this.H.animate().setListener(null).cancel();
                this.H.setTranslationY(0.0f);
                this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(k93.f).setListener(new w5d(this, (byte) 8)).start();
            }
        } else {
            k06Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            k06 k06Var3 = this.H;
            if (!z3) {
                i = 8;
            }
            k06Var3.setVisibility(i);
        }
        k06 k06Var4 = this.H;
        if (z3) {
            num = 1;
        }
        k06Var4.setTag(num);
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
        a7d.d();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        u8d u8dVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J != null && (u8dVar = this.w) != null) {
            int i2 = u8dVar.c0;
            if ((i2 == 2 || i2 == 3) && this.m1) {
                cn.h3(new twc(this, i, (byte) 2), 400L);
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
        efVar.V = uo6.M0(2131742853, null);
        efVar.X = charSequence;
        efVar.p0 = uo6.M0(2131747396, null);
        efVar.q0 = null;
        efVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) efVar.d(-(i + 1))) != null) {
                f8c.X(textView, d7c.k7, efVar.m1);
            }
        }
        efVar.setCanceledOnTouchOutside(true);
        efVar.setOnDismissListener(new fq8(this, (byte) 16));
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
        o5d o5dVar = this.c0;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (o5dVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.D0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.D0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    o5d o5dVar2 = this.c0;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(o5dVar2, View.ALPHA, o5dVar2.getAlpha(), 0.0f));
                    if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                        o5d o5dVar3 = this.c0;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o5dVar3, View.SCALE_X, o5dVar3.getScaleX(), 0.7f);
                        o5d o5dVar4 = this.c0;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(o5dVar4, View.SCALE_Y, o5dVar4.getScaleX(), 0.7f));
                    }
                    this.D0 = animatorSet3;
                    animatorSet3.addListener(new w5d(this, (byte) 7));
                    this.D0.setDuration(250L).setInterpolator(k93.f);
                    this.D0.setStartDelay(50L);
                    this.D0.start();
                }
            } else {
                o5dVar.setVisibility(8);
            }
        } else {
            if (o5dVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            o5d o5dVar5 = this.c0;
            if (z) {
                if (o5dVar5.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                o5dVar5.setVisibility(0);
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                o5d o5dVar6 = this.c0;
                if (o5dVar6.H < 0.0f) {
                    o5dVar6.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            o5d o5dVar7 = this.c0;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            o5dVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.e0 = z4;
        }
        this.c0.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6d.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            r5d r5dVar = this.V0;
            cn.r(r5dVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                cn.h3(r5dVar, 3000L);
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
                    M0 = uo6.M0(2131754727, null);
                } else {
                    M0 = uo6.M0(2131754728, null);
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
                    b6d b6dVar = new b6d(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.r0 = b6dVar;
                    WindowInsets windowInsets = this.u0;
                    if (windowInsets != null) {
                        b6dVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                k93 k93Var = k93.f;
                transitionSet.addTransition(duration.setInterpolator(k93Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(k93Var));
                transitionSet.excludeChildren(i8d.class, true);
                transitionSet.excludeChildren(c9d.class, true);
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
                this.n.c(2131230922, -1, -1041108, 1.0f, true, uo6.M0(2131742856, null), false, z);
                this.n.setOnClickListener(new s5d(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6d.v(boolean):void");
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
        b71 b71Var = this.O;
        if (i2 != i) {
            cn.P3(b71Var, i);
        } else {
            b71Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(mr2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(mr2.p(-16777216, (int) (127.5f * this.I0)));
        c6d c6dVar = this.s;
        if (c6dVar != null) {
            c6dVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6d.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
