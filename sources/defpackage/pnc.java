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
public final class pnc implements VoIPService.StateListener, kp7 {
    public static pnc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public wp5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public hpc G;
    public boolean G0;
    public onc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public d51 L;
    public int M;
    public doc M0;
    public uec N;
    public aqc N0;
    public qrb O;
    public aqc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public jp0 R;
    public boolean R0;
    public f7 S;
    public TextView T;
    public ey0 U;
    public boolean U0;
    public w44 V;
    public float V0;
    public float W0;
    public float X0;
    public lnc Y;
    public float Y0;
    public wmc Z;
    public float Z0;
    public final int a;
    public wmc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public cqb c0;
    public float c1;
    public final TLRPC.User d;
    public kpc d0;
    public int d1;
    public hqc e;
    public kpc e0;
    public int e1;
    public hqc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public hqc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public nmc j0;
    public boolean j1;
    public kpc k1;
    public boolean l1;
    public boolean m0;
    public mnc n;
    public boolean n0;
    public jnc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public knc s;
    public boolean s0;
    public float t0;
    public inc u0;
    public int v0;
    public zpc w;
    public AccessibilityManager w0;
    public wpc x;
    public bqc y;
    public boolean z0;
    public final mmc r = new mmc();
    public final df0[] W = new df0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final qo L0 = new qo((int[]) null);
    public final w1c Q0 = new w1c(this, (byte) 10);
    public final anc S0 = new anc(this, (byte) 12);
    public final anc T0 = new anc(this, (byte) 13);
    public float f1 = 1.0f;

    public pnc(int i) {
        this.a = i;
        this.c = ye7.t1(i).Y1(Long.valueOf(aec.h(i).e()));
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
        op7.e().b(this, op7.R4);
        op7.f(i).b(this, op7.P4);
        op7.e().b(this, op7.l4);
        op7.e().b(this, op7.D2);
        op7.e().b(this, op7.J5);
    }

