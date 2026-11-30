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
public final class enc implements VoIPService.StateListener, ap7 {
    public static enc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ap5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public xoc G;
    public boolean G0;
    public dnc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public e41 L;
    public int M;
    public rnc M0;
    public jec N;
    public qpc N0;
    public drb O;
    public qpc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public jo0 R;
    public boolean R0;
    public f7 S;
    public TextView T;
    public fx0 U;
    public boolean U0;
    public a44 V;
    public float V0;
    public float W0;
    public float X0;
    public anc Y;
    public float Y0;
    public mmc Z;
    public float Z0;
    public final int a;
    public mmc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public rpb c0;
    public float c1;
    public final TLRPC.User d;
    public apc d0;
    public int d1;
    public xpc e;
    public apc e0;
    public int e1;
    public xpc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public xpc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public cmc j0;
    public boolean j1;
    public apc k1;
    public boolean l1;
    public boolean m0;
    public bnc n;
    public boolean n0;
    public ymc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public zmc s;
    public boolean s0;
    public float t0;
    public xmc u0;
    public int v0;
    public ppc w;
    public AccessibilityManager w0;
    public mpc x;
    public rpc y;
    public boolean z0;
    public final bmc r = new bmc();
    public final de0[] W = new de0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final on L0 = new on(null);
    public final h2c Q0 = new h2c(this, (byte) 8);
    public final pmc S0 = new pmc(this, (byte) 12);
    public final pmc T0 = new pmc(this, (byte) 13);
    public float f1 = 1.0f;

    public enc(int i) {
        this.a = i;
        this.c = ce7.s1(i).X1(Long.valueOf(pdc.h(i).e()));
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
        ep7.e().b(this, ep7.R4);
        ep7.f(i).b(this, ep7.P4);
        ep7.e().b(this, ep7.l4);
        ep7.e().b(this, ep7.E2);
        ep7.e().b(this, ep7.J5);
    }

