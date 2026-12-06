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
public final class msc implements VoIPService.StateListener, ut7 {
    public static msc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ks5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public duc G;
    public boolean G0;
    public lsc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public h51 L;
    public int M;
    public zsc M0;
    public pjc N;
    public wuc N0;
    public gwb O;
    public wuc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public v8 Q;
    public mp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public iy0 U;
    public boolean U0;
    public z54 V;
    public float V0;
    public float W0;
    public float X0;
    public isc Y;
    public float Y0;
    public urc Z;
    public float Z0;
    public final int a;
    public urc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public tub c0;
    public float c1;
    public final TLRPC.User d;
    public guc d0;
    public int d1;
    public dvc e;
    public guc e0;
    public int e1;
    public dvc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public dvc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public jrc j0;
    public boolean j1;
    public guc k1;
    public boolean l1;
    public boolean m0;
    public jsc n;
    public boolean n0;
    public gsc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public hsc s;
    public boolean s0;
    public float t0;
    public fsc u0;
    public int v0;
    public vuc w;
    public AccessibilityManager w0;
    public suc x;
    public xuc y;
    public boolean z0;
    public final irc r = new irc();
    public final gf0[] W = new gf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final io L0 = new io((int[]) null);
    public final dxb Q0 = new dxb(this, (byte) 16);
    public final xrc S0 = new xrc(this, (byte) 12);
    public final xrc T0 = new xrc(this, (byte) 13);
    public float f1 = 1.0f;

    public msc(int i) {
        this.a = i;
        this.c = qh7.s1(i).X1(Long.valueOf(uic.h(i).e()));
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
        yt7.e().b(this, yt7.T4);
        yt7.f(i).b(this, yt7.R4);
        yt7.e().b(this, yt7.n4);
        yt7.e().b(this, yt7.F2);
        yt7.e().b(this, yt7.L5);
    }

