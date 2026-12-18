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
public final class i5d implements VoIPService.StateListener, r18 {
    public static i5d p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public hz5 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public b7d J;
    public boolean J0;
    public h5d K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public d61 O;
    public int P;
    public w5d P0;
    public tuc Q;
    public v7d Q0;
    public y6c R;
    public v7d R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public iq0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public bz0 X;
    public boolean X0;
    public o94 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public e5d b0;
    public float b1;
    public final TLRPC.User c;
    public q4d c0;
    public float c1;
    public final TLRPC.User d;
    public q4d d0;
    public boolean d1;
    public c8d e;
    public boolean e0;
    public float e1;
    public c8d f;
    public l5c f0;
    public float f1;
    public e7d g0;
    public int g1;
    public c8d h;
    public e7d h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public f4d m0;
    public boolean m1;
    public f5d n;
    public e7d n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public c5d r0;
    public d5d s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public u7d w;
    public float w0;
    public r7d x;
    public b5d x0;
    public w7d y;
    public int y0;
    public AccessibilityManager z0;
    public final e4d r = new e4d();
    public final xf0[] Z = new xf0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final ro O0 = new ro((int[]) null);
    public final grb T0 = new grb(this, (byte) 22);
    public final t4d V0 = new t4d(this, (byte) 12);
    public final t4d W0 = new t4d(this, (byte) 13);
    public float i1 = 1.0f;

    public i5d(int i) {
        this.a = i;
        this.c = ep7.s1(i).X1(Long.valueOf(ztc.h(i).e()));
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
        v18.e().b(this, v18.T4);
        v18.f(i).b(this, v18.R4);
        v18.e().b(this, v18.n4);
        v18.e().b(this, v18.F2);
        v18.e().b(this, v18.L5);
    }