    public static void h(int[] iArr, int i) {
        pnc pncVar = m1;
        if (pncVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    pncVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    pncVar.i(new jva((byte) 9));
                } else if (!pncVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    aoc.h(pncVar.b, new anc(pncVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    pncVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    pncVar.t();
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
        pnc pncVar = m1;
        if (pncVar != null && pncVar.u0.getParent() == null) {
            pnc pncVar2 = m1;
            if (pncVar2 != null) {
                pncVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                inc incVar = m1.u0;
                if (incVar != null) {
                    incVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (hoc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                pnc pncVar3 = new pnc(i);
                pncVar3.b = activity;
                m1 = pncVar3;
                inc incVar2 = new inc(activity, !z, pncVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                incVar2.setLockOnScreen(m1.J0);
                pncVar3.u0 = incVar2;
                zmc zmcVar = new zmc(pncVar3, (byte) 3);
                WeakHashMap weakHashMap = lkc.a;
                dkc.i(incVar2, zmcVar);
                ((WindowManager) activity.getSystemService("window")).addView(incVar2, tpc.a());
                pncVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                pncVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                knc kncVar = new knc(pncVar3, activity);
                kncVar.setClipToPadding(false);
                kncVar.setClipChildren(false);
                kncVar.setBackgroundColor(-16777216);
                pncVar3.x();
                pncVar3.s = kncVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mmc mmcVar = pncVar3.r;
                pncVar3.w = new zpc(activity, z2, mmcVar);
                kpc kpcVar = new kpc(activity, false, true, false, false);
                pncVar3.d0 = kpcVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                kpcVar.d.setScalingType(scalingType);
                pncVar3.d0.d.setEnableHardwareScaler(true);
                pncVar3.d0.d.setRotateTextureWithScreen(true);
                pncVar3.d0.b0 = (byte) 1;
                kncVar.addView(pncVar3.w, dve.c(-1.0f, -1));
                TLRPC.User user = pncVar3.d;
                wpc wpcVar = new wpc(activity, user, mmcVar);
                pncVar3.x = wpcVar;
                kncVar.addView(wpcVar, dve.c(-1.0f, -1));
                ?? view = new View(activity);
                if (ga6.e(512)) {
                    int i3 = brb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new sqa(0);
                    }
                }
                pncVar3.y = view;
                kncVar.addView((View) view, dve.c(220.0f, -1));
                kncVar.addView(pncVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new ye0(orientation, new int[]{-14994098, -14328963}).f(rk6.A(1), new btb(pncVar3, (byte) 1), 0L);
                wmc wmcVar = new wmc(activity);
                pncVar3.Z = wmcVar;
                wmcVar.setDelegate(new zmc(pncVar3, (byte) 2));
                pncVar3.Z.d(1.0f, 1.0f);
                pncVar3.b0 = true;
                kpc kpcVar2 = new kpc(activity, true, false);
                pncVar3.e0 = kpcVar2;
                kpcVar2.d.setIsCamera(true);
                pncVar3.e0.d.setUseCameraRotation(true);
                pncVar3.Z.setOnTapListener(new bnc(pncVar3, (byte) 1));
                pncVar3.e0.d.setMirror(true);
                pncVar3.Z.addView(pncVar3.e0);
                wmc wmcVar2 = new wmc(activity);
                pncVar3.a0 = wmcVar2;
                wmcVar2.T = true;
                wmcVar2.c(true, false);
                cqb cqbVar = new cqb(activity);
                pncVar3.c0 = cqbVar;
                cqbVar.setEnableHardwareScaler(true);
                pncVar3.c0.setIsCamera(false);
                pncVar3.c0.setFpsReduction(30.0f);
                pncVar3.c0.setScalingType(scalingType);
                pncVar3.a0.addView(pncVar3.c0, dve.e(-1, -2, 17));
                pncVar3.a0.setOnTapListener(new bnc(pncVar3, (byte) 2));
                pncVar3.a0.setVisibility(8);
                kncVar.addView(pncVar3.Z, dve.c(-2.0f, -2));
                kncVar.addView(pncVar3.a0);
                View view2 = new View(activity);
                pncVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, co2.p(-16777216, 127)}));
                kncVar.addView(pncVar3.h0, dve.e(-1, 160, 80));
                View view3 = new View(activity);
                pncVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{co2.p(-16777216, 102), 0}));
                kncVar.addView(pncVar3.i0, dve.e(-1, 160, 48));
                qrb qrbVar = new qrb((byte) 23, activity, pncVar3);
                pncVar3.O = qrbVar;
                qrbVar.setOrientation(0);
                pncVar3.O.setPadding(0, 0, 0, hm.L(30.0f));
                pncVar3.O.setClipToPadding(false);
                pncVar3.O.setContentDescription(nd6.M0(2131742922, null));
                pncVar3.O.setOnClickListener(new bnc(pncVar3, (byte) 3));
                pncVar3.Q = new t8(activity, mmcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                pncVar3.P = frameLayout;
                frameLayout.addView(pncVar3.Q, dve.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                pncVar3.P.setVisibility(8);
                pncVar3.P.setOnClickListener(new bnc(pncVar3, (byte) 4));
                f7 f7Var = new f7(activity, mmcVar);
                pncVar3.S = f7Var;
                f7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                pncVar3.T = textView;
                textView.setText(nd6.M0(2131743111, null));
                pncVar3.T.setTextSize(1, 15.0f);
                pncVar3.T.setTypeface(hm.o());
                pncVar3.T.setTextColor(-1);
                pncVar3.T.setGravity(17);
                ey0 ey0Var = new ey0((byte) 8, activity, pncVar3);
                pncVar3.U = ey0Var;
                ey0Var.setTextSize(1, 15.0f);
                pncVar3.U.setTextColor(-1);
                pncVar3.U.setGravity(17);
                pncVar3.U.setText(nd6.a0("CallEmojiKeyTooltip", null, 2131752576, TextUtils.ellipsize(nec.k(user, true), pncVar3.U.getPaint(), hm.L(300.0f), TextUtils.TruncateAt.END)));
                pncVar3.S.setVisibility(8);
                pncVar3.S.addView(pncVar3.T);
                pncVar3.S.addView(pncVar3.U, dve.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                pncVar3.S.setPadding(hm.L(18.0f), hm.L(80.0f), hm.L(18.0f), hm.L(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    df0 df0Var = new df0(activity);
                    df0[] df0VarArr = pncVar3.W;
                    df0VarArr[i6] = df0Var;
                    df0VarArr[i6].getImageReceiver().S0 = true;
                    qrb qrbVar2 = pncVar3.O;
                    df0 df0Var2 = df0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    qrbVar2.addView(df0Var2, dve.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                lnc lncVar = new lnc(pncVar3, activity);
                pncVar3.Y = lncVar;
                lncVar.setOrientation(1);
                pncVar3.Y.setFocusable(true);
                pncVar3.Y.setFocusableInTouchMode(true);
                pncVar3.E = new wp5(activity);
                rc0 rc0Var = new rc0((wqb) null);
                rc0Var.q(user);
                wp5 wp5Var = pncVar3.E;
                int i7 = pncVar3.a;
                wp5Var.b.n(ep5.m(i7, 0, user), null, rc0Var, user);
                pncVar3.E.setRoundRadius(hm.L(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                pncVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                pncVar3.F.setText(uw3.m(rw2.m(0, user.first_name, user.last_name), pncVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                pncVar3.F.setMaxLines(2);
                pncVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                pncVar3.F.setTextColor(-1);
                pncVar3.F.setGravity(1);
                pncVar3.F.setImportantForAccessibility(2);
                pncVar3.Y.addView(pncVar3.F, dve.t(-2, -2, 1, 8, 0, 8, 6));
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
                qq8 qq8Var = new qq8(frameLayout2, activity, mmcVar);
                qq8Var.setTextSize(1, 15.0f);
                qq8Var.setTextColor(-1);
                qq8Var.setGravity(1);
                qq8Var.setPadding(hm.L(12.0f), hm.L(2.0f), hm.L(12.0f), hm.L(2.0f));
                qq8Var.setText(nd6.M0(2131742837, null));
                frameLayout3.addView(qq8Var, dve.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, dve.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, dve.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131742873, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new t0(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                lpc lpcVar = new lpc(activity);
                frameLayout2.d = lpcVar;
                frameLayout2.addView(lpcVar, dve.c(-2.0f, -1));
                pncVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = lkc.a;
                frameLayout2.setImportantForAccessibility(4);
                pncVar3.Y.addView(pncVar3.G, dve.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    onc oncVar = new onc(activity);
                    pncVar3.H = oncVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            oncVar.setVisibility(8);
                            pncVar3.Y.addView(pncVar3.H, dve.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    id0 id0Var = oncVar.b;
                    id0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        id0Var.j(i11, i7, ye7.t1(i7).c2(fh3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    id0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && fh3.n(groupParticipants.get(0).peer) == j2))) {
                        oncVar.setVisibility(8);
                    } else {
                        oncVar.c = new qnb(nd6.H(',', "Participants", max), 14.0f, hm.o());
                        oncVar.setVisibility(0);
                        oncVar.invalidate();
                    }
                    pncVar3.Y.addView(pncVar3.H, dve.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                pncVar3.Y.setClipChildren(false);
                pncVar3.Y.setClipToPadding(false);
                pncVar3.Y.setPadding(0, 0, 0, hm.L(15.0f));
                pncVar3.V = new w44(activity);
                pncVar3.R = new jp0(activity, mmcVar);
                pncVar3.V.setAlpha(0.0f);
                pncVar3.R.setVisibility(8);
                kncVar.addView(pncVar3.E, dve.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                kncVar.addView(pncVar3.Y, dve.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                kncVar.addView(pncVar3.P, dve.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                kncVar.addView(pncVar3.S, dve.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                kncVar.addView(pncVar3.O, dve.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                kncVar.addView(pncVar3.V, dve.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                kncVar.addView(pncVar3.R, dve.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                pncVar3.j0 = new nmc(activity);
                pncVar3.e = new hqc(activity, mmcVar);
                pncVar3.f = new hqc(activity, mmcVar);
                pncVar3.h = new hqc(activity, mmcVar);
                pncVar3.n = new npc(activity, 52.0f);
                pncVar3.e.setTranslationY(hm.L(100.0f));
                pncVar3.e.setScaleX(0.0f);
                pncVar3.e.setScaleY(0.0f);
                pncVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                pncVar3.f.setTranslationY(hm.L(100.0f));
                pncVar3.f.setScaleX(0.0f);
                pncVar3.f.setScaleY(0.0f);
                pncVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                pncVar3.h.setTranslationY(hm.L(100.0f));
                pncVar3.h.setScaleX(0.0f);
                pncVar3.h.setScaleY(0.0f);
                pncVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                pncVar3.n.setTranslationY(hm.L(100.0f));
                pncVar3.n.setScaleX(0.0f);
                pncVar3.n.setScaleY(0.0f);
                pncVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                pncVar3.j0.addView(pncVar3.e);
                pncVar3.j0.addView(pncVar3.f);
                pncVar3.j0.addView(pncVar3.h);
                pncVar3.j0.addView(pncVar3.n);
                o4 o4Var = new o4(activity);
                pncVar3.f0 = o4Var;
                o4Var.setListener(new nnc(pncVar3));
                pncVar3.f0.setScaleX(1.15f);
                pncVar3.f0.setScaleY(1.15f);
                kncVar.addView(pncVar3.j0, dve.e(-1, -2, 80));
                if (hm.O1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                kncVar.addView(pncVar3.f0, dve.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                pncVar3.J = imageView;
                imageView.setBackground(brb.f0(co2.p(-1, 76), 1, -1));
                pncVar3.J.setImageResource(2131232051);
                pncVar3.J.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                kncVar.addView(pncVar3.J, dve.e(56, 56, 53));
                s1f.a(pncVar3.J);
                ImageView imageView2 = new ImageView(activity);
                pncVar3.I = imageView2;
                imageView2.setBackground(brb.f0(co2.p(-1, 76), 1, -1));
                pncVar3.I.setImageResource(2131232086);
                pncVar3.I.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                pncVar3.I.setContentDescription(nd6.M0(2131753717, null));
                kncVar.addView(pncVar3.I, dve.e(56, 56, 51));
                s1f.a(pncVar3.I);
                d51 d51Var = new d51(activity, (byte) 5);
                pncVar3.L = d51Var;
                d51Var.setContentDescription(nd6.M0(2131742859, null));
                pncVar3.L.setBackground(brb.f0(co2.p(-1, 76), 1, -1));
                pncVar3.L.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
                kncVar.addView(pncVar3.L, dve.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                pncVar3.L.setAlpha(0.0f);
                pncVar3.L.setOnClickListener(new bnc(pncVar3, (byte) 5));
                pncVar3.I.setOnClickListener(new bnc(pncVar3, (byte) 6));
                pncVar3.J.setOnClickListener(new jmb(pncVar3, activity, (byte) 13));
                if (pncVar3.u0.b) {
                    pncVar3.I.setVisibility(8);
                    pncVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = mmcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(hm.L(14.0f));
                pncVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                pncVar3.M0.setOnViewsUpdated(new anc(pncVar3, (byte) 5));
                kncVar.addView(pncVar3.M0, dve.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                aqc aqcVar = new aqc(activity, 3, mmcVar, true);
                aqcVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                aqcVar.L = alignment;
                aqcVar.d = -1L;
                aqcVar.r0 = new anc(pncVar3, (byte) 6);
                aqcVar.U = true;
                aqcVar.h = hm.L(320.0f);
                aqcVar.e = true;
                aqcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                aqcVar.r(8.0f);
                pncVar3.N0 = aqcVar;
                aqcVar.u(nd6.M0(2131743875, null));
                kncVar.addView(pncVar3.N0, dve.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                aqc aqcVar2 = new aqc(activity, 1, mmcVar, false);
                aqcVar2.q(true);
                aqcVar2.L = alignment;
                aqcVar2.d = 4000L;
                aqcVar2.U = true;
                aqcVar2.h = hm.L(320.0f);
                aqcVar2.e = true;
                aqcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                aqcVar2.r(8.0f);
                pncVar3.O0 = aqcVar2;
                aqcVar2.u(nd6.M0(2131742922, null));
                kncVar.addView(pncVar3.O0, dve.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                pncVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!pncVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        pncVar3.U0 = z3;
                    }
                    pncVar3.f();
                }
                incVar2.addView(kncVar);
                if (z) {
                    pncVar3.F0 = 0.0f;
                    pncVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        pncVar3.d0.setStub(hoc.d().s);
                        pncVar3.e0.setStub(hoc.d().r);
                    }
                    pncVar3.u0.setAlpha(0.0f);
                    pncVar3.y();
                    pncVar3.E0 = true;
                    hoc.T = true;
                    if (hoc.V == null) {
                        pncVar3.L0.d();
                        hm.d3(new anc(pncVar3, (byte) 11), 32L);
                    } else {
                        hoc.U.getClass();
                        throw null;
                    }
                } else {
                    pncVar3.F0 = 1.0f;
                    pncVar3.x();
                }
                ioc.c();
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
        float f9 = hoc.d().d.x + hoc.d().F;
        float f10 = hoc.d().d.y + hoc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        hoc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        wmc wmcVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = wmcVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = bq1.v(hoc.d().f, 0.25f, 0.4f, (hoc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - hm.L(4.0f);
                f8 = bq1.v(hoc.d().h, 0.25f, 0.4f, (hoc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - hm.L(4.0f);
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
            measuredWidth = f9 - ((wmcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = hm.L(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float L = (hm.L(4.0f) * 1.0f) / f;
        if (this.m0) {
            hoc.U.getClass();
        } else {
            f11 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.Z.setScaleX(f);
                this.Z.setScaleY(f);
                this.Z.setTranslationX(f13);
                this.Z.setTranslationY(measuredHeight);
                this.Z.setCornerRadius(L);
                this.Z.setAlpha(f11);
            }
            this.d0.setScaleX(0.25f);
            this.d0.setScaleY(0.25f);
            this.d0.setTranslationX(measuredWidth2);
            this.d0.setTranslationY(measuredHeight2);
            f3 = 0.25f;
            this.d0.setRoundCorners((hm.L(6.0f) * 1.0f) / 0.25f);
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
                pnc pncVar = pnc.this;
                pncVar.F0 = f15;
                pncVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    pncVar.Z.setScaleX(f16);
                    pncVar.Z.setScaleY(f16);
                    pncVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    pncVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    pncVar.Z.setCornerRadius((L * floatValue) + (f2 * f15));
                    pncVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                pncVar.d0.setScaleX(f17);
                pncVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                pncVar.d0.setTranslationX(f19);
                pncVar.d0.setTranslationY(f20);
                pncVar.d0.setRoundCorners(((hm.L(4.0f) * floatValue) * 1.0f) / f17);
                if (!pncVar.Z.Q) {
                    pncVar.e0.d(false, floatValue);
                }
                pncVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        op7.e().n(this, op7.R4);
        op7.f(this.a).n(this, op7.P4);
        op7.e().n(this, op7.l4);
        op7.e().n(this, op7.D2);
        op7.e().n(this, op7.J5);
        uec uecVar = this.N;
        if (uecVar != null) {
            uecVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            wpc wpcVar = this.x;
            if (wpcVar.L && z != wpcVar.F) {
                wpcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                wpcVar.c = ofFloat;
                ofFloat.addUpdateListener(new vpc(wpcVar, (byte) 1));
                wpcVar.c.setInterpolator(r53.f);
                wpcVar.c.setDuration(200L);
                wpcVar.c.start();
            }
            if (z) {
                int i = rha.b1;
                if (i < 2) {
                    rha.b1 = i + 2;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", rha.b1);
                    edit.apply();
                }
                this.O0.f(true);
                hm.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(hm.L(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(r53.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(r53.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(hm.L(140.0f));
                r53 r53Var = r53.f;
                um8.t(translationY, r53Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-hm.L(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new fnc(this, (byte) 3)).setInterpolator(r53Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(r53.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                r53 r53Var2 = r53.f;
                duration.setInterpolator(r53Var2).setListener(new kg4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(r53Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-hm.L(120.0f)).setListener(new fnc(this, (byte) 4)).setDuration(250L).setInterpolator(r53Var2).start();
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
        if (i == op7.P4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == op7.l4) {
            v(true);
        } else if (i == op7.D2) {
            this.u0.b();
        } else if (i == op7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == op7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        pnc pncVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            pncVar = this;
            ofFloat.addUpdateListener(new du4(pncVar, this.f1, this.Y0, this.Z0, (byte) 2));
            pncVar.i1.addListener(new fnc(pncVar, (byte) 0));
            pncVar.i1.setDuration(350L);
            pncVar.i1.setInterpolator(r53.f);
            pncVar.i1.start();
        } else {
            pncVar = this;
        }
        pncVar.h1 = false;
        pncVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gnc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new hnc(this), EglBase.CONFIG_PLAIN, new qnc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            jnc jncVar = this.o0;
            if (jncVar != null) {
                jncVar.a(false, false);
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
                            pnc pncVar = m1;
                            hoc.f(pncVar.b, pncVar.a, pncVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                hoc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (hoc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            r53 r53Var = r53.f;
                            duration.setInterpolator(r53Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                            hoc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new fnc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(r53Var);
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
        this.n.c(2131230919, -1, -1041108, 1.0f, true, nd6.M0(2131743031, null), false, false);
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
        final int L = hm.L(24.0f);
        final int L2 = hm.L(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                pnc pncVar = pnc.this;
                pncVar.f0.setTranslationY(L2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + L) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                pncVar.f0.requestLayout();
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
        animatorSet.addListener(new gg8(this, runnable, (byte) 22));
        animatorSet.start();
        hm.d3(new anc(this, (byte) 7), 133L);
    }

    public final void j(hqc hqcVar, VoIPService voIPService) {
        if (!this.n0) {
            hqcVar.d(2, false, false);
            hqcVar.setOnBtnClickedListener(null);
            hqcVar.setEnabled(false);
            return;
        }
        hqcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            hqcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            hqcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        hqcVar.setOnBtnClickedListener(new w68(this, voIPService, hqcVar, (byte) 19));
    }

    public final void k(hqc hqcVar, VoIPService voIPService, boolean z) {
        hqcVar.d(1, voIPService.isMicMute(), false);
        wmc wmcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = wmcVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            wmcVar.L = f;
            wmcVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = wmcVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            wmcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(wmcVar.h0);
            wmcVar.g0.setDuration(150L);
            wmcVar.g0.start();
        }
        hqcVar.setOnBtnClickedListener(new zmc(this, (byte) 4));
    }

    public final void l(final hqc hqcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            hqcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            hqcVar.d(5, true, false);
        } else {
            hqcVar.d(5, false, false);
            i = 1;
        }
        hqcVar.setEnabled(true);
        hqcVar.setOnBtnClickedListener(new fqc() {
            @Override
            public final void c(gqc gqcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    pnc pncVar = pnc.this;
                    hm.r(pncVar.S0);
                    pncVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pncVar.b, false, Integer.valueOf(i));
                    pncVar.l(hqcVar, voIPService);
                }
            }
        });
    }

    public final void m(hqc hqcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    hqcVar.d(3, false, z);
                } else {
                    hqcVar.d(3, false, z);
                }
            } else {
                hqcVar.d(3, true, z);
            }
            hqcVar.setOnBtnClickedListener(new zmc(this, (byte) 5));
            hqcVar.setEnabled(true);
            return;
        }
        hqcVar.d(3, true, false);
        hqcVar.setOnClickListener(null);
        hqcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        wp5 wp5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (wp5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        wp5 wp5Var2 = this.E;
                        if (z2) {
                            wp5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(r53.f).start();
                        } else {
                            wp5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-hm.L(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(r53.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(hm.L(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (wp5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(r53.f).setListener(new fnc(this, (byte) 8)).start();
            }
        } else {
            wp5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            wp5 wp5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            wp5Var3.setVisibility(i);
        }
        wp5 wp5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        wp5Var4.setTag(num);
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
        ioc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        zpc zpcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (zpcVar = this.w) != null) {
            int i2 = zpcVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                hm.d3(new rg7(this, i, (byte) 26), 400L);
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
        ie ieVar = new ie(0, null, this.b);
        boolean[] zArr = new boolean[3];
        ieVar.S = nd6.M0(2131743028, null);
        ieVar.U = charSequence;
        ieVar.m0 = nd6.M0(2131747526, null);
        ieVar.n0 = null;
        ieVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) ieVar.c(-(i + 1))) != null) {
                asb.X(textView, brb.q7, ieVar.j1);
            }
        }
        ieVar.setCanceledOnTouchOutside(true);
        ieVar.setOnDismissListener(new pn8(this, (byte) 14));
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
        wmc wmcVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (wmcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    wmc wmcVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(wmcVar2, View.ALPHA, wmcVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        wmc wmcVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wmcVar3, View.SCALE_X, wmcVar3.getScaleX(), 0.7f);
                        wmc wmcVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(wmcVar4, View.SCALE_Y, wmcVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new fnc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(r53.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                wmcVar.setVisibility(8);
            }
        } else {
            if (wmcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            wmc wmcVar5 = this.Z;
            if (z) {
                if (wmcVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                wmcVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                wmc wmcVar6 = this.Z;
                if (wmcVar6.E < 0.0f) {
                    wmcVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            wmc wmcVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            wmcVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pnc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            anc ancVar = this.S0;
            hm.r(ancVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                hm.d3(ancVar, 3000L);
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
                    M0 = nd6.M0(2131754727, null);
                } else {
                    M0 = nd6.M0(2131754728, null);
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
                    jnc jncVar = new jnc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = jncVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        jncVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                r53 r53Var = r53.f;
                transitionSet.addTransition(duration.setInterpolator(r53Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(r53Var));
                transitionSet.excludeChildren(npc.class, true);
                transitionSet.excludeChildren(hqc.class, true);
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
                this.n.c(2131230919, -1, -1041108, 1.0f, true, nd6.M0(2131743031, null), false, z);
                this.n.setOnClickListener(new bnc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pnc.v(boolean):void");
    }

    public final void w() {
        int i;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isBluetoothOn()) {
            i = 2131230917;
        } else if (VoipAudioManager.get().isSpeakerphoneOn()) {
            i = 2131230925;
        } else if (sharedInstance.isHeadsetPlugged()) {
            i = 2131230921;
        } else {
            i = 2131230922;
        }
        int i2 = this.K;
        d51 d51Var = this.L;
        if (i2 != i) {
            hm.L3(d51Var, i);
        } else {
            d51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(co2.p(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(co2.p(-16777216, (int) (127.5f * this.F0)));
        knc kncVar = this.s;
        if (kncVar != null) {
            kncVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pnc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