    public static void h(int[] iArr, int i) {
        msc mscVar = m1;
        if (mscVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    mscVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    mscVar.i(new eva((byte) 12));
                } else if (!mscVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    xsc.h(mscVar.b, new xrc(mscVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    mscVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    mscVar.t();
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
        msc mscVar = m1;
        if (mscVar != null && mscVar.u0.getParent() == null) {
            msc mscVar2 = m1;
            if (mscVar2 != null) {
                mscVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                fsc fscVar = m1.u0;
                if (fscVar != null) {
                    fscVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (dtc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                msc mscVar3 = new msc(i);
                mscVar3.b = activity;
                m1 = mscVar3;
                fsc fscVar2 = new fsc(activity, !z, mscVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                fscVar2.setLockOnScreen(m1.J0);
                mscVar3.u0 = fscVar2;
                wrc wrcVar = new wrc(mscVar3, (byte) 3);
                WeakHashMap weakHashMap = gpc.a;
                yoc.i(fscVar2, wrcVar);
                ((WindowManager) activity.getSystemService("window")).addView(fscVar2, puc.a());
                mscVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                mscVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                hsc hscVar = new hsc(mscVar3, activity);
                hscVar.setClipToPadding(false);
                hscVar.setClipChildren(false);
                hscVar.setBackgroundColor(-16777216);
                mscVar3.x();
                mscVar3.s = hscVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                irc ircVar = mscVar3.r;
                mscVar3.w = new vuc(activity, z2, ircVar);
                guc gucVar = new guc(activity, false, true, false, false);
                mscVar3.d0 = gucVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                gucVar.d.setScalingType(scalingType);
                mscVar3.d0.d.setEnableHardwareScaler(true);
                mscVar3.d0.d.setRotateTextureWithScreen(true);
                mscVar3.d0.b0 = (byte) 1;
                hscVar.addView(mscVar3.w, n0f.c(-1.0f, -1));
                TLRPC.User user = mscVar3.d;
                suc sucVar = new suc(activity, user, ircVar);
                mscVar3.x = sucVar;
                hscVar.addView(sucVar, n0f.c(-1.0f, -1));
                ?? view = new View(activity);
                if (wc6.e(512)) {
                    int i3 = svb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new kva(0);
                    }
                }
                mscVar3.y = view;
                hscVar.addView((View) view, n0f.c(220.0f, -1));
                hscVar.addView(mscVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new bf0(orientation, new int[]{-14994098, -14328963}).f(in6.D0(1), new sxb(mscVar3, (byte) 1), 0L);
                urc urcVar = new urc(activity);
                mscVar3.Z = urcVar;
                urcVar.setDelegate(new wrc(mscVar3, (byte) 2));
                mscVar3.Z.d(1.0f, 1.0f);
                mscVar3.b0 = true;
                guc gucVar2 = new guc(activity, true, false);
                mscVar3.e0 = gucVar2;
                gucVar2.d.setIsCamera(true);
                mscVar3.e0.d.setUseCameraRotation(true);
                mscVar3.Z.setOnTapListener(new yrc(mscVar3, (byte) 1));
                mscVar3.e0.d.setMirror(true);
                mscVar3.Z.addView(mscVar3.e0);
                urc urcVar2 = new urc(activity);
                mscVar3.a0 = urcVar2;
                urcVar2.T = true;
                urcVar2.c(true, false);
                tub tubVar = new tub(activity);
                mscVar3.c0 = tubVar;
                tubVar.setEnableHardwareScaler(true);
                mscVar3.c0.setIsCamera(false);
                mscVar3.c0.setFpsReduction(30.0f);
                mscVar3.c0.setScalingType(scalingType);
                mscVar3.a0.addView(mscVar3.c0, n0f.e(-1, -2, 17));
                mscVar3.a0.setOnTapListener(new yrc(mscVar3, (byte) 2));
                mscVar3.a0.setVisibility(8);
                hscVar.addView(mscVar3.Z, n0f.c(-2.0f, -2));
                hscVar.addView(mscVar3.a0);
                View view2 = new View(activity);
                mscVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, qo2.o(-16777216, 127)}));
                hscVar.addView(mscVar3.h0, n0f.e(-1, 160, 80));
                View view3 = new View(activity);
                mscVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{qo2.o(-16777216, 102), 0}));
                hscVar.addView(mscVar3.i0, n0f.e(-1, 160, 48));
                gwb gwbVar = new gwb((byte) 23, activity, mscVar3);
                mscVar3.O = gwbVar;
                gwbVar.setOrientation(0);
                mscVar3.O.setPadding(0, 0, 0, ul.M(30.0f));
                mscVar3.O.setClipToPadding(false);
                mscVar3.O.setContentDescription(fg6.M0(2131742896, null));
                mscVar3.O.setOnClickListener(new yrc(mscVar3, (byte) 3));
                mscVar3.Q = new v8(activity, ircVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                mscVar3.P = frameLayout;
                frameLayout.addView(mscVar3.Q, n0f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                mscVar3.P.setVisibility(8);
                mscVar3.P.setOnClickListener(new yrc(mscVar3, (byte) 4));
                h7 h7Var = new h7(activity, ircVar);
                mscVar3.S = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                mscVar3.T = textView;
                textView.setText(fg6.M0(2131743085, null));
                mscVar3.T.setTextSize(1, 15.0f);
                mscVar3.T.setTypeface(ul.o());
                mscVar3.T.setTextColor(-1);
                mscVar3.T.setGravity(17);
                iy0 iy0Var = new iy0((byte) 9, activity, mscVar3);
                mscVar3.U = iy0Var;
                iy0Var.setTextSize(1, 15.0f);
                mscVar3.U.setTextColor(-1);
                mscVar3.U.setGravity(17);
                mscVar3.U.setText(fg6.a0("CallEmojiKeyTooltip", null, 2131752601, TextUtils.ellipsize(ijc.k(user, true), mscVar3.U.getPaint(), ul.M(300.0f), TextUtils.TruncateAt.END)));
                mscVar3.S.setVisibility(8);
                mscVar3.S.addView(mscVar3.T);
                mscVar3.S.addView(mscVar3.U, n0f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                mscVar3.S.setPadding(ul.M(18.0f), ul.M(80.0f), ul.M(18.0f), ul.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    gf0 gf0Var = new gf0(activity);
                    gf0[] gf0VarArr = mscVar3.W;
                    gf0VarArr[i6] = gf0Var;
                    gf0VarArr[i6].getImageReceiver().S0 = true;
                    gwb gwbVar2 = mscVar3.O;
                    gf0 gf0Var2 = gf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    gwbVar2.addView(gf0Var2, n0f.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                isc iscVar = new isc(mscVar3, activity);
                mscVar3.Y = iscVar;
                iscVar.setOrientation(1);
                mscVar3.Y.setFocusable(true);
                mscVar3.Y.setFocusableInTouchMode(true);
                mscVar3.E = new ks5(activity);
                uc0 uc0Var = new uc0((nvb) null);
                uc0Var.q(user);
                ks5 ks5Var = mscVar3.E;
                int i7 = mscVar3.a;
                ks5Var.b.n(sr5.m(i7, 0, user), null, uc0Var, user);
                mscVar3.E.setRoundRadius(ul.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                mscVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                mscVar3.F.setText(yx3.m(nx2.m(0, user.first_name, user.last_name), mscVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                mscVar3.F.setMaxLines(2);
                mscVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                mscVar3.F.setTextColor(-1);
                mscVar3.F.setGravity(1);
                mscVar3.F.setImportantForAccessibility(2);
                mscVar3.Y.addView(mscVar3.F, n0f.t(-2, -2, 1, 8, 0, 8, 6));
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
                av8 av8Var = new av8(frameLayout2, activity, ircVar);
                av8Var.setTextSize(1, 15.0f);
                av8Var.setTextColor(-1);
                av8Var.setGravity(1);
                av8Var.setPadding(ul.M(12.0f), ul.M(2.0f), ul.M(12.0f), ul.M(2.0f));
                av8Var.setText(fg6.M0(2131742811, null));
                frameLayout3.addView(av8Var, n0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, n0f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, n0f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131742847, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new rrc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                huc hucVar = new huc(activity);
                frameLayout2.d = hucVar;
                frameLayout2.addView(hucVar, n0f.c(-2.0f, -1));
                mscVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = gpc.a;
                frameLayout2.setImportantForAccessibility(4);
                mscVar3.Y.addView(mscVar3.G, n0f.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    lsc lscVar = new lsc(activity);
                    mscVar3.H = lscVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            lscVar.setVisibility(8);
                            mscVar3.Y.addView(mscVar3.H, n0f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    ld0 ld0Var = lscVar.b;
                    ld0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        ld0Var.j(i11, i7, qh7.s1(i7).b2(ai3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    ld0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && ai3.n(groupParticipants.get(0).peer) == j2))) {
                        lscVar.setVisibility(8);
                    } else {
                        lscVar.c = new hsb(fg6.H(',', "Participants", max), 14.0f, ul.o());
                        lscVar.setVisibility(0);
                        lscVar.invalidate();
                    }
                    mscVar3.Y.addView(mscVar3.H, n0f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                mscVar3.Y.setClipChildren(false);
                mscVar3.Y.setClipToPadding(false);
                mscVar3.Y.setPadding(0, 0, 0, ul.M(15.0f));
                mscVar3.V = new z54(activity);
                mscVar3.R = new mp0(activity, ircVar);
                mscVar3.V.setAlpha(0.0f);
                mscVar3.R.setVisibility(8);
                hscVar.addView(mscVar3.E, n0f.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                hscVar.addView(mscVar3.Y, n0f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                hscVar.addView(mscVar3.P, n0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                hscVar.addView(mscVar3.S, n0f.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                hscVar.addView(mscVar3.O, n0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                hscVar.addView(mscVar3.V, n0f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                hscVar.addView(mscVar3.R, n0f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                mscVar3.j0 = new jrc(activity);
                mscVar3.e = new dvc(activity, ircVar);
                mscVar3.f = new dvc(activity, ircVar);
                mscVar3.h = new dvc(activity, ircVar);
                mscVar3.n = new juc(activity, 52.0f);
                mscVar3.e.setTranslationY(ul.M(100.0f));
                mscVar3.e.setScaleX(0.0f);
                mscVar3.e.setScaleY(0.0f);
                mscVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                mscVar3.f.setTranslationY(ul.M(100.0f));
                mscVar3.f.setScaleX(0.0f);
                mscVar3.f.setScaleY(0.0f);
                mscVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                mscVar3.h.setTranslationY(ul.M(100.0f));
                mscVar3.h.setScaleX(0.0f);
                mscVar3.h.setScaleY(0.0f);
                mscVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                mscVar3.n.setTranslationY(ul.M(100.0f));
                mscVar3.n.setScaleX(0.0f);
                mscVar3.n.setScaleY(0.0f);
                mscVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                mscVar3.j0.addView(mscVar3.e);
                mscVar3.j0.addView(mscVar3.f);
                mscVar3.j0.addView(mscVar3.h);
                mscVar3.j0.addView(mscVar3.n);
                o4 o4Var = new o4(activity);
                mscVar3.f0 = o4Var;
                o4Var.setListener(new ksc(mscVar3));
                mscVar3.f0.setScaleX(1.15f);
                mscVar3.f0.setScaleY(1.15f);
                hscVar.addView(mscVar3.j0, n0f.e(-1, -2, 80));
                if (ul.Q1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                hscVar.addView(mscVar3.f0, n0f.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                mscVar3.J = imageView;
                imageView.setBackground(svb.f0(qo2.o(-1, 76), 1, -1));
                mscVar3.J.setImageResource(2131232053);
                mscVar3.J.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                hscVar.addView(mscVar3.J, n0f.e(56, 56, 53));
                b7f.a(mscVar3.J);
                ImageView imageView2 = new ImageView(activity);
                mscVar3.I = imageView2;
                imageView2.setBackground(svb.f0(qo2.o(-1, 76), 1, -1));
                mscVar3.I.setImageResource(2131232088);
                mscVar3.I.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                mscVar3.I.setContentDescription(fg6.M0(2131753741, null));
                hscVar.addView(mscVar3.I, n0f.e(56, 56, 51));
                b7f.a(mscVar3.I);
                h51 h51Var = new h51(activity, (byte) 5);
                mscVar3.L = h51Var;
                h51Var.setContentDescription(fg6.M0(2131742833, null));
                mscVar3.L.setBackground(svb.f0(qo2.o(-1, 76), 1, -1));
                mscVar3.L.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
                hscVar.addView(mscVar3.L, n0f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                mscVar3.L.setAlpha(0.0f);
                mscVar3.L.setOnClickListener(new yrc(mscVar3, (byte) 5));
                mscVar3.I.setOnClickListener(new yrc(mscVar3, (byte) 6));
                mscVar3.J.setOnClickListener(new vpb(mscVar3, activity, (byte) 16));
                if (mscVar3.u0.b) {
                    mscVar3.I.setVisibility(8);
                    mscVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = ircVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(ul.M(14.0f));
                mscVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                mscVar3.M0.setOnViewsUpdated(new xrc(mscVar3, (byte) 5));
                hscVar.addView(mscVar3.M0, n0f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                wuc wucVar = new wuc(activity, 3, ircVar, true);
                wucVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                wucVar.L = alignment;
                wucVar.d = -1L;
                wucVar.r0 = new xrc(mscVar3, (byte) 6);
                wucVar.U = true;
                wucVar.h = ul.M(320.0f);
                wucVar.e = true;
                wucVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                wucVar.r(8.0f);
                mscVar3.N0 = wucVar;
                wucVar.u(fg6.M0(2131743849, null));
                hscVar.addView(mscVar3.N0, n0f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                wuc wucVar2 = new wuc(activity, 1, ircVar, false);
                wucVar2.q(true);
                wucVar2.L = alignment;
                wucVar2.d = 4000L;
                wucVar2.U = true;
                wucVar2.h = ul.M(320.0f);
                wucVar2.e = true;
                wucVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                wucVar2.r(8.0f);
                mscVar3.O0 = wucVar2;
                wucVar2.u(fg6.M0(2131742896, null));
                hscVar.addView(mscVar3.O0, n0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                mscVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!mscVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        mscVar3.U0 = z3;
                    }
                    mscVar3.f();
                }
                fscVar2.addView(hscVar);
                if (z) {
                    mscVar3.F0 = 0.0f;
                    mscVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        mscVar3.d0.setStub(dtc.d().s);
                        mscVar3.e0.setStub(dtc.d().r);
                    }
                    mscVar3.u0.setAlpha(0.0f);
                    mscVar3.y();
                    mscVar3.E0 = true;
                    dtc.T = true;
                    if (dtc.V == null) {
                        mscVar3.L0.d();
                        ul.f3(new xrc(mscVar3, (byte) 11), 32L);
                    } else {
                        dtc.U.getClass();
                        throw null;
                    }
                } else {
                    mscVar3.F0 = 1.0f;
                    mscVar3.x();
                }
                etc.c();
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
        float f9 = dtc.d().d.x + dtc.d().F;
        float f10 = dtc.d().d.y + dtc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        dtc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        urc urcVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = urcVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = iq1.h(dtc.d().f, 0.25f, 0.4f, (dtc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - ul.M(4.0f);
                f8 = iq1.h(dtc.d().h, 0.25f, 0.4f, (dtc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - ul.M(4.0f);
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
            measuredWidth = f9 - ((urcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = ul.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (ul.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            dtc.U.getClass();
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
            this.d0.setRoundCorners((ul.M(6.0f) * 1.0f) / 0.25f);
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
                msc mscVar = msc.this;
                mscVar.F0 = f15;
                mscVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    mscVar.Z.setScaleX(f16);
                    mscVar.Z.setScaleY(f16);
                    mscVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    mscVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    mscVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    mscVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                mscVar.d0.setScaleX(f17);
                mscVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                mscVar.d0.setTranslationX(f19);
                mscVar.d0.setTranslationY(f20);
                mscVar.d0.setRoundCorners(((ul.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!mscVar.Z.Q) {
                    mscVar.e0.d(false, floatValue);
                }
                mscVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        yt7.e().n(this, yt7.T4);
        yt7.f(this.a).n(this, yt7.R4);
        yt7.e().n(this, yt7.n4);
        yt7.e().n(this, yt7.F2);
        yt7.e().n(this, yt7.L5);
        pjc pjcVar = this.N;
        if (pjcVar != null) {
            pjcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            suc sucVar = this.x;
            if (sucVar.L && z != sucVar.F) {
                sucVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                sucVar.c = ofFloat;
                ofFloat.addUpdateListener(new ruc(sucVar, (byte) 1));
                sucVar.c.setInterpolator(n63.f);
                sucVar.c.setDuration(200L);
                sucVar.c.start();
            }
            if (z) {
                int i = fma.a1;
                if (i < 2) {
                    fma.a1 = i + 2;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", fma.a1);
                    edit.apply();
                }
                this.O0.f(true);
                ul.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(ul.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(n63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(n63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(ul.M(140.0f));
                n63 n63Var = n63.f;
                er8.t(translationY, n63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-ul.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new csc(this, (byte) 3)).setInterpolator(n63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(n63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                n63 n63Var2 = n63.f;
                duration.setInterpolator(n63Var2).setListener(new oi4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(n63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-ul.M(120.0f)).setListener(new csc(this, (byte) 4)).setDuration(250L).setInterpolator(n63Var2).start();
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
        if (i == yt7.R4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == yt7.n4) {
            v(true);
        } else if (i == yt7.F2) {
            this.u0.b();
        } else if (i == yt7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == yt7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        msc mscVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            mscVar = this;
            ofFloat.addUpdateListener(new hw4(mscVar, this.f1, this.Y0, this.Z0, (byte) 2));
            mscVar.i1.addListener(new csc(mscVar, (byte) 0));
            mscVar.i1.setDuration(350L);
            mscVar.i1.setInterpolator(n63.f);
            mscVar.i1.start();
        } else {
            mscVar = this;
        }
        mscVar.h1 = false;
        mscVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new dsc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new esc(this), EglBase.CONFIG_PLAIN, new nsc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            gsc gscVar = this.o0;
            if (gscVar != null) {
                gscVar.a(false, false);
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
                            msc mscVar = m1;
                            dtc.f(mscVar.b, mscVar.a, mscVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                dtc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (dtc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            n63 n63Var = n63.f;
                            duration.setInterpolator(n63Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                            dtc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new csc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(n63Var);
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, fg6.M0(2131743005, null), false, false);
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
        final int M = ul.M(24.0f);
        final int M2 = ul.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                msc mscVar = msc.this;
                mscVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                mscVar.f0.requestLayout();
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
        animatorSet.addListener(new li8(this, runnable, (byte) 23));
        animatorSet.start();
        ul.f3(new xrc(this, (byte) 7), 133L);
    }

    public final void j(dvc dvcVar, VoIPService voIPService) {
        if (!this.n0) {
            dvcVar.d(2, false, false);
            dvcVar.setOnBtnClickedListener(null);
            dvcVar.setEnabled(false);
            return;
        }
        dvcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            dvcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            dvcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        dvcVar.setOnBtnClickedListener(new db8(this, voIPService, dvcVar, (byte) 19));
    }

    public final void k(dvc dvcVar, VoIPService voIPService, boolean z) {
        dvcVar.d(1, voIPService.isMicMute(), false);
        urc urcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = urcVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            urcVar.L = f;
            urcVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = urcVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            urcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(urcVar.h0);
            urcVar.g0.setDuration(150L);
            urcVar.g0.start();
        }
        dvcVar.setOnBtnClickedListener(new wrc(this, (byte) 4));
    }

    public final void l(final dvc dvcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            dvcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            dvcVar.d(5, true, false);
        } else {
            dvcVar.d(5, false, false);
            i = 1;
        }
        dvcVar.setEnabled(true);
        dvcVar.setOnBtnClickedListener(new bvc() {
            @Override
            public final void c(cvc cvcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    msc mscVar = msc.this;
                    ul.r(mscVar.S0);
                    mscVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(mscVar.b, false, Integer.valueOf(i));
                    mscVar.l(dvcVar, voIPService);
                }
            }
        });
    }

    public final void m(dvc dvcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    dvcVar.d(3, false, z);
                } else {
                    dvcVar.d(3, false, z);
                }
            } else {
                dvcVar.d(3, true, z);
            }
            dvcVar.setOnBtnClickedListener(new wrc(this, (byte) 5));
            dvcVar.setEnabled(true);
            return;
        }
        dvcVar.d(3, true, false);
        dvcVar.setOnClickListener(null);
        dvcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ks5 ks5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (ks5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        ks5 ks5Var2 = this.E;
                        if (z2) {
                            ks5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(n63.f).start();
                        } else {
                            ks5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-ul.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(n63.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(ul.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (ks5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(n63.f).setListener(new csc(this, (byte) 8)).start();
            }
        } else {
            ks5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            ks5 ks5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            ks5Var3.setVisibility(i);
        }
        ks5 ks5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        ks5Var4.setTag(num);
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
        etc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        vuc vucVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (vucVar = this.w) != null) {
            int i2 = vucVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                ul.f3(new lqc(this, i, (byte) 1), 400L);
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
        wd wdVar = new wd(0, null, this.b);
        boolean[] zArr = new boolean[3];
        wdVar.S = fg6.M0(2131743002, null);
        wdVar.U = charSequence;
        wdVar.m0 = fg6.M0(2131747506, null);
        wdVar.n0 = null;
        wdVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) wdVar.f(-(i + 1))) != null) {
                qwb.X(textView, svb.q7, wdVar.r1);
            }
        }
        wdVar.setCanceledOnTouchOutside(true);
        wdVar.setOnDismissListener(new yg8(this, (byte) 15));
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
        urc urcVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (urcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    urc urcVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(urcVar2, View.ALPHA, urcVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        urc urcVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(urcVar3, View.SCALE_X, urcVar3.getScaleX(), 0.7f);
                        urc urcVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(urcVar4, View.SCALE_Y, urcVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new csc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(n63.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                urcVar.setVisibility(8);
            }
        } else {
            if (urcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            urc urcVar5 = this.Z;
            if (z) {
                if (urcVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                urcVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                urc urcVar6 = this.Z;
                if (urcVar6.E < 0.0f) {
                    urcVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            urc urcVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            urcVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            xrc xrcVar = this.S0;
            ul.r(xrcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                ul.f3(xrcVar, 3000L);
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
                    M0 = fg6.M0(2131754727, null);
                } else {
                    M0 = fg6.M0(2131754728, null);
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
                    gsc gscVar = new gsc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = gscVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        gscVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                Transition duration = new j7((byte) 4).setDuration(250L);
                n63 n63Var = n63.f;
                transitionSet.addTransition(duration.setInterpolator(n63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(n63Var));
                transitionSet.excludeChildren(juc.class, true);
                transitionSet.excludeChildren(dvc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, fg6.M0(2131743005, null), false, z);
                this.n.setOnClickListener(new yrc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msc.v(boolean):void");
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
        h51 h51Var = this.L;
        if (i2 != i) {
            ul.N3(h51Var, i);
        } else {
            h51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(qo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(qo2.o(-16777216, (int) (127.5f * this.F0)));
        hsc hscVar = this.s;
        if (hscVar != null) {
            hscVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