    public static void h(int[] iArr, int i) {
        i5d i5dVar = p1;
        if (i5dVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    i5dVar.x0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    i5dVar.i(new f5b((byte) 12));
                } else if (!i5dVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    u5d.h(i5dVar.b, new t4d(i5dVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    i5dVar.x0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    i5dVar.t();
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
        i5d i5dVar = p1;
        if (i5dVar != null && i5dVar.x0.getParent() == null) {
            i5d i5dVar2 = p1;
            if (i5dVar2 != null) {
                i5dVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                b5d b5dVar = p1.x0;
                if (b5dVar != null) {
                    b5dVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 == null && !activity.isFinishing()) {
            if (a6d.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                i5d i5dVar3 = new i5d(i);
                i5dVar3.b = activity;
                p1 = i5dVar3;
                b5d b5dVar2 = new b5d(activity, !z, i5dVar3);
                p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                p1.getClass();
                b5dVar2.setLockOnScreen(p1.M0);
                i5dVar3.x0 = b5dVar2;
                s4d s4dVar = new s4d(i5dVar3, (byte) 3);
                WeakHashMap weakHashMap = c2d.a;
                u1d.i(b5dVar2, s4dVar);
                ((WindowManager) activity.getSystemService("window")).addView(b5dVar2, o7d.a());
                i5dVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                i5dVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                d5d d5dVar = new d5d(i5dVar3, activity);
                d5dVar.setClipToPadding(false);
                d5dVar.setClipChildren(false);
                d5dVar.setBackgroundColor(-16777216);
                i5dVar3.x();
                i5dVar3.s = d5dVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                e4d e4dVar = i5dVar3.r;
                i5dVar3.w = new u7d(activity, z2, e4dVar);
                e7d e7dVar = new e7d(activity, false, true, false, false);
                i5dVar3.g0 = e7dVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                e7dVar.d.setScalingType(scalingType);
                i5dVar3.g0.d.setEnableHardwareScaler(true);
                i5dVar3.g0.d.setRotateTextureWithScreen(true);
                i5dVar3.g0.e0 = (byte) 1;
                d5dVar.addView(i5dVar3.w, zdf.c(-1.0f, -1));
                TLRPC.User user = i5dVar3.d;
                r7d r7dVar = new r7d(activity, user, e4dVar);
                i5dVar3.x = r7dVar;
                d5dVar.addView(r7dVar, zdf.c(-1.0f, -1));
                ?? view = new View(activity);
                if (fk6.e(512)) {
                    int i3 = j6c.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new l5b(0);
                    }
                }
                i5dVar3.y = view;
                d5dVar.addView((View) view, zdf.c(220.0f, -1));
                d5dVar.addView(i5dVar3.g0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new sf0(orientation, new int[]{-14994098, -14328963}).f(sud.g0(1), new o8c(i5dVar3, (byte) 1), 0L);
                q4d q4dVar = new q4d(activity);
                i5dVar3.c0 = q4dVar;
                q4dVar.setDelegate(new s4d(i5dVar3, (byte) 2));
                i5dVar3.c0.d(1.0f, 1.0f);
                i5dVar3.e0 = true;
                e7d e7dVar2 = new e7d(activity, true, false);
                i5dVar3.h0 = e7dVar2;
                e7dVar2.d.setIsCamera(true);
                i5dVar3.h0.d.setUseCameraRotation(true);
                i5dVar3.c0.setOnTapListener(new u4d(i5dVar3, (byte) 1));
                i5dVar3.h0.d.setMirror(true);
                i5dVar3.c0.addView(i5dVar3.h0);
                q4d q4dVar2 = new q4d(activity);
                i5dVar3.d0 = q4dVar2;
                q4dVar2.W = true;
                q4dVar2.c(true, false);
                l5c l5cVar = new l5c(activity);
                i5dVar3.f0 = l5cVar;
                l5cVar.setEnableHardwareScaler(true);
                i5dVar3.f0.setIsCamera(false);
                i5dVar3.f0.setFpsReduction(30.0f);
                i5dVar3.f0.setScalingType(scalingType);
                i5dVar3.d0.addView(i5dVar3.f0, zdf.e(-1, -2, 17));
                i5dVar3.d0.setOnTapListener(new u4d(i5dVar3, (byte) 2));
                i5dVar3.d0.setVisibility(8);
                d5dVar.addView(i5dVar3.c0, zdf.c(-2.0f, -2));
                d5dVar.addView(i5dVar3.d0);
                View view2 = new View(activity);
                i5dVar3.k0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, lq2.o(-16777216, 127)}));
                d5dVar.addView(i5dVar3.k0, zdf.e(-1, 160, 80));
                View view3 = new View(activity);
                i5dVar3.l0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{lq2.o(-16777216, 102), 0}));
                d5dVar.addView(i5dVar3.l0, zdf.e(-1, 160, 48));
                y6c y6cVar = new y6c((byte) 22, activity, i5dVar3);
                i5dVar3.R = y6cVar;
                y6cVar.setOrientation(0);
                i5dVar3.R.setPadding(0, 0, 0, cm.M(30.0f));
                i5dVar3.R.setClipToPadding(false);
                i5dVar3.R.setContentDescription(on6.M0(2131742820, null));
                i5dVar3.R.setOnClickListener(new u4d(i5dVar3, (byte) 3));
                i5dVar3.T = new w8(activity, e4dVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                i5dVar3.S = frameLayout;
                frameLayout.addView(i5dVar3.T, zdf.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                i5dVar3.S.setVisibility(8);
                i5dVar3.S.setOnClickListener(new u4d(i5dVar3, (byte) 4));
                h7 h7Var = new h7(activity, e4dVar);
                i5dVar3.V = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                i5dVar3.W = textView;
                textView.setText(on6.M0(2131743009, null));
                i5dVar3.W.setTextSize(1, 15.0f);
                i5dVar3.W.setTypeface(cm.o());
                i5dVar3.W.setTextColor(-1);
                i5dVar3.W.setGravity(17);
                bz0 bz0Var = new bz0((byte) 9, activity, i5dVar3);
                i5dVar3.X = bz0Var;
                bz0Var.setTextSize(1, 15.0f);
                i5dVar3.X.setTextColor(-1);
                i5dVar3.X.setGravity(17);
                i5dVar3.X.setText(on6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(muc.k(user, true), i5dVar3.X.getPaint(), cm.M(300.0f), TextUtils.TruncateAt.END)));
                i5dVar3.V.setVisibility(8);
                i5dVar3.V.addView(i5dVar3.W);
                i5dVar3.V.addView(i5dVar3.X, zdf.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                i5dVar3.V.setPadding(cm.M(18.0f), cm.M(80.0f), cm.M(18.0f), cm.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    xf0 xf0Var = new xf0(activity);
                    xf0[] xf0VarArr = i5dVar3.Z;
                    xf0VarArr[i6] = xf0Var;
                    xf0VarArr[i6].getImageReceiver().V0 = true;
                    y6c y6cVar2 = i5dVar3.R;
                    xf0 xf0Var2 = xf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    y6cVar2.addView(xf0Var2, zdf.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                e5d e5dVar = new e5d(i5dVar3, activity);
                i5dVar3.b0 = e5dVar;
                e5dVar.setOrientation(1);
                i5dVar3.b0.setFocusable(true);
                i5dVar3.b0.setFocusableInTouchMode(true);
                i5dVar3.H = new hz5(activity);
                ld0 ld0Var = new ld0((f6c) null);
                ld0Var.q(user);
                hz5 hz5Var = i5dVar3.H;
                int i7 = i5dVar3.a;
                hz5Var.b.m(qy5.m(i7, 0, user), null, ld0Var, user);
                i5dVar3.H.setRoundRadius(cm.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                i5dVar3.I = textView2;
                textView2.setTextSize(1, 28.0f);
                i5dVar3.I.setText(m14.m(gz2.m(0, user.first_name, user.last_name), i5dVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
                i5dVar3.I.setMaxLines(2);
                i5dVar3.I.setEllipsize(TextUtils.TruncateAt.END);
                i5dVar3.I.setTextColor(-1);
                i5dVar3.I.setGravity(1);
                i5dVar3.I.setImportantForAccessibility(2);
                i5dVar3.b0.addView(i5dVar3.I, zdf.t(-2, -2, 1, 8, 0, 8, 6));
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
                u39 u39Var = new u39(frameLayout2, activity, e4dVar);
                u39Var.setTextSize(1, 15.0f);
                u39Var.setTextColor(-1);
                u39Var.setGravity(1);
                u39Var.setPadding(cm.M(12.0f), cm.M(2.0f), cm.M(12.0f), cm.M(2.0f));
                u39Var.setText(on6.M0(2131742735, null));
                frameLayout3.addView(u39Var, zdf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, zdf.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, zdf.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131742771, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new n4d(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                f7d f7dVar = new f7d(activity);
                frameLayout2.d = f7dVar;
                frameLayout2.addView(f7dVar, zdf.c(-2.0f, -1));
                i5dVar3.J = frameLayout2;
                WeakHashMap weakHashMap2 = c2d.a;
                frameLayout2.setImportantForAccessibility(4);
                i5dVar3.b0.addView(i5dVar3.J, zdf.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    h5d h5dVar = new h5d(activity);
                    i5dVar3.K = h5dVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            h5dVar.setVisibility(8);
                            i5dVar3.b0.addView(i5dVar3.K, zdf.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    ce0 ce0Var = h5dVar.b;
                    ce0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        ce0Var.j(i11, i7, ep7.s1(i7).b2(gl3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    ce0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && gl3.n(groupParticipants.get(0).peer) == j2))) {
                        h5dVar.setVisibility(8);
                    } else {
                        h5dVar.c = new y2c(on6.H(',', "Participants", max), 14.0f, cm.o());
                        h5dVar.setVisibility(0);
                        h5dVar.invalidate();
                    }
                    i5dVar3.b0.addView(i5dVar3.K, zdf.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                i5dVar3.b0.setClipChildren(false);
                i5dVar3.b0.setClipToPadding(false);
                i5dVar3.b0.setPadding(0, 0, 0, cm.M(15.0f));
                i5dVar3.Y = new o94(activity);
                i5dVar3.U = new iq0(activity, e4dVar);
                i5dVar3.Y.setAlpha(0.0f);
                i5dVar3.U.setVisibility(8);
                d5dVar.addView(i5dVar3.H, zdf.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                d5dVar.addView(i5dVar3.b0, zdf.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                d5dVar.addView(i5dVar3.S, zdf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                d5dVar.addView(i5dVar3.V, zdf.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                d5dVar.addView(i5dVar3.R, zdf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                d5dVar.addView(i5dVar3.Y, zdf.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                d5dVar.addView(i5dVar3.U, zdf.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                i5dVar3.m0 = new f4d(activity);
                i5dVar3.e = new c8d(activity, e4dVar);
                i5dVar3.f = new c8d(activity, e4dVar);
                i5dVar3.h = new c8d(activity, e4dVar);
                i5dVar3.n = new h7d(activity, 52.0f);
                i5dVar3.e.setTranslationY(cm.M(100.0f));
                i5dVar3.e.setScaleX(0.0f);
                i5dVar3.e.setScaleY(0.0f);
                i5dVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                i5dVar3.f.setTranslationY(cm.M(100.0f));
                i5dVar3.f.setScaleX(0.0f);
                i5dVar3.f.setScaleY(0.0f);
                i5dVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                i5dVar3.h.setTranslationY(cm.M(100.0f));
                i5dVar3.h.setScaleX(0.0f);
                i5dVar3.h.setScaleY(0.0f);
                i5dVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                i5dVar3.n.setTranslationY(cm.M(100.0f));
                i5dVar3.n.setScaleX(0.0f);
                i5dVar3.n.setScaleY(0.0f);
                i5dVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                i5dVar3.m0.addView(i5dVar3.e);
                i5dVar3.m0.addView(i5dVar3.f);
                i5dVar3.m0.addView(i5dVar3.h);
                i5dVar3.m0.addView(i5dVar3.n);
                o4 o4Var = new o4(activity);
                i5dVar3.i0 = o4Var;
                o4Var.setListener(new g5d(i5dVar3));
                i5dVar3.i0.setScaleX(1.15f);
                i5dVar3.i0.setScaleY(1.15f);
                d5dVar.addView(i5dVar3.m0, zdf.e(-1, -2, 80));
                if (cm.R1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                d5dVar.addView(i5dVar3.i0, zdf.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                i5dVar3.M = imageView;
                imageView.setBackground(j6c.c0(lq2.o(-1, 76), 1, -1));
                i5dVar3.M.setImageResource(2131232059);
                i5dVar3.M.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                d5dVar.addView(i5dVar3.M, zdf.e(56, 56, 53));
                nkf.a(i5dVar3.M);
                ImageView imageView2 = new ImageView(activity);
                i5dVar3.L = imageView2;
                imageView2.setBackground(j6c.c0(lq2.o(-1, 76), 1, -1));
                i5dVar3.L.setImageResource(2131232094);
                i5dVar3.L.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                i5dVar3.L.setContentDescription(on6.M0(2131753742, null));
                d5dVar.addView(i5dVar3.L, zdf.e(56, 56, 51));
                nkf.a(i5dVar3.L);
                d61 d61Var = new d61(activity, (byte) 6);
                i5dVar3.O = d61Var;
                d61Var.setContentDescription(on6.M0(2131742757, null));
                i5dVar3.O.setBackground(j6c.c0(lq2.o(-1, 76), 1, -1));
                i5dVar3.O.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
                d5dVar.addView(i5dVar3.O, zdf.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                i5dVar3.O.setAlpha(0.0f);
                i5dVar3.O.setOnClickListener(new u4d(i5dVar3, (byte) 5));
                i5dVar3.L.setOnClickListener(new u4d(i5dVar3, (byte) 6));
                i5dVar3.M.setOnClickListener(new n0c(i5dVar3, activity, (byte) 16));
                if (i5dVar3.x0.b) {
                    i5dVar3.L.setVisibility(8);
                    i5dVar3.M.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = e4dVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(cm.M(14.0f));
                i5dVar3.P0 = linearLayout;
                linearLayout.setGravity(80);
                i5dVar3.P0.setOnViewsUpdated(new t4d(i5dVar3, (byte) 5));
                d5dVar.addView(i5dVar3.P0, zdf.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                v7d v7dVar = new v7d(activity, 3, e4dVar, true);
                v7dVar.r(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                v7dVar.O = alignment;
                v7dVar.d = -1L;
                v7dVar.u0 = new t4d(i5dVar3, (byte) 6);
                v7dVar.a0 = true;
                v7dVar.h = cm.M(320.0f);
                v7dVar.e = true;
                v7dVar.o(10.0f, 6.0f, 10.0f, 6.0f);
                v7dVar.s(8.0f);
                i5dVar3.Q0 = v7dVar;
                v7dVar.v(on6.M0(2131743774, null));
                d5dVar.addView(i5dVar3.Q0, zdf.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                v7d v7dVar2 = new v7d(activity, 1, e4dVar, false);
                v7dVar2.r(true);
                v7dVar2.O = alignment;
                v7dVar2.d = 4000L;
                v7dVar2.a0 = true;
                v7dVar2.h = cm.M(320.0f);
                v7dVar2.e = true;
                v7dVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
                v7dVar2.s(8.0f);
                i5dVar3.R0 = v7dVar2;
                v7dVar2.v(on6.M0(2131742820, null));
                d5dVar.addView(i5dVar3.R0, zdf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                i5dVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!i5dVar3.X0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        i5dVar3.X0 = z3;
                    }
                    i5dVar3.f();
                }
                b5dVar2.addView(d5dVar);
                if (z) {
                    i5dVar3.I0 = 0.0f;
                    i5dVar3.L0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        i5dVar3.g0.setStub(a6d.d().s);
                        i5dVar3.h0.setStub(a6d.d().r);
                    }
                    i5dVar3.x0.setAlpha(0.0f);
                    i5dVar3.y();
                    i5dVar3.H0 = true;
                    a6d.W = true;
                    if (a6d.Y == null) {
                        i5dVar3.O0.d();
                        cm.g3(new t4d(i5dVar3, (byte) 11), 32L);
                    } else {
                        a6d.X.getClass();
                        throw null;
                    }
                } else {
                    i5dVar3.I0 = 1.0f;
                    i5dVar3.x();
                }
                b6d.d();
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
        float f9 = a6d.d().d.x + a6d.d().I;
        float f10 = a6d.d().d.y + a6d.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        a6d.X.getClass();
        final float measuredWidth2 = f9 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        q4d q4dVar = this.c0;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = q4dVar.getMeasuredWidth();
            if (this.q0 && measuredWidth3 != 0) {
                f7 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = fr1.f(a6d.d().f, 0.25f, 0.4f, (a6d.d().f * 0.25f) + (f9 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f7)) / 2.0f))) - cm.M(4.0f);
                f8 = fr1.f(a6d.d().h, 0.25f, 0.4f, (a6d.d().h * 0.25f) + (f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f7)) / 2.0f))) - cm.M(4.0f);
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
            measuredWidth = f9 - ((q4dVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.p0) {
            f2 = cm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (cm.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            a6d.X.getClass();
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
            this.g0.setRoundCorners((cm.M(6.0f) * 1.0f) / 0.25f);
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
                i5d i5dVar = i5d.this;
                i5dVar.I0 = f15;
                i5dVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    i5dVar.c0.setScaleX(f16);
                    i5dVar.c0.setScaleY(f16);
                    i5dVar.c0.setTranslationX((f13 * floatValue) + (x * f15));
                    i5dVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    i5dVar.c0.setCornerRadius((M * floatValue) + (f2 * f15));
                    i5dVar.c0.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                i5dVar.g0.setScaleX(f17);
                i5dVar.g0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                i5dVar.g0.setTranslationX(f19);
                i5dVar.g0.setTranslationY(f20);
                i5dVar.g0.setRoundCorners(((cm.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!i5dVar.c0.T) {
                    i5dVar.h0.d(false, floatValue);
                }
                i5dVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        v18.e().n(this, v18.T4);
        v18.f(this.a).n(this, v18.R4);
        v18.e().n(this, v18.n4);
        v18.e().n(this, v18.F2);
        v18.e().n(this, v18.L5);
        tuc tucVar = this.Q;
        if (tucVar != null) {
            tucVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            r7d r7dVar = this.x;
            if (r7dVar.O && z != r7dVar.I) {
                r7dVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                r7dVar.c = ofFloat;
                ofFloat.addUpdateListener(new q7d(r7dVar, (byte) 1));
                r7dVar.c.setInterpolator(i83.f);
                r7dVar.c.setDuration(200L);
                r7dVar.c.start();
            }
            if (z) {
                int i = hwa.b1;
                if (i < 2) {
                    hwa.b1 = i + 2;
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", hwa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                cm.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(cm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(i83.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(i83.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(cm.M(140.0f));
                i83 i83Var = i83.f;
                wz8.u(translationY, i83Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-cm.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new y4d(this, (byte) 3)).setInterpolator(i83Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(i83.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                i83 i83Var2 = i83.f;
                duration.setInterpolator(i83Var2).setListener(new ro4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(i83Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-cm.M(120.0f)).setListener(new y4d(this, (byte) 4)).setDuration(250L).setInterpolator(i83Var2).start();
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
        if (i == v18.R4) {
            if (this.s0 == 17 && VoIPService.getSharedInstance() != null) {
                this.h0.d.e();
                this.g0.d.e();
                this.f0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == v18.n4) {
            v(true);
        } else if (i == v18.F2) {
            this.x0.b();
        } else if (i == v18.T4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == v18.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        i5d i5dVar;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            i5dVar = this;
            ofFloat.addUpdateListener(new e15(i5dVar, this.i1, this.b1, this.c1, (byte) 2));
            i5dVar.l1.addListener(new y4d(i5dVar, (byte) 0));
            i5dVar.l1.setDuration(350L);
            i5dVar.l1.setInterpolator(i83.f);
            i5dVar.l1.start();
        } else {
            i5dVar = this;
        }
        i5dVar.k1 = false;
        i5dVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new z4d(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new a5d(this), EglBase.CONFIG_PLAIN, new k5d());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.J0 && !this.H0) {
            c5d c5dVar = this.r0;
            if (c5dVar != null) {
                c5dVar.a(false, false);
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
                            i5d i5dVar = p1;
                            a6d.f(i5dVar.b, i5dVar.a, i5dVar.x0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = p1.u0;
                            if (windowInsets != null) {
                                a6d.Z = windowInsets.getSystemWindowInsetTop();
                                p1.u0.getSystemWindowInsetBottom();
                            }
                        }
                        if (a6d.d() != null) {
                            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                            i83 i83Var = i83.f;
                            duration.setInterpolator(i83Var).start();
                            this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                            this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                            this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                            this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                            this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                            this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                            this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                            this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                            this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                            a6d.W = true;
                            this.H0 = true;
                            ValueAnimator a = a(false);
                            this.O0.d();
                            a.addListener(new y4d(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(i83Var);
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, on6.M0(2131742929, null), false, false);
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
        final int M = cm.M(24.0f);
        final int M2 = cm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                i5d i5dVar = i5d.this;
                i5dVar.i0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                i5dVar.i0.requestLayout();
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
        animatorSet.addListener(new sf8(this, runnable, (byte) 24));
        animatorSet.start();
        cm.g3(new t4d(this, (byte) 7), 133L);
    }

    public final void j(c8d c8dVar, VoIPService voIPService) {
        if (!this.q0) {
            c8dVar.d(2, false, false);
            c8dVar.setOnBtnClickedListener(null);
            c8dVar.setEnabled(false);
            return;
        }
        c8dVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            c8dVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            c8dVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        c8dVar.setOnBtnClickedListener(new xj8(this, voIPService, c8dVar, (byte) 19));
    }

    public final void k(c8d c8dVar, VoIPService voIPService, boolean z) {
        c8dVar.d(1, voIPService.isMicMute(), false);
        q4d q4dVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = q4dVar.j0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            q4dVar.O = f;
            q4dVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = q4dVar.O;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            q4dVar.j0 = ofFloat;
            ofFloat.addUpdateListener(q4dVar.k0);
            q4dVar.j0.setDuration(150L);
            q4dVar.j0.start();
        }
        c8dVar.setOnBtnClickedListener(new s4d(this, (byte) 4));
    }

    public final void l(final c8d c8dVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            c8dVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            c8dVar.d(5, true, false);
        } else {
            c8dVar.d(5, false, false);
            i = 1;
        }
        c8dVar.setEnabled(true);
        c8dVar.setOnBtnClickedListener(new a8d() {
            @Override
            public final void c(b8d b8dVar) {
                if (VoIPService.getSharedInstance() != null) {
                    i5d i5dVar = i5d.this;
                    cm.r(i5dVar.V0);
                    i5dVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(i5dVar.b, false, Integer.valueOf(i));
                    i5dVar.l(c8dVar, voIPService);
                }
            }
        });
    }

    public final void m(c8d c8dVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.q0 && !this.p0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.q0) {
                if (voIPService.isScreencast()) {
                    c8dVar.d(3, false, z);
                } else {
                    c8dVar.d(3, false, z);
                }
            } else {
                c8dVar.d(3, true, z);
            }
            c8dVar.setOnBtnClickedListener(new s4d(this, (byte) 5));
            c8dVar.setEnabled(true);
            return;
        }
        c8dVar.d(3, true, false);
        c8dVar.setOnClickListener(null);
        c8dVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.q0 && !this.p0) {
            z3 = true;
        } else {
            z3 = false;
        }
        hz5 hz5Var = this.H;
        Integer num = null;
        if (z) {
            if (z3) {
                if (hz5Var.getTag() == null) {
                    this.H.animate().setListener(null).cancel();
                    this.H.setVisibility(0);
                    if (!this.F0) {
                        hz5 hz5Var2 = this.H;
                        if (z2) {
                            hz5Var2.setAlpha(0.0f);
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(i83.f).start();
                        } else {
                            hz5Var2.setAlpha(0.0f);
                            this.H.setTranslationY(-cm.M(135.0f));
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(i83.f).start();
                        }
                    } else if (z2) {
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(cm.M(48.0f));
                        this.H.setScaleX(0.1f);
                        this.H.setScaleY(0.1f);
                    }
                }
            } else if (hz5Var.getTag() != null) {
                this.H.animate().setListener(null).cancel();
                this.H.setTranslationY(0.0f);
                this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(i83.f).setListener(new y4d(this, (byte) 8)).start();
            }
        } else {
            hz5Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            hz5 hz5Var3 = this.H;
            if (!z3) {
                i = 8;
            }
            hz5Var3.setVisibility(i);
        }
        hz5 hz5Var4 = this.H;
        if (z3) {
            num = 1;
        }
        hz5Var4.setTag(num);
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
        b6d.d();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        u7d u7dVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J != null && (u7dVar = this.w) != null) {
            int i2 = u7dVar.c0;
            if ((i2 == 2 || i2 == 3) && this.m1) {
                cm.g3(new pvc(this, i, (byte) 2), 400L);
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
        ee eeVar = new ee(0, null, this.b);
        boolean[] zArr = new boolean[3];
        eeVar.V = on6.M0(2131742926, null);
        eeVar.X = charSequence;
        eeVar.p0 = on6.M0(2131747437, null);
        eeVar.q0 = null;
        eeVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) eeVar.d(-(i + 1))) != null) {
                m7c.X(textView, j6c.k7, eeVar.m1);
            }
        }
        eeVar.setCanceledOnTouchOutside(true);
        eeVar.setOnDismissListener(new rp8(this, (byte) 15));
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
        q4d q4dVar = this.c0;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (q4dVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.D0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.D0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    q4d q4dVar2 = this.c0;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(q4dVar2, View.ALPHA, q4dVar2.getAlpha(), 0.0f));
                    if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                        q4d q4dVar3 = this.c0;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(q4dVar3, View.SCALE_X, q4dVar3.getScaleX(), 0.7f);
                        q4d q4dVar4 = this.c0;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(q4dVar4, View.SCALE_Y, q4dVar4.getScaleX(), 0.7f));
                    }
                    this.D0 = animatorSet3;
                    animatorSet3.addListener(new y4d(this, (byte) 7));
                    this.D0.setDuration(250L).setInterpolator(i83.f);
                    this.D0.setStartDelay(50L);
                    this.D0.start();
                }
            } else {
                q4dVar.setVisibility(8);
            }
        } else {
            if (q4dVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            q4d q4dVar5 = this.c0;
            if (z) {
                if (q4dVar5.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                q4dVar5.setVisibility(0);
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                q4d q4dVar6 = this.c0;
                if (q4dVar6.H < 0.0f) {
                    q4dVar6.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            q4d q4dVar7 = this.c0;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            q4dVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.e0 = z4;
        }
        this.c0.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5d.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            t4d t4dVar = this.V0;
            cm.r(t4dVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                cm.g3(t4dVar, 3000L);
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
                    M0 = on6.M0(2131754727, null);
                } else {
                    M0 = on6.M0(2131754728, null);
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
                    c5d c5dVar = new c5d(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.r0 = c5dVar;
                    WindowInsets windowInsets = this.u0;
                    if (windowInsets != null) {
                        c5dVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                i83 i83Var = i83.f;
                transitionSet.addTransition(duration.setInterpolator(i83Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(i83Var));
                transitionSet.excludeChildren(h7d.class, true);
                transitionSet.excludeChildren(c8d.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, on6.M0(2131742929, null), false, z);
                this.n.setOnClickListener(new u4d(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5d.v(boolean):void");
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
        int i2 = this.N;
        d61 d61Var = this.O;
        if (i2 != i) {
            cm.O3(d61Var, i);
        } else {
            d61Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(lq2.o(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(lq2.o(-16777216, (int) (127.5f * this.I0)));
        d5d d5dVar = this.s;
        if (d5dVar != null) {
            d5dVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5d.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