    public static void h(int[] iArr, int i) {
        enc encVar = m1;
        if (encVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    encVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    encVar.i(new bva((byte) 9));
                } else if (!encVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    pnc.h(encVar.b, new pmc(encVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    encVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    encVar.t();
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
        enc encVar = m1;
        if (encVar != null && encVar.u0.getParent() == null) {
            enc encVar2 = m1;
            if (encVar2 != null) {
                encVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                xmc xmcVar = m1.u0;
                if (xmcVar != null) {
                    xmcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (wnc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                enc encVar3 = new enc(i);
                encVar3.b = activity;
                m1 = encVar3;
                xmc xmcVar2 = new xmc(activity, !z, encVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                xmcVar2.setLockOnScreen(m1.J0);
                encVar3.u0 = xmcVar2;
                omc omcVar = new omc(encVar3, (byte) 3);
                WeakHashMap weakHashMap = zjc.a;
                rjc.i(xmcVar2, omcVar);
                ((WindowManager) activity.getSystemService("window")).addView(xmcVar2, jpc.a());
                encVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                encVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                zmc zmcVar = new zmc(encVar3, activity);
                zmcVar.setClipToPadding(false);
                zmcVar.setClipChildren(false);
                zmcVar.setBackgroundColor(-16777216);
                encVar3.x();
                encVar3.s = zmcVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bmc bmcVar = encVar3.r;
                encVar3.w = new ppc(activity, z2, bmcVar);
                apc apcVar = new apc(activity, false, true, false, false);
                encVar3.d0 = apcVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                apcVar.d.setScalingType(scalingType);
                encVar3.d0.d.setEnableHardwareScaler(true);
                encVar3.d0.d.setRotateTextureWithScreen(true);
                encVar3.d0.b0 = (byte) 1;
                zmcVar.addView(encVar3.w, que.c(-1.0f, -1));
                TLRPC.User user = encVar3.d;
                mpc mpcVar = new mpc(activity, user, bmcVar);
                encVar3.x = mpcVar;
                zmcVar.addView(mpcVar, que.c(-1.0f, -1));
                ?? view = new View(activity);
                if (l96.e(512)) {
                    int i3 = pqb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new jqa(0);
                    }
                }
                encVar3.y = view;
                zmcVar.addView((View) view, que.c(220.0f, -1));
                zmcVar.addView(encVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new yd0(orientation, new int[]{-14994098, -14328963}).f(wj6.A(1), new osb(encVar3, (byte) 1), 0L);
                mmc mmcVar = new mmc(activity);
                encVar3.Z = mmcVar;
                mmcVar.setDelegate(new omc(encVar3, (byte) 2));
                encVar3.Z.d(1.0f, 1.0f);
                encVar3.b0 = true;
                apc apcVar2 = new apc(activity, true, false);
                encVar3.e0 = apcVar2;
                apcVar2.d.setIsCamera(true);
                encVar3.e0.d.setUseCameraRotation(true);
                encVar3.Z.setOnTapListener(new qmc(encVar3, (byte) 1));
                encVar3.e0.d.setMirror(true);
                encVar3.Z.addView(encVar3.e0);
                mmc mmcVar2 = new mmc(activity);
                encVar3.a0 = mmcVar2;
                mmcVar2.T = true;
                mmcVar2.c(true, false);
                rpb rpbVar = new rpb(activity);
                encVar3.c0 = rpbVar;
                rpbVar.setEnableHardwareScaler(true);
                encVar3.c0.setIsCamera(false);
                encVar3.c0.setFpsReduction(30.0f);
                encVar3.c0.setScalingType(scalingType);
                encVar3.a0.addView(encVar3.c0, que.e(-1, -2, 17));
                encVar3.a0.setOnTapListener(new qmc(encVar3, (byte) 2));
                encVar3.a0.setVisibility(8);
                zmcVar.addView(encVar3.Z, que.c(-2.0f, -2));
                zmcVar.addView(encVar3.a0);
                View view2 = new View(activity);
                encVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, en2.o(-16777216, 127)}));
                zmcVar.addView(encVar3.h0, que.e(-1, 160, 80));
                View view3 = new View(activity);
                encVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{en2.o(-16777216, 102), 0}));
                zmcVar.addView(encVar3.i0, que.e(-1, 160, 48));
                drb drbVar = new drb((byte) 23, activity, encVar3);
                encVar3.O = drbVar;
                drbVar.setOrientation(0);
                encVar3.O.setPadding(0, 0, 0, gl.M(30.0f));
                encVar3.O.setClipToPadding(false);
                encVar3.O.setContentDescription(sc6.M0(2131742946, null));
                encVar3.O.setOnClickListener(new qmc(encVar3, (byte) 3));
                encVar3.Q = new t8(activity, bmcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                encVar3.P = frameLayout;
                frameLayout.addView(encVar3.Q, que.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                encVar3.P.setVisibility(8);
                encVar3.P.setOnClickListener(new qmc(encVar3, (byte) 4));
                f7 f7Var = new f7(activity, bmcVar);
                encVar3.S = f7Var;
                f7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                encVar3.T = textView;
                textView.setText(sc6.M0(2131743135, null));
                encVar3.T.setTextSize(1, 15.0f);
                encVar3.T.setTypeface(gl.o());
                encVar3.T.setTextColor(-1);
                encVar3.T.setGravity(17);
                fx0 fx0Var = new fx0((byte) 8, activity, encVar3);
                encVar3.U = fx0Var;
                fx0Var.setTextSize(1, 15.0f);
                encVar3.U.setTextColor(-1);
                encVar3.U.setGravity(17);
                encVar3.U.setText(sc6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(cec.k(user, true), encVar3.U.getPaint(), gl.M(300.0f), TextUtils.TruncateAt.END)));
                encVar3.S.setVisibility(8);
                encVar3.S.addView(encVar3.T);
                encVar3.S.addView(encVar3.U, que.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                encVar3.S.setPadding(gl.M(18.0f), gl.M(80.0f), gl.M(18.0f), gl.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    de0 de0Var = new de0(activity);
                    de0[] de0VarArr = encVar3.W;
                    de0VarArr[i6] = de0Var;
                    de0VarArr[i6].getImageReceiver().S0 = true;
                    drb drbVar2 = encVar3.O;
                    de0 de0Var2 = de0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    drbVar2.addView(de0Var2, que.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                anc ancVar = new anc(encVar3, activity);
                encVar3.Y = ancVar;
                ancVar.setOrientation(1);
                encVar3.Y.setFocusable(true);
                encVar3.Y.setFocusableInTouchMode(true);
                encVar3.E = new ap5(activity);
                rb0 rb0Var = new rb0((kqb) null);
                rb0Var.q(user);
                ap5 ap5Var = encVar3.E;
                int i7 = encVar3.a;
                ap5Var.b.n(io5.m(i7, 0, user), null, rb0Var, user);
                encVar3.E.setRoundRadius(gl.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                encVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                encVar3.F.setText(yv3.m(uv2.m(0, user.first_name, user.last_name), encVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                encVar3.F.setMaxLines(2);
                encVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                encVar3.F.setTextColor(-1);
                encVar3.F.setGravity(1);
                encVar3.F.setImportantForAccessibility(2);
                encVar3.Y.addView(encVar3.F, que.t(-2, -2, 1, 8, 0, 8, 6));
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
                jq8 jq8Var = new jq8(frameLayout2, activity, bmcVar);
                jq8Var.setTextSize(1, 15.0f);
                jq8Var.setTextColor(-1);
                jq8Var.setGravity(1);
                jq8Var.setPadding(gl.M(12.0f), gl.M(2.0f), gl.M(12.0f), gl.M(2.0f));
                jq8Var.setText(sc6.M0(2131742861, null));
                frameLayout3.addView(jq8Var, que.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, que.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, que.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131742897, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new t0(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                bpc bpcVar = new bpc(activity);
                frameLayout2.d = bpcVar;
                frameLayout2.addView(bpcVar, que.c(-2.0f, -1));
                encVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = zjc.a;
                frameLayout2.setImportantForAccessibility(4);
                encVar3.Y.addView(encVar3.G, que.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    dnc dncVar = new dnc(activity);
                    encVar3.H = dncVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            dncVar.setVisibility(8);
                            encVar3.Y.addView(encVar3.H, que.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    ic0 ic0Var = dncVar.b;
                    ic0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        ic0Var.j(i11, i7, ce7.s1(i7).b2(fg3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    ic0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && fg3.n(groupParticipants.get(0).peer) == j2))) {
                        dncVar.setVisibility(8);
                    } else {
                        dncVar.c = new enb(sc6.H(',', "Participants", max), 14.0f, gl.o());
                        dncVar.setVisibility(0);
                        dncVar.invalidate();
                    }
                    encVar3.Y.addView(encVar3.H, que.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                encVar3.Y.setClipChildren(false);
                encVar3.Y.setClipToPadding(false);
                encVar3.Y.setPadding(0, 0, 0, gl.M(15.0f));
                encVar3.V = new a44(activity);
                encVar3.R = new jo0(activity, bmcVar);
                encVar3.V.setAlpha(0.0f);
                encVar3.R.setVisibility(8);
                zmcVar.addView(encVar3.E, que.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                zmcVar.addView(encVar3.Y, que.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                zmcVar.addView(encVar3.P, que.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                zmcVar.addView(encVar3.S, que.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                zmcVar.addView(encVar3.O, que.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                zmcVar.addView(encVar3.V, que.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                zmcVar.addView(encVar3.R, que.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                encVar3.j0 = new cmc(activity);
                encVar3.e = new xpc(activity, bmcVar);
                encVar3.f = new xpc(activity, bmcVar);
                encVar3.h = new xpc(activity, bmcVar);
                encVar3.n = new dpc(activity, 52.0f);
                encVar3.e.setTranslationY(gl.M(100.0f));
                encVar3.e.setScaleX(0.0f);
                encVar3.e.setScaleY(0.0f);
                encVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                encVar3.f.setTranslationY(gl.M(100.0f));
                encVar3.f.setScaleX(0.0f);
                encVar3.f.setScaleY(0.0f);
                encVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                encVar3.h.setTranslationY(gl.M(100.0f));
                encVar3.h.setScaleX(0.0f);
                encVar3.h.setScaleY(0.0f);
                encVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                encVar3.n.setTranslationY(gl.M(100.0f));
                encVar3.n.setScaleX(0.0f);
                encVar3.n.setScaleY(0.0f);
                encVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                encVar3.j0.addView(encVar3.e);
                encVar3.j0.addView(encVar3.f);
                encVar3.j0.addView(encVar3.h);
                encVar3.j0.addView(encVar3.n);
                o4 o4Var = new o4(activity);
                encVar3.f0 = o4Var;
                o4Var.setListener(new cnc(encVar3));
                encVar3.f0.setScaleX(1.15f);
                encVar3.f0.setScaleY(1.15f);
                zmcVar.addView(encVar3.j0, que.e(-1, -2, 80));
                if (gl.P1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                zmcVar.addView(encVar3.f0, que.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                encVar3.J = imageView;
                imageView.setBackground(pqb.f0(en2.o(-1, 76), 1, -1));
                encVar3.J.setImageResource(2131232053);
                encVar3.J.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                zmcVar.addView(encVar3.J, que.e(56, 56, 53));
                g1f.a(encVar3.J);
                ImageView imageView2 = new ImageView(activity);
                encVar3.I = imageView2;
                imageView2.setBackground(pqb.f0(en2.o(-1, 76), 1, -1));
                encVar3.I.setImageResource(2131232088);
                encVar3.I.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                encVar3.I.setContentDescription(sc6.M0(2131753741, null));
                zmcVar.addView(encVar3.I, que.e(56, 56, 51));
                g1f.a(encVar3.I);
                e41 e41Var = new e41(activity, (byte) 5);
                encVar3.L = e41Var;
                e41Var.setContentDescription(sc6.M0(2131742883, null));
                encVar3.L.setBackground(pqb.f0(en2.o(-1, 76), 1, -1));
                encVar3.L.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
                zmcVar.addView(encVar3.L, que.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                encVar3.L.setAlpha(0.0f);
                encVar3.L.setOnClickListener(new qmc(encVar3, (byte) 5));
                encVar3.I.setOnClickListener(new qmc(encVar3, (byte) 6));
                encVar3.J.setOnClickListener(new slb(encVar3, activity, (byte) 14));
                if (encVar3.u0.b) {
                    encVar3.I.setVisibility(8);
                    encVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = bmcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(gl.M(14.0f));
                encVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                encVar3.M0.setOnViewsUpdated(new pmc(encVar3, (byte) 5));
                zmcVar.addView(encVar3.M0, que.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                qpc qpcVar = new qpc(activity, 3, bmcVar, true);
                qpcVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                qpcVar.L = alignment;
                qpcVar.d = -1L;
                qpcVar.r0 = new pmc(encVar3, (byte) 6);
                qpcVar.U = true;
                qpcVar.h = gl.M(320.0f);
                qpcVar.e = true;
                qpcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                qpcVar.r(8.0f);
                encVar3.N0 = qpcVar;
                qpcVar.u(sc6.M0(2131743899, null));
                zmcVar.addView(encVar3.N0, que.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                qpc qpcVar2 = new qpc(activity, 1, bmcVar, false);
                qpcVar2.q(true);
                qpcVar2.L = alignment;
                qpcVar2.d = 4000L;
                qpcVar2.U = true;
                qpcVar2.h = gl.M(320.0f);
                qpcVar2.e = true;
                qpcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                qpcVar2.r(8.0f);
                encVar3.O0 = qpcVar2;
                qpcVar2.u(sc6.M0(2131742946, null));
                zmcVar.addView(encVar3.O0, que.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                encVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!encVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        encVar3.U0 = z3;
                    }
                    encVar3.f();
                }
                xmcVar2.addView(zmcVar);
                if (z) {
                    encVar3.F0 = 0.0f;
                    encVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        encVar3.d0.setStub(wnc.d().s);
                        encVar3.e0.setStub(wnc.d().r);
                    }
                    encVar3.u0.setAlpha(0.0f);
                    encVar3.y();
                    encVar3.E0 = true;
                    wnc.T = true;
                    if (wnc.V == null) {
                        encVar3.L0.d();
                        gl.e3(new pmc(encVar3, (byte) 11), 32L);
                    } else {
                        wnc.U.getClass();
                        throw null;
                    }
                } else {
                    encVar3.F0 = 1.0f;
                    encVar3.x();
                }
                xnc.c();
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
        float f9 = wnc.d().d.x + wnc.d().F;
        float f10 = wnc.d().d.y + wnc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        wnc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        mmc mmcVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = mmcVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = dp1.v(wnc.d().f, 0.25f, 0.4f, (wnc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - gl.M(4.0f);
                f8 = dp1.v(wnc.d().h, 0.25f, 0.4f, (wnc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - gl.M(4.0f);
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
            measuredWidth = f9 - ((mmcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = gl.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (gl.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            wnc.U.getClass();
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
            this.d0.setRoundCorners((gl.M(6.0f) * 1.0f) / 0.25f);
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
                enc encVar = enc.this;
                encVar.F0 = f15;
                encVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    encVar.Z.setScaleX(f16);
                    encVar.Z.setScaleY(f16);
                    encVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    encVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    encVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    encVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                encVar.d0.setScaleX(f17);
                encVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                encVar.d0.setTranslationX(f19);
                encVar.d0.setTranslationY(f20);
                encVar.d0.setRoundCorners(((gl.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!encVar.Z.Q) {
                    encVar.e0.d(false, floatValue);
                }
                encVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ep7.e().n(this, ep7.R4);
        ep7.f(this.a).n(this, ep7.P4);
        ep7.e().n(this, ep7.l4);
        ep7.e().n(this, ep7.E2);
        ep7.e().n(this, ep7.J5);
        jec jecVar = this.N;
        if (jecVar != null) {
            jecVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            mpc mpcVar = this.x;
            if (mpcVar.L && z != mpcVar.F) {
                mpcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                mpcVar.c = ofFloat;
                ofFloat.addUpdateListener(new lpc(mpcVar, (byte) 1));
                mpcVar.c.setInterpolator(t43.f);
                mpcVar.c.setDuration(200L);
                mpcVar.c.start();
            }
            if (z) {
                int i = kha.b1;
                if (i < 2) {
                    kha.b1 = i + 2;
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", kha.b1);
                    edit.apply();
                }
                this.O0.f(true);
                gl.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(gl.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(t43.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(t43.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(gl.M(140.0f));
                t43 t43Var = t43.f;
                km8.t(translationY, t43Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-gl.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new umc(this, (byte) 3)).setInterpolator(t43Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(t43.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                t43 t43Var2 = t43.f;
                duration.setInterpolator(t43Var2).setListener(new dg4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(t43Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-gl.M(120.0f)).setListener(new umc(this, (byte) 4)).setDuration(250L).setInterpolator(t43Var2).start();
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
        if (i == ep7.P4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == ep7.l4) {
            v(true);
        } else if (i == ep7.E2) {
            this.u0.b();
        } else if (i == ep7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == ep7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        enc encVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            encVar = this;
            ofFloat.addUpdateListener(new yt4(encVar, this.f1, this.Y0, this.Z0, (byte) 2));
            encVar.i1.addListener(new umc(encVar, (byte) 0));
            encVar.i1.setDuration(350L);
            encVar.i1.setInterpolator(t43.f);
            encVar.i1.start();
        } else {
            encVar = this;
        }
        encVar.h1 = false;
        encVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vmc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new wmc(this), EglBase.CONFIG_PLAIN, new fnc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            ymc ymcVar = this.o0;
            if (ymcVar != null) {
                ymcVar.a(false, false);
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
                            enc encVar = m1;
                            wnc.f(encVar.b, encVar.a, encVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                wnc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (wnc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            t43 t43Var = t43.f;
                            duration.setInterpolator(t43Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                            wnc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new umc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(t43Var);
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, sc6.M0(2131743055, null), false, false);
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
        final int M = gl.M(24.0f);
        final int M2 = gl.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                enc encVar = enc.this;
                encVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                encVar.f0.requestLayout();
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
        animatorSet.addListener(new xf8(this, runnable, (byte) 22));
        animatorSet.start();
        gl.e3(new pmc(this, (byte) 7), 133L);
    }

    public final void j(xpc xpcVar, VoIPService voIPService) {
        if (!this.n0) {
            xpcVar.d(2, false, false);
            xpcVar.setOnBtnClickedListener(null);
            xpcVar.setEnabled(false);
            return;
        }
        xpcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            xpcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            xpcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        xpcVar.setOnBtnClickedListener(new n68(this, voIPService, xpcVar, (byte) 19));
    }

    public final void k(xpc xpcVar, VoIPService voIPService, boolean z) {
        xpcVar.d(1, voIPService.isMicMute(), false);
        mmc mmcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = mmcVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            mmcVar.L = f;
            mmcVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = mmcVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            mmcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(mmcVar.h0);
            mmcVar.g0.setDuration(150L);
            mmcVar.g0.start();
        }
        xpcVar.setOnBtnClickedListener(new omc(this, (byte) 4));
    }

    public final void l(final xpc xpcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            xpcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            xpcVar.d(5, true, false);
        } else {
            xpcVar.d(5, false, false);
            i = 1;
        }
        xpcVar.setEnabled(true);
        xpcVar.setOnBtnClickedListener(new vpc() {
            @Override
            public final void c(wpc wpcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    enc encVar = enc.this;
                    gl.r(encVar.S0);
                    encVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(encVar.b, false, Integer.valueOf(i));
                    encVar.l(xpcVar, voIPService);
                }
            }
        });
    }

    public final void m(xpc xpcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    xpcVar.d(3, false, z);
                } else {
                    xpcVar.d(3, false, z);
                }
            } else {
                xpcVar.d(3, true, z);
            }
            xpcVar.setOnBtnClickedListener(new omc(this, (byte) 5));
            xpcVar.setEnabled(true);
            return;
        }
        xpcVar.d(3, true, false);
        xpcVar.setOnClickListener(null);
        xpcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ap5 ap5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (ap5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        ap5 ap5Var2 = this.E;
                        if (z2) {
                            ap5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                        } else {
                            ap5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-gl.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(gl.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (ap5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(t43.f).setListener(new umc(this, (byte) 8)).start();
            }
        } else {
            ap5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            ap5 ap5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            ap5Var3.setVisibility(i);
        }
        ap5 ap5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        ap5Var4.setTag(num);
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
        xnc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        ppc ppcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (ppcVar = this.w) != null) {
            int i2 = ppcVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                gl.e3(new vf7(this, i, (byte) 27), 400L);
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
        hd hdVar = new hd(0, null, this.b);
        boolean[] zArr = new boolean[3];
        hdVar.S = sc6.M0(2131743052, null);
        hdVar.U = charSequence;
        hdVar.m0 = sc6.M0(2131747550, null);
        hdVar.n0 = null;
        hdVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) hdVar.c(-(i + 1))) != null) {
                nrb.X(textView, pqb.q7, hdVar.j1);
            }
        }
        hdVar.setCanceledOnTouchOutside(true);
        hdVar.setOnDismissListener(new gn8(this, (byte) 14));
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
        mmc mmcVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (mmcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    mmc mmcVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(mmcVar2, View.ALPHA, mmcVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        mmc mmcVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mmcVar3, View.SCALE_X, mmcVar3.getScaleX(), 0.7f);
                        mmc mmcVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(mmcVar4, View.SCALE_Y, mmcVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new umc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(t43.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                mmcVar.setVisibility(8);
            }
        } else {
            if (mmcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            mmc mmcVar5 = this.Z;
            if (z) {
                if (mmcVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                mmcVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                mmc mmcVar6 = this.Z;
                if (mmcVar6.E < 0.0f) {
                    mmcVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            mmc mmcVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            mmcVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            pmc pmcVar = this.S0;
            gl.r(pmcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                gl.e3(pmcVar, 3000L);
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
                    M0 = sc6.M0(2131754727, null);
                } else {
                    M0 = sc6.M0(2131754728, null);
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
                    ymc ymcVar = new ymc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = ymcVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        ymcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                t43 t43Var = t43.f;
                transitionSet.addTransition(duration.setInterpolator(t43Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(t43Var));
                transitionSet.excludeChildren(dpc.class, true);
                transitionSet.excludeChildren(xpc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, sc6.M0(2131743055, null), false, z);
                this.n.setOnClickListener(new qmc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enc.v(boolean):void");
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
            gl.M3(e41Var, i);
        } else {
            e41Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(en2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(en2.o(-16777216, (int) (127.5f * this.F0)));
        zmc zmcVar = this.s;
        if (zmcVar != null) {
            zmcVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
